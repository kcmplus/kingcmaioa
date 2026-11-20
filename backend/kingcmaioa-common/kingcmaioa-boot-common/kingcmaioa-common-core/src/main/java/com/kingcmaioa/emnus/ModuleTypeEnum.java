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
package com.kingcmaioa.emnus;

/**
 * 功能分类枚举
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-10-27
 */
public enum ModuleTypeEnum {
    /**
     * 数据集
     */
    SYSTEM_DATASET("bds"),
    /**
     * 数据接口类型
     */
    SYSTEM_DATAINTEFASE("bd"),
    /**
     * 数据接口变量
     */
    SYSTEM_DATAINTEFASE_VARIATE("ffa"),
    /**
     * 单据规则
     */
    SYSTEM_BILLRULE("bb"),
    /**
     * 菜单
     */
    SYSTEM_MODULE("bm"),
    /**
     * 数据建模
     */
    SYSTEM_DBTABLE("bdb"),
    /**
     * 数据字典
     */
    SYSTEM_DICTIONARYDATA("bdd"),
    /**
     * 打印模板
     */
    SYSTEM_PRINT("bp"),
    /**
     * 表单套件
     */
    SYSTEM_KIT("bvk"),
    /**
     * 大屏导出
     */
    VISUAL_DATA("vd"),
    /**
     * 在线开发
     */
    VISUAL_DEV("vdd"),
    /**
     * APP导出
     */
    VISUAL_APP("va"),
    /**
     * 门户导出
     */
    VISUAL_PORTAL("vp"),
    /**
     * 流程设计
     */
    FLOW_FLOWENGINE("ffe"),
    /**
     * 账号配置
     */
    ACCOUNT_CONFIG("mac"),
    /**
     * 消息模板
     */
    MESSAGE_TEMPLATE("mes"),
    /**
     * 消息模板
     */
    MESSAGE_SEND_CONFIG("msc"),
    /**
     * 流程表单
     */
    FLOW_FLOWDFORM("fff"),
    /**
     * 流程表单
     */
    BASE_INTEGRATE("bi"),
    /**
     * 报表
     */
    REPORT_TEMPLATE("rp"),
    /**
     * 标签
     */
    TAG("bq"),
    /**
     * 应用
     */
    BASE_SYSTEM("bs");
    
    private final String tableName;
    
    ModuleTypeEnum(String moduleName) {
        this.tableName = moduleName;
    }
    
    public String getTableName() {
        return tableName;
    }
    
}
