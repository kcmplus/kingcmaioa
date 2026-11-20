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
package com.kingcmaioa.constant;

/**
 * 接口数据配置系统变量
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024/6、29
 */
public class DataInterfaceVarConst {
    
    /**
     * 当前用户
     */
    public static final String USER = "@userId";
    
    /**
     * 当前用户及下属
     */
    public static final String USERANDSUB = "@userAndSub";
    
    /**
     * 当前用户及子孙下属
     */
    public static final String USERANDPROGENY = "@userAndProgeny";
    
    /**
     * 当前组织
     */
    public static final String ORG = "@organizeId";
    
    /**
     * 当前组织及子组织
     */
    public static final String ORGANDSUB = "@organizeAndSub";
    
    public static final String NEWORGANDSUB = "@organizationAndSub";
    
    /**
     * 当前组织及子孙组织
     */
    public static final String ORGANIZEANDPROGENY = "@organizeAndProgeny";
    
    public static final String NEWORGANIZEANDPROGENY = "@organizationAndProgeny";
    
    /**
     * 当前岗位
     */
    public static final String POSITIONID = "@positionId";
    
    /**
     * 当前岗位
     */
    public static final String POSITIONANDSUB = "@positionAndSub";
    
    /**
     * 当前岗位
     */
    public static final String POSITIONANDPROGENY = "@positionAndProgeny";
    
    /**
     * 当前分管组织
     */
    public static final String CHARORG = "@branchManageOrganize";
    
    /**
     * 页行数
     */
    public static final String PAGESIZE = "@pageSize";
    
    /**
     * 关键字
     */
    public static final String KEYWORD = "@keyword";
    
    /**
     * 当前页
     */
    public static final String CURRENTPAGE = "@currentPage";
    
    /**
     * 条数
     */
    public static final String OFFSETSIZE = "@offsetSize";
    
    /**
     * 真分页查询-指定数据key
     */
    public static final String SHOWKEY = "@showKey";
    
    /**
     * 真分页查询-指定数据value
     */
    public static final String SHOWVALUE = "@showValue";
    
    /**
     * 查询全部数据
     */
    public static final String SHOWALL = "@showAll";
    
    /**
     * 生成雪花id
     */
    public static final String ID = "@snowFlakeID";
    
    /**
     * 每次生成新的雪花id
     */
    public static final String ID_LOT = "@lotSnowID";
    
    /**
     * 表单id
     */
    public static final String FORM_ID = "@formId";
    
    /**
     * 当前部门
     */
    public static final String DEPID = "@depId";
    
    /**
     * 当前部门及下级部门
     */
    public static final String DEPANDSUBORDINATES = "@depAndSubordinates";
    
    /**
     * 当前时间
     */
    public static final String CURRENTTIME = "@currentTime";
    
    private DataInterfaceVarConst() {
    }
}
