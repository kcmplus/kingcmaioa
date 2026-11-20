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
package com.kingcmaioa.database.config;

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.aop.DynamicDataSourceAnnotationAdvisor;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.creator.DefaultDataSourceCreator;
import com.baomidou.dynamic.datasource.processor.DsProcessor;
import com.baomidou.dynamic.datasource.provider.DynamicDataSourceProvider;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusProperties;
import com.baomidou.mybatisplus.autoconfigure.SqlSessionFactoryBeanCustomizer;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.DynamicTableNameInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.github.pagehelper.PageInterceptor;
import com.github.yulichang.injector.MPJSqlInjector;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.config.ApplicationStartErrorCheck;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.plugins.DynamicGeneratorInterceptor;
import com.kingcmaioa.database.plugins.LogicDeleteHandler;
import com.kingcmaioa.database.plugins.MyDefaultMasterSlaveAutoRoutingPlugin;
import com.kingcmaioa.database.plugins.MyDefaultSqlInjector;
import com.kingcmaioa.database.plugins.MyDynamicDataSourceAutoRollbackInterceptor;
import com.kingcmaioa.database.plugins.MyDynamicRoutingDataSource;
import com.kingcmaioa.database.plugins.MyLogicDeleteInnerInterceptor;
import com.kingcmaioa.database.plugins.MySchemaInnerInterceptor;
import com.kingcmaioa.database.plugins.MyTenantLineInnerInterceptor;
import com.kingcmaioa.database.plugins.MyTenantMasterSlaveAutoRoutingPlugin;
import com.kingcmaioa.database.plugins.ResultSetInterceptor;
import com.kingcmaioa.database.plugins.TenantDsProcessor;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.ClassUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import net.sf.jsqlparser.expression.NullValue;
import net.sf.jsqlparser.expression.StringValue;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.aop.Advisor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;

import javax.sql.DataSource;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.Set;

/**
 * MybatisPlus配置类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:53
 */
@Slf4j
@Configuration
@ComponentScan("com.kingcmaioa")
@MapperScan(basePackages = {"com.kingcmaioa.*.mapper", "com.kingcmaioa.mapper", "com.xxl.job.admin.dao"})
public class MybatisPlusConfig {
    
    private static final String PROPERTIES = "false";
    
    private final DataSourceUtil dataSourceUtil = SpringContext.getBean(DataSourceUtil.class);
    
    private final ConfigValueUtil configValueUtil = SpringContext.getBean(ConfigValueUtil.class);
    
    
    /* ---------- Mybatis Dynamic Datasource 配置  ---------- */
    
    @Primary
    @Bean(name = "dataSourceSystem")
    public DataSource dataSourceSystem(DynamicDataSourceProperties properties,
            DefaultDataSourceCreator defaultDataSourceCreator, List<DynamicDataSourceProvider> providers) {
        // 动态路由数据源（关键）
        DynamicRoutingDataSource dataSource = new MyDynamicRoutingDataSource(providers);
        dataSource.setPrimary(properties.getPrimary());
        dataSource.setStrict(properties.getStrict());
        dataSource.setStrategy(properties.getStrategy());
        dataSource.setP6spy(properties.getP6spy());
        dataSource.setSeata(properties.getSeata());
        dataSource.setGraceDestroy(properties.getGraceDestroy());
        DynamicDataSourceUtil.init(dataSource, properties, defaultDataSourceCreator, dataSourceUtil);
        initPrimaryDataSource(properties);
        return dataSource;
    }
    
    private void initPrimaryDataSource(DynamicDataSourceProperties properties) throws DataException {
        //若未配置多数据源， 从主配置复制数据库配置填充多数据源
        boolean isPresentPrimary = properties.getDatasource()
                .entrySet()
                .stream()
                .anyMatch(ds -> ds.getKey().equals(properties.getPrimary()) || ds.getKey()
                        .startsWith(properties.getPrimary() + "_") || properties.getPrimary()
                        .equals(ds.getValue().getPoolName()));
        if (!isPresentPrimary) {
            String url = ConnUtil.getUrl(dataSourceUtil,
                    configValueUtil.isMultiTenancy() ? null : dataSourceUtil.getDbName());
            DataSourceProperty dataSourceProperty = DynamicDataSourceUtil.createDataSourceProperty(dataSourceUtil, url);
            dataSourceProperty.getDruid().setBreakAfterAcquireFailure(false);
            dataSourceProperty.setLazy(false);
            properties.getDatasource().put(properties.getPrimary(), dataSourceProperty);
        }
    }
    
    /**
     * 动态初始化数据源拦截器
     *
     * @param dsProcessor
     * @return
     */
    @Bean
    public Advisor myDynamicDatasourceGeneratorAdvisor(DsProcessor dsProcessor) {
        DynamicGeneratorInterceptor interceptor = new DynamicGeneratorInterceptor(true, dsProcessor);
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression(
                "within(com.kingcmaioa.database.plugins.DynamicSourceGeneratorInterface+) && @target(com.baomidou.dynamic"
                        + ".datasource.annotation.DS)");
        
        return new DynamicDataSourceAnnotationAdvisor(interceptor, DS.class) {
            @Override
            public Pointcut getPointcut() {
                return pointcut;
            }
        };
    }
    
    @Bean
    @ConditionalOnProperty(prefix = "config", name = "MultiTenancy", havingValue = "true")
    public Object tenantDsProcessor(DsProcessor dsProcessor) {
        dsProcessor.setNextProcessor(new TenantDsProcessor());
        return new Object();
    }
    
    /* ---------- Mybatis Dynamic Datasource 配置  ---------- */
    /* ---------- Mybatis 插件  ---------- */
    
    @Order(1001)
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor(ObjectProvider<InnerInterceptor[]> innerInterceptorsProvider) {
        MybatisPlusInterceptor mybatisPlusInterceptor = new MybatisPlusInterceptor();
        InnerInterceptor[] ifAvailable = innerInterceptorsProvider.getIfAvailable();
        if (ifAvailable != null) {
            mybatisPlusInterceptor.setInterceptors(Arrays.asList(ifAvailable));
        }
        return mybatisPlusInterceptor;
    }
    
    @Order(1002)
    @Bean
    public PageInterceptor mPageInterceptor() {
        // 配置PageHelper参数
        Properties properties = new Properties();
        properties.setProperty("dialectAlias", "kingbase8=com.github.pagehelper.dialect.helper.MySqlDialect");
        properties.setProperty("autoRuntimeDialect", "true");
        properties.setProperty("offsetAsPageNum", PROPERTIES);
        properties.setProperty("rowBoundsWithCount", PROPERTIES);
        properties.setProperty("pageSizeZero", "true");
        properties.setProperty("reasonable", PROPERTIES);
        properties.setProperty("supportMethodsArguments", PROPERTIES);
        properties.setProperty("returnPageInfo", "none");
        PageInterceptor pageHelper = new PageInterceptor();
        pageHelper.setProperties(properties);
        return pageHelper;
    }
    
    @Order(1003)
    @Bean("myTenantMasterSlaveInterceptor")
    @ConditionalOnProperty(prefix = "config", name = "MultiTenancy", havingValue = "true")
    public MyTenantMasterSlaveAutoRoutingPlugin mTenantMasterSlaveAutoRoutingPlugin(DataSource dataSource) {
        return new MyTenantMasterSlaveAutoRoutingPlugin(dataSource);
    }
    
    @Order(1004)
    @Bean
    public MyDefaultMasterSlaveAutoRoutingPlugin mDefaultMasterSlaveAutoRoutingPlugin(DataSource dataSource) {
        return new MyDefaultMasterSlaveAutoRoutingPlugin(dataSource);
    }
    
    @Order(1005)
    @Bean
    public ResultSetInterceptor mResultSetInterceptor() {
        return new ResultSetInterceptor();
    }
    
    @Order(1006)
    @Bean
    public MyDynamicDataSourceAutoRollbackInterceptor mMyDynamicDataSourceAutoRollbackInterceptor() {
        return new MyDynamicDataSourceAutoRollbackInterceptor();
    }
    
    /* ---------- Mybatis 插件  ---------- */
    /* ---------- Mybatis Plus 插件  ---------- */
    
    /**
     * 逻辑删除插件
     */
    @Order(101)
    @Bean("myLogicDeleteInnerInterceptor")
    @ConditionalOnProperty(prefix = "mybatis-plus.global-config.db-config", name = "logic-delete-field")
    public MyLogicDeleteInnerInterceptor mpLogicDeleteInnerInterceptor(MybatisPlusProperties mybatisPlusProperties) {
        MyLogicDeleteInnerInterceptor myLogicDeleteInnerInterceptor = new MyLogicDeleteInnerInterceptor();
        myLogicDeleteInnerInterceptor.setLogicDeleteHandler(new LogicDeleteHandler() {
            @Override
            public Expression getNotDeletedValue() {
                String logicNotDeleteValue = mybatisPlusProperties.getGlobalConfig()
                        .getDbConfig()
                        .getLogicNotDeleteValue();
                if (logicNotDeleteValue == null || "null".equals(logicNotDeleteValue)) {
                    return new NullValue();
                } else {
                    try {
                        return new LongValue(logicNotDeleteValue);
                    } catch (Exception e) {
                        return new StringValue(logicNotDeleteValue);
                    }
                }
            }
            
            @Override
            public String getLogicDeleteColumn() {
                // 逻辑删除表里的字段名
                return configValueUtil.getLogicDeleteColumn();
            }
        });
        return myLogicDeleteInnerInterceptor;
    }
    
    /**
     * 字段隔离租户插件
     */
    @Order(102)
    @Bean("myTenantLineInnerInterceptor")
    @ConditionalOnProperty(prefix = "config", name = "MultiTenancy", havingValue = "true")
    public TenantLineInnerInterceptor mpTenantLineInnerInterceptor() {
        TenantLineInnerInterceptor tenantLineInnerInterceptor = new MyTenantLineInnerInterceptor();
        tenantLineInnerInterceptor.setTenantLineHandler(new TenantLineHandler() {
            @Override
            public Expression getTenantId() {
                return new StringValue(TenantHolder.getDatasourceName());
            }
            
            @Override
            public String getTenantIdColumn() {
                return configValueUtil.getMultiTenantColumn();
            }
            
            @Override
            public boolean ignoreTable(String tableName) {
                return configValueUtil.getMultiTenantIgnoreTable().contains(tableName.toLowerCase());
            }
        });
        return tenantLineInnerInterceptor;
    }
    
    /**
     * 库隔离租户插件
     */
    @Order(103)
    @Bean("mySchemaInnerInterceptor")
    @ConditionalOnProperty(prefix = "config", name = "MultiTenancy", havingValue = "true")
    public DynamicTableNameInnerInterceptor mpSchemaInnerInterceptor() {
        DbLinkEntity dbLinkEntity = dataSourceUtil.init();
        DbBase dbBase = DbTypeUtil.getDb(dbLinkEntity);
        DynamicTableNameInnerInterceptor dynamicTableNameInnerInterceptor = new MySchemaInnerInterceptor();
        dynamicTableNameInnerInterceptor.setTableNameHandler((sql, tableName) -> {
            boolean ignoreTable = configValueUtil.getMultiTenantIgnoreTable().contains(tableName.toLowerCase());
            if (StringUtil.isNotEmpty(TenantHolder.getDatasourceName()) && !ignoreTable) {
                return dbBase.getDynamicTableName(tableName);
            }
            return tableName;
        });
        return dynamicTableNameInnerInterceptor;
    }
    
    /**
     * MP 分页插件
     */
    @Order(201)
    @Bean
    public PaginationInnerInterceptor mpPaginationInnerInterceptor() {
        // 不指定数据库类型会动态生效 多数据源不能指定数据库类型
        return new PaginationInnerInterceptor();
    }
    
    /**
     * 乐观锁插件
     */
    @Order(202)
    @Bean
    public OptimisticLockerInnerInterceptor mpOptimisticLockerInnerInterceptor() {
        return new OptimisticLockerInnerInterceptor();
    }
    
    /* ---------- Mybatis Plus 插件  ---------- */
    /* ---------- Mybatis Plus 配置  ---------- */
    
    @Bean
    public ConfigurationCustomizer myConfigurationCustomizer() {
        return configuration -> {
            // 调整 MybatisConfiguration
        };
    }
    
    @Bean
    public SqlSessionFactoryBeanCustomizer mySqlSessionFactoryBeanCustomizer() {
        return factoryBean -> {
            // 调整 SqlSessionFactoryBeanCustomizer
        };
    }
    
    @Bean
    @ConditionalOnMissingBean
    public IdentifierGenerator myIdentifierGenerator() {
        return entity -> RandomUtil.nextId();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public MetaObjectHandler metaObjectHandler() {
        return new MybatisPlusMetaObjectHandler();
    }
    
    @Bean
    @Primary
    @ConditionalOnMissingBean
    public MyDefaultSqlInjector sqlInjector() {
        return new MyDefaultSqlInjector(new MPJSqlInjector());
    }
    
    /* ---------- Mybatis Plus 配置  ---------- */
    
    /**
     * 服务中查询其他服务的表数据, 未引用Mapper无法初始化MybatisPlus的TableInfo对象, 无法判断逻辑删除情况, 初始化MybatisPlus所有Entity对象 微服务的情况才进行扫描
     *
     * @param sqlSessionFactory
     * @return
     */
    @Bean
    @ConditionalOnClass(name = "org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient")
    public Object scanAllEntity(SqlSessionFactory sqlSessionFactory) {
        ApplicationStartErrorCheck.addTask(() -> {
            Set<Class<?>> classes = ClassUtil.scanCandidateComponents("com.kingcmaioa",
                    c -> !Modifier.isAbstract(c.getModifiers()) && SuperBaseEntity.class.isAssignableFrom(c));
            for (Class<?> aClass : classes) {
                MapperBuilderAssistant builderAssistant = new MapperBuilderAssistant(
                        sqlSessionFactory.getConfiguration(), "resource");
                builderAssistant.setCurrentNamespace(aClass.getName());
                TableInfoHelper.initTableInfo(builderAssistant, aClass);
            }
        });
        return null;
    }
}
