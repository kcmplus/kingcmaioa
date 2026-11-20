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
package com.kingcmaioa.util.flow;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiFlowModel;
import com.kingcmaioa.model.ai.AiFlowNodesModel;
import com.kingcmaioa.model.ai.FlowAiModel;
import com.kingcmaioa.util.JsonUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AiFlowUtil {
    
    public static FlowAiModel getFlowXml(List<AiFlowModel> list, String category, boolean isRandom) {
        FlowAiModel model = flow(list, new ArrayList<>());
        if (model != null) {
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            model.setCategory(category);
            model.setFullName(model.getFullName() + (isRandom ? copyNum : ""));
        }
        return model;
    }
    
    public static FlowAiModel getFlowXml(String content, String category, boolean isRandom) {
        FlowAiModel model = getFlowModel(content, new ArrayList<>());
        if (model != null) {
            String copyNum = UUID.randomUUID().toString().substring(0, 5);
            model.setCategory(category);
            model.setFullName(model.getFullName() + (isRandom ? copyNum : ""));
        }
        return model;
    }
    
    private static FlowAiModel getFlowModel(String content, List<AiFlowNodesModel> nodeList) {
        try {
            int startIndex = content.indexOf("[");
            int endIndex = content.lastIndexOf("]");
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                content = content.substring(startIndex, endIndex + 1).trim();
            }
            List<AiFlowModel> list = JsonUtil.getJsonToList(content, AiFlowModel.class);
            return flow(list, nodeList);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return null;
    }
    
    private static FlowAiModel flow(List<AiFlowModel> list, List<AiFlowNodesModel> nodeList) {
        if (CollUtil.isNotEmpty(list)) {
            FlowAiModel model = new FlowAiModel();
            AiFlowModel aiFlowModel = list.get(0);
            List<AiFlowNodesModel> nodes = aiFlowModel.getNodes();
            if (CollUtil.isEmpty(nodes) || ObjectUtil.isEmpty(aiFlowModel.getFlowTitle())) {
                throw new DataException("参数错误");
            }
            String formXml = FlowXmlUtil.getWorkFlowAi(nodes);
            nodeList.addAll(nodes);
            model.setFlowXml(formXml);
            model.setFullName(aiFlowModel.getFlowTitle());
            model.setIcon("icon-ym icon-ym-flow-line");
            return model;
        }
        return null;
    }
}
