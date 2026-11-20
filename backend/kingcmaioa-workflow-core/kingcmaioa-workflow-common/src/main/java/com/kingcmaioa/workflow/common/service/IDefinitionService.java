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
package com.kingcmaioa.workflow.common.service;


import com.kingcmaioa.workflow.common.model.fo.DefinitionDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeployFo;
import com.kingcmaioa.workflow.common.model.vo.DefinitionVo;
import com.kingcmaioa.workflow.common.model.vo.DeploymentVo;
import com.kingcmaioa.workflow.common.model.vo.FlowElementVo;

import java.util.List;

/**
 * 流程定义服务接口
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/3 11:36
 */
public interface IDefinitionService {
    /**
     * 部署流程定义
     *
     * @param fo {@link DefinitionDeployFo}
     * @return {@link DeploymentVo}
     * @since 2024/4/7 10:51
     **/
    DeploymentVo deployDefinition(DefinitionDeployFo fo);

    /**
     * 列表查询流程定义
     *
     * @return {@link List<DefinitionVo>}
     * @since 2024/4/7 11:23
     **/
    List<DefinitionVo> listDefinition();

    /**
     * 删除流程定义
     *
     * @param fo {@link DefinitionDeleteFo}
     * @return {@link boolean}
     * @since 2024/4/7 13:51
     **/
    boolean deleteDefinition(DefinitionDeleteFo fo);

    /**
     * 获取流程元素
     *
     * @param deploymentId 部署ID
     */
    List<FlowElementVo> getStructure(String deploymentId);
}
