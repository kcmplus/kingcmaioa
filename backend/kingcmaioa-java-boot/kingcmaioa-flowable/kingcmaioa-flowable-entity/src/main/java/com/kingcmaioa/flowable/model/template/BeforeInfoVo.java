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
package com.kingcmaioa.flowable.model.template;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.model.record.ProgressModel;
import com.kingcmaioa.flowable.model.record.RecordVo;
import com.kingcmaioa.flowable.model.task.TaskVo;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonInfoVO;
import com.kingcmaioa.flowable.model.templatenode.ButtonModel;
import com.kingcmaioa.flowable.model.templatenode.TaskNodeModel;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 发起、审批详情
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/17 15:32
 */
@Data
public class BeforeInfoVo implements Serializable {
    
    @Schema(description = "当前节点属性")
    private Map<String, Object> nodeProperties = new HashMap<>();
    
    @Schema(description = "表单详情")
    private Object formInfo;
    
    @Schema(description = "流程详情")
    private TemplateJsonInfoVO flowInfo;
    
    @Schema(description = "流程任务")
    private TaskVo taskInfo;
    
    /**
     * 用于节点的完成情况、经办人等
     */
    @Schema(description = "节点")
    private List<TaskNodeModel> nodeList = new ArrayList<>();
    
    @Schema(description = "流转记录")
    private List<RecordVo> recordList = new ArrayList<>();
    
    @Schema(description = "表单权限")
    private List<Map<String, Object>> formOperates = new ArrayList<>();
    
    @Schema(description = "表单数据")
    private Map<String, Object> formData = new HashMap<>();
    
    @Schema(description = "按钮控制")
    private ButtonModel btnInfo = new ButtonModel();
    
    @Schema(description = "进度")
    private List<ProgressModel> progressList = new ArrayList<>();
    
    @Schema(description = "草稿")
    private Map<String, Object> draftData;
    
    @Schema(description = "最新的线的集合")
    private List<String> lineKeyList = new ArrayList<>();
}
