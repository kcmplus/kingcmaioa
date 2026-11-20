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
package com.kingcmaioa.message.util;

/**
 * 第三方工具实体类
 *
 * @author KINGCMAIOA
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/27 8:44
 */
public class SynThirdConsts {
    
    /**
     * 第三方工具类型(1:企业微信;2:钉钉) 改为 第三方工具类型(1:本地到企业微信;11:企业微信到本地;2:本地到钉钉;22:钉钉到本地)
     */
    public static final String THIRD_TYPE_QY = "1";
    
    public static final String THIRD_TYPE_QY_TO_SYS = "11";
    
    /**
     * 本地到钉钉
     */
    public static final String THIRD_TYPE_DING = "2";
    
    /**
     * 本地到飞书
     */
    public static final String THIRD_TYPE_LARK = "3";
    
    /**
     * 钉钉到本地
     */
    public static final String THIRD_TYPE_DING_TO_SYS = "22";
    
    /**
     * 数据类型(1:组织(公司与部门);2:用户)
     */
    public static final String DATA_TYPE_ORG = "1";
    
    public static final String DATA_TYPE_USER = "2";
    
    /**
     * 对象操作类型(add:创建;upd:修改)
     */
    public static final String OBJECT_OP_ADD = "add";
    
    public static final String OBJECT_OP_UPD = "upd";
    
    /**
     * 本系统组织对象类型(company:公司;department:部门)
     */
    public static final String OBJECT_TYPE_COMPANY = "company";
    
    public static final String OBJECT_TYPE_DEPARTMENT = "department";
    
    /**
     * 同步方向类型(1:本系统同步到第三方;2:第三方同步到本系统)
     */
    public static final Integer SYN_SYSTEM_TO_THIRD = 1;
    
    public static final Integer SYN_THIRD_TO_SYSTEM = 2;
    
    /**
     * 同步状态值(0:未同步;1:同步成功;2:同步失败)
     */
    public static final Integer SYN_STATE_NO = 0;
    
    public static final Integer SYN_STATE_OK = 1;
    
    public static final Integer SYN_STATE_FAIL = 2;
    
    /**
     * 企业微信的部门根节点ID
     */
    public static final String QY_ROOT_DEPT_ID = "1";
    
    /**
     * 钉钉的部门根节点ID
     */
    public static final Long DING_ROOT_DEPT_ID = 1L;
    
    public static final String CREAT_DEP = "create_department";
    
    public static final String UPDATE_DEP = "update_department";
    
    public static final String DELETE_DEP = "delete_department";
    
    public static final String LARK_DEP_ID_TYPE = "department_id";
    
    public static final String LARK_USER_ID_TYPE = "user_id";
    
    public static final String USER = "用户";
    
    public static final String ORG = "组织";
    
    public static final String SUCCESS = "成功";
    
    public static final String FAIL = "失败";
    
    SynThirdConsts() {
    }
    
}
