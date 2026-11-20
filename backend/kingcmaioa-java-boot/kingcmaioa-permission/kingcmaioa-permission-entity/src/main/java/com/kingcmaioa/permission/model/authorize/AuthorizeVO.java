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
package com.kingcmaioa.permission.model.authorize;

import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.model.base.SystemBaeModel;
import com.kingcmaioa.base.model.button.ButtonModel;
import com.kingcmaioa.base.model.column.ColumnModel;
import com.kingcmaioa.base.model.form.ModuleFormModel;
import com.kingcmaioa.base.model.module.ModuleModel;
import com.kingcmaioa.base.model.resource.ResourceModel;
import com.kingcmaioa.model.login.UserSystemVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthorizeVO implements Serializable {
    
    /**
     * 功能
     */
    private List<ModuleModel> moduleList = new ArrayList<>();
    
    /**
     * 按钮
     */
    private List<ButtonModel> buttonList = new ArrayList<>();
    
    /**
     * 视图
     */
    private List<ColumnModel> columnList = new ArrayList<>();
    
    /**
     * 资源
     */
    private List<ResourceModel> resourceList = new ArrayList<>();
    
    /**
     * 表单
     */
    private List<ModuleFormModel> formsList = new ArrayList<>();
    
    /**
     * 系统
     */
    private List<SystemBaeModel> systemList = new ArrayList<>();
    
    /**
     * 身份
     */
    private List<UserSystemVO> standingList = new ArrayList<>();
    
    /**
     * 授权的流程id
     */
    private List<String> flowIdList = new ArrayList<>();
    
    /**
     * 当前系统
     */
    private SystemEntity currentSystem;
    
    /**
     * 其他属性
     */
    private OtherModel otherModel;
}
