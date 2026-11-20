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
package com.kingcmaioa.util;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.HostAccess;
import org.graalvm.polyglot.Value;

import java.util.function.Function;

/**
 * Java执行js代码工具类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/5/28 9:44
 */
public class JScriptUtil {
    
    /**
     * 数据接口通用定义函数
     */
    public static final String JSCONTENT =
            "var method = function(data) {" + "${jsContent}" + "};" + "var result = method(${data});"
                    + "if(typeof(result)=='object'){JSON.stringify(result);}else{result;};;";
    
    private JScriptUtil() {
    }
    
    @SuppressWarnings({"AliDeprecation", "deprecation"})
    public static Context createContext() {
        return Context.newBuilder("js")
                // 禁止查找任何 Java 类
                .allowHostClassLookup(s -> false)
                // 禁止 JS 调用 Java 对象/方法
                .allowHostAccess(HostAccess.NONE)
                // 禁止文件、网络等 I/O
                // 兼容Boot2版本调用过时接口
                .allowIO(false)
                // 禁止创建子进程
                .allowCreateProcess(false)
                // 禁止 native 访问
                .allowNativeAccess(false)
                // 显式关闭 all-access
                .allowAllAccess(false)
                // 开启实验属性
                .allowExperimentalOptions(true)
                // 禁用 foreign object 原型
                .option("js.foreign-object-prototype", Boolean.FALSE.toString())
                // 禁用 load() 函数（如果存在）
                .option("js.load", Boolean.FALSE.toString())
                // 禁用访问全局属性
                .option("js.global-property", Boolean.FALSE.toString())
                // 关闭警告
                .option("engine.WarnInterpreterOnly", Boolean.FALSE.toString()).build();
    }
    
    /**
     * 调用js代码
     *
     * @param script 脚本内容
     * @return 如果JS内返回的是对象 返回内容为ScriptObjectMirror
     */
    public static Object callJs(String script) {
        return callJs(script, null);
    }
    
    /**
     * 调用js代码
     *
     * @param script 脚本内容
     * @return 如果JS内返回的是对象 返回内容为ScriptObjectMirror
     */
    public static Object callJs(String script, Function<Value, Object> resultProcessor) {
        try (Context context = createContext()) {
            Value value = context.eval("js", script);
            if (resultProcessor != null) {
                return resultProcessor.apply(value);
            } else {
                if (value.isBoolean()) {
                    return value.asBoolean();
                } else if (value.isNumber()) {
                    if (value.fitsInInt()) {
                        return value.asInt();
                    } else if (value.fitsInLong()) {
                        return value.asLong();
                    } else if (value.fitsInDouble()) {
                        return value.asDouble();
                    } else {
                        return value.as(Number.class);
                    }
                } else {
                    return value.toString();
                }
            }
        }
    }
    
    /**
     * 调用js代码, 处理JSON数据 返回JSON数据
     *
     * @param dataProcessing 数据处理函数
     * @param data           JSON对象/数组
     * @return JSON对象/数组
     */
    public static Object callJs(String dataProcessing, Object data) {
        String jsContent = getJsContent(dataProcessing);
        if (StringUtil.isEmpty(dataProcessing)) {
            return data;
        }
        String replace = JSCONTENT.replace("${jsContent}", jsContent);
        replace = replace.replace("${data}", JsonUtil.getObjectToString(data));
        Object result = callJs(replace);
        
        try {
            return JsonUtil.stringToMap(result.toString());
        } catch (Exception e) {
            try {
                return JsonUtil.getJsonToListMap(result.toString());
            } catch (Exception exception) {
                return result;
            }
        }
    }
    
    /**
     * JS执行结果转换
     *
     * @param value
     * @return
     */
    public static Object convertValue(Value value) {
        if (value == null || value.isNull()) {
            return null;
        }
        if (value.isBoolean()) {
            return value.asBoolean();
        }
        if (value.isNumber()) {
            if (value.fitsInInt()) {
                return value.asInt();
            } else if (value.fitsInLong()) {
                return value.asLong();
            } else if (value.fitsInDouble()) {
                return value.asDouble();
            } else {
                return value.as(Number.class);
            }
        }
        if (value.isString()) {
            return value.asString();
        }
        if (value.hasArrayElements()) {
            long size = value.getArraySize();
            java.util.List<Object> list = new java.util.ArrayList<>();
            for (long i = 0; i < size; i++) {
                list.add(convertValue(value.getArrayElement(i)));
            }
            return list;
        }
        if (value.hasMembers()) {
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            for (String key : value.getMemberKeys()) {
                map.put(key, convertValue(value.getMember(key)));
            }
            return map;
        }
        if (value.isHostObject()) {
            return value.asHostObject();
        }
        
        return value.toString();
    }
    
    /**
     * 返回js内容
     *
     * @param dataProcessing
     * @return
     */
    public static String getJsContent(String dataProcessing) {
        if (StringUtil.isNotEmpty(dataProcessing) && !dataProcessing.isEmpty()) {
            // 获取位置
            int indexOf = dataProcessing.indexOf("{");
            if (indexOf > -1) {
                dataProcessing = dataProcessing.substring(indexOf + 1);
            }
            int lastIndexOf = dataProcessing.lastIndexOf("}");
            if (lastIndexOf > -1) {
                dataProcessing = dataProcessing.substring(0, lastIndexOf);
            }
            return dataProcessing;
        }
        return "";
    }
    
}
