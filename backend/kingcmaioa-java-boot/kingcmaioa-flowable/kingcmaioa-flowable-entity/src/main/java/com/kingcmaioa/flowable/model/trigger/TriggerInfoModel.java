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
package com.kingcmaioa.flowable.model.trigger;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.entity.TriggerRecordEntity;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonInfoVO;
import com.kingcmaioa.flowable.model.templatenode.ButtonModel;
import com.kingcmaioa.flowable.model.templatenode.TaskNodeModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/21 10:35
 */
@Data
public class TriggerInfoModel {
    
    @Schema(description = "流程详情")
    private TemplateJsonInfoVO flowInfo;
    
    @Schema(description = "流转记录")
    private List<TriggerRecordEntity> recordList = new ArrayList<>();
    
    @Schema(description = "节点")
    private List<TaskNodeModel> nodeList = new ArrayList<>();
    
    @Schema(description = "按钮控制")
    private ButtonModel btnInfo = new ButtonModel();
    
    @Schema(description = "任务信息")
    private TriggerTaskModel taskInfo;
    
    @Schema(description = "最新的线的集合")
    private List<String> lineKeyList = new ArrayList<>();
}
