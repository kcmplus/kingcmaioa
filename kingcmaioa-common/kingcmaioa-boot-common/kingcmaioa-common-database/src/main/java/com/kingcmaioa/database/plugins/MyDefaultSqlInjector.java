/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.database.plugins;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.injector.AbstractSqlInjector;
import com.baomidou.mybatisplus.core.injector.DefaultSqlInjector;
import com.baomidou.mybatisplus.core.injector.ISqlInjector;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import com.kingcmaioa.config.ApplicationStartErrorCheck;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.util.ReflectionUtil;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.apache.ibatis.session.Configuration;
import org.springframework.cglib.proxy.MethodProxy;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * MyBatisPlus自定义方法实现 给默认方法新增IgnoreLogic结尾的方法用于操作已逻辑删除的数据
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2023/02/06 10:29
 */
public class MyDefaultSqlInjector extends DefaultSqlInjector {
    
    public static final String IGNORE_LOGIC_PREFIX = "Ilg";
    
    //MP、MPJ的MP方法名集合
    protected static final Set<String> IGNOREMETHOD = new HashSet<>();
    
    private AbstractSqlInjector sqlInjector;
    
    public MyDefaultSqlInjector(ISqlInjector sqlInjector) {
        if (Objects.nonNull(sqlInjector) && sqlInjector instanceof AbstractSqlInjector) {
            this.sqlInjector = (AbstractSqlInjector) sqlInjector;
        }
    }
    
    @Override
    public List<AbstractMethod> getMethodList(Configuration configuration, Class<?> mapperClass, TableInfo tableInfo) {
        return sqlInjector == null ? super.getMethodList(configuration, mapperClass, tableInfo)
                : sqlInjector.getMethodList(configuration, mapperClass, tableInfo);
    }
    
    @Override
    public void inspectInject(MapperBuilderAssistant builderAssistant, Class<?> mapperClass) {
        // 多线程初始化Mybatis接口
        ApplicationStartErrorCheck.addTask(() -> {
            try {
                super.inspectInject(builderAssistant, mapperClass);
            } catch (Exception e) {
                ApplicationStartErrorCheck.setStartError();
                throw e;
            }
        });
    }
    
    public void handleAddMappedStatement(Object o, Method method, Object[] objects) throws IllegalAccessException {
        //记录自带的方法
        if ("addMappedStatement".equals(method.getName()) && objects.length > 1 && objects[1] instanceof String) {
            String id = (String) objects[1];
            Field builderAssistantField = ReflectionUtils.findField(AbstractMethod.class, "builderAssistant");
            if (builderAssistantField != null) {
                ReflectionUtils.makeAccessible(builderAssistantField);
                Object field = ReflectionUtils.getField(builderAssistantField, o);
                if (field instanceof MapperBuilderAssistant) {
                    MapperBuilderAssistant builderAssistant = (MapperBuilderAssistant) field;
                    String namespace = builderAssistant.getCurrentNamespace();
                    String msId = builderAssistant.applyCurrentNamespace(id, false);
                    Field ignoreCacheField = ReflectionUtils.findField(InterceptorIgnoreHelper.class,
                            "IGNORE_STRATEGY_CACHE");
                    if (ignoreCacheField != null) {
                        ReflectionUtils.makeAccessible(ignoreCacheField);
                        Map<String, IgnoreStrategy> cache = (Map<String, IgnoreStrategy>) ignoreCacheField.get(null);
                        //将自带方法加入排除列表
                        IgnoreStrategy ignoreStrategy;
                        if (cache.containsKey(msId)) {
                            ignoreStrategy = cache.get(msId);
                        } else {
                            ignoreStrategy = IgnoreStrategy.builder().build();
                            if (cache.containsKey(namespace)) {
                                BeanUtil.copyProperties(cache.get(namespace), ignoreStrategy);
                            }
                            cache.put(msId, ignoreStrategy);
                        }
                        Map<String, Boolean> others = ignoreStrategy.getOthers();
                        if (others == null) {
                            others = new HashMap<>();
                            ignoreStrategy.setOthers(others);
                        }
                        others.putIfAbsent(IGNORE_LOGIC_PREFIX, true);
                    }
                }
            }
        }
    }
    
    public void handleInject(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
        String packageName = o.getClass().getPackage().getName();
        //生成忽略逻辑删除的MP、MPJ的MP自带方法
        if ("inject".equals(method.getName()) && (
                packageName.startsWith("com.baomidou.mybatisplus.core.injector.methods") || packageName.startsWith(
                        "com.github.yulichang.method.mp"))) {
            TableInfo tableInfo = (TableInfo) objects[3];
            if (tableInfo.isWithLogicDelete()) {
                String methodName = (String) ReflectionUtil.getFieldValue(o, KeyConst.METHOD_NAME);
                try {
                    ReflectionUtil.setFieldValue(tableInfo, "withLogicDelete", false);
                    ReflectionUtil.setFieldValue(o, KeyConst.METHOD_NAME, methodName + IGNORE_LOGIC_PREFIX);
                    methodProxy.invokeSuper(o, objects);
                    IGNOREMETHOD.add(methodName);
                } finally {
                    ReflectionUtil.setFieldValue(o, KeyConst.METHOD_NAME, methodName);
                    ReflectionUtil.setFieldValue(tableInfo, "withLogicDelete", true);
                }
                
            }
        }
    }
    
}
