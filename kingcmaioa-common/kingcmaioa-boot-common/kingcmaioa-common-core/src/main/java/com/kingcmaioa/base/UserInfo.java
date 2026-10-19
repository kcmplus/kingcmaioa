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
package com.kingcmaioa.base;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 登录者信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@Data
public class UserInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 唯一Id
     */
    private String id;
    
    /**
     * 用户主键
     */
    private String userId;
    
    /**
     * 用户账户
     */
    private String userAccount;
    
    /**
     * 用户姓名
     */
    private String userName;
    
    /**
     * 用户头像
     */
    private String userIcon;
    
    /**
     * 用户性别
     */
    private String userGender;
    
    /**
     * 主题
     */
    private String theme;
    
    private List<String> organizeIds;
    
    private List<String> positionIds;
    
    private List<String> groupIds;
    
    private List<String> roleIds;
    
    /**
     * 当前身份
     */
    private String currentStandId;
    
    /**
     * 当前组织
     */
    private String organizeId;
    
    /**
     * 当前岗位
     */
    private String positionId;
    
    /**
     * 机构主键
     */
    private String departmentId;
    
    /**
     * 我的主管
     */
    private String managerId;
    
    /**
     * 下属机构
     */
    private List<String> subOrganizeIds;
    
    /**
     * 我的下属
     */
    private List<String> subordinateIds;
    
    /**
     * 登录时间
     */
    private String loginTime;
    
    /**
     * 登录IP地址
     */
    private String loginIpAddress;
    
    /**
     * 登录IP地址所在城市
     */
    private String loginIpAddressName;
    
    /**
     * 登录MAC地址
     */
    private String macAddress;
    
    /**
     * 登录平台设备(UA)
     */
    private String loginPlatForm;
    
    /**
     * 登录平台名称
     */
    private String loginDevice;
    
    /**
     * 上次登录时间
     */
    private Date prevLoginTime;
    
    /**
     * 上次登录IP地址
     */
    private String prevLoginIpAddress;
    
    /**
     * 上次登录IP地址所在城市
     */
    private String prevLoginIpAddressName;
    
    /**
     * 是否超级管理员
     */
    private Boolean isAdministrator = true;
    
    /**
     * 过期时间
     */
    private Date overdueTime;
    
    /**
     * 系统配置超时时间
     */
    private Integer tokenTimeout;
    
    /**
     * 租户编码
     */
    private String tenantId;
    
    private String tenantDbConnectionString;
    
    /**
     * 租户数据源类型
     *
     * @see com.kingcmaioa.model.tenant.TenantVO
     */
    private int tenantDbType;
    
    private String portalId;
    
    /**
     * 系统id
     */
    private String systemId;
    
    /**
     * APP系统id
     */
    private String appSystemId;
    
    /**
     * 登录类型
     */
    private String grantType;
    
    /**
     * 单点登录用户票据, 用于单点注销
     */
    private String onlineTicket;
    
    /**
     * Token
     */
    private String token;
    
    /**
     * SecurityKey
     */
    private String securityKey;
    
    /**
     * appSecret
     */
    private String appSecret;
    
    /**
     * 用户信息实现接口
     */
    private String userDetailKey;
    
    /**
     * 浏览器
     */
    private String browser;
    
    /**
     * 所属组织
     */
    private String organize;
    
    /**
     * 独立URL Code
     */
    private String systemCode;
    
    /**
     * 是否后台管理
     */
    private Integer isBackend;
    
    /**
     * 是否开发者角色
     */
    private Boolean isDevRole = false;
    
    /**
     * 是否管理员角色
     */
    private Boolean isManageRole = false;
    
    /**
     * 是否使用者角色
     */
    private Boolean isUserRole = false;
    
    /**
     * 有其他自定义角色
     */
    private Boolean isOtherRole = false;
    
    /**
     * 是否运营者角色
     */
    private Boolean isOperaterRole = false;
    
    /**
     * 应用下是否有流程菜单 主应用判断全部，其他判断当前应用
     */
    private int workflowEnabled;
    
    /**
     * 登录成功随机一个id
     */
    private String sessionId;
    
    public String getTenantId() {
        if (StringUtils.isEmpty(tenantId)) {
            return "";
        }
        return tenantId;
    }
}
