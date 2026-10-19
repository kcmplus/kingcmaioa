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
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.XML;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import com.kingcmaioa.model.ai.AiFlowNodesModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.flow.xml.Definitions;
import com.kingcmaioa.util.flow.xml.XmlModel;
import com.kingcmaioa.util.flow.xml.diagram.Bounds;
import com.kingcmaioa.util.flow.xml.diagram.Diagram;
import com.kingcmaioa.util.flow.xml.diagram.Edge;
import com.kingcmaioa.util.flow.xml.diagram.Plane;
import com.kingcmaioa.util.flow.xml.diagram.Shape;
import com.kingcmaioa.util.flow.xml.diagram.Waypoint;
import com.kingcmaioa.util.flow.xml.process.Condition;
import com.kingcmaioa.util.flow.xml.process.Event;
import com.kingcmaioa.util.flow.xml.process.Process;
import com.kingcmaioa.util.flow.xml.process.Sequence;
import com.kingcmaioa.util.flow.xml.process.Task;
import com.kingcmaioa.util.text.CharsetKit;
import lombok.extern.slf4j.Slf4j;
import org.glassfish.jaxb.runtime.v2.ContextFactory;

import java.io.StringWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class FlowXmlUtil {
    
    private static final String START = "start";
    
    private static final String END = "end";
    
    private FlowXmlUtil() {
    }
    
    /**
     * 返回对象
     *
     * @param flowXml     xml
     * @param oldNodeCode 旧编码
     * @param isStart     是否开始节点
     */
    public static XmlModel model(String flowXml, String oldNodeCode, boolean isStart) {
        String xml = flowXml;
        try {
            xml = URLDecoder.decode(flowXml, CharsetKit.UTF_8);
        } catch (Exception e) {
            e.getStackTrace();
        }
        String newNodeCode = getNodeCode("Activity_");
        String newLineCode = getNodeCode("Flow_");
        xml = StringUtil.isNotEmpty(oldNodeCode) ? xml.replaceAll(oldNodeCode, newNodeCode) : xml;
        JSONObject jsonObject = XML.toJSONObject(xml);
        XmlModel xmlModel = JsonUtil.getJsonToBean(jsonObject, XmlModel.class);
        xmlModel.setNewNodeCode(newNodeCode);
        xmlModel.setNewLineCode(newLineCode);
        if (isStart) {
            return xmlModel;
        }
        
        Definitions definitions = xmlModel.getDefinitions();
        
        Process process = definitions.getProcess();
        
        // 节点配置
        List<Task> userTask = process.getUserTask();
        Task nodeConfig = userTask.stream()
                .filter(e -> Objects.equals(e.getId(), newNodeCode))
                .findFirst()
                .orElse(null);
        // 进线配置
        List<Sequence> sequenceFlow = process.getSequenceFlow();
        Sequence incomLine = sequenceFlow.stream()
                .filter(e -> Objects.equals(e.getTargetRef(), newNodeCode))
                .findFirst()
                .orElse(null);
        
        if (nodeConfig == null || incomLine == null) {
            return xmlModel;
        }
        
        // 还原当前节点配置
        Task nodeConfigOld = JsonUtil.getJsonToBean(nodeConfig, Task.class);
        Sequence incomLineOld = JsonUtil.getJsonToBean(incomLine, Sequence.class);
        nodeConfigOld.setId(oldNodeCode);
        nodeConfigOld.setOutgoing(Collections.singletonList(newLineCode));
        incomLineOld.setTargetRef(oldNodeCode);
        
        // 更新新节点配置
        nodeConfig.setIncoming(Collections.singletonList(newLineCode));
        incomLine.setId(newLineCode);
        incomLine.setSourceRef(oldNodeCode);
        Condition conditionExpression =
                incomLine.getConditionExpression() != null ? incomLine.getConditionExpression() : new Condition();
        conditionExpression.setContent("${" + newLineCode + "}");
        incomLine.setConditionExpression(conditionExpression);
        
        userTask.add(nodeConfigOld);
        sequenceFlow.add(incomLineOld);
        
        Diagram bpmnDiagram = definitions.getBpmnDiagram();
        bpmnDiagram(bpmnDiagram, oldNodeCode, newLineCode);
        
        return xmlModel;
    }
    
    /**
     * 调整流程对象
     *
     * @param bpmnDiagram 流程对象
     * @param oldNodeCode 旧编码
     * @param newLineCode 新编码
     */
    private static void bpmnDiagram(Diagram bpmnDiagram, String oldNodeCode, String newLineCode) {
        Plane bpmnPlane = bpmnDiagram.getBpmnPlane();
        List<Shape> bpmnShape = bpmnPlane.getBpmnShape();
        Shape shape = new Shape();
        shape.setId(oldNodeCode + "_di");
        shape.setBpmnElement(oldNodeCode);
        bpmnShape.add(shape);
        
        List<Edge> bpmnEdge = bpmnPlane.getBpmnEdge();
        Edge edge = new Edge();
        edge.setId(newLineCode + "_di");
        edge.setBpmnElement(newLineCode);
        List<Waypoint> waypointList = Collections.singletonList(new Waypoint());
        edge.setWaypoint(waypointList);
        bpmnEdge.add(edge);
    }
    
    /**
     * 返回流程数据
     *
     * @param xmlModel 参数
     */
    public static String xml(XmlModel xmlModel) {
        String xml = "";
        try {
            Definitions definitions = xmlModel != null ? xmlModel.getDefinitions() : new Definitions();
            JAXBContext context = ContextFactory.createContext(new Class[]{Definitions.class}, null);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            StringWriter writer = new StringWriter();
            marshaller.marshal(definitions, writer);
            xml = URLEncoder.encode(writer.toString(), CharsetKit.UTF_8).replace("+", "%20");
        } catch (Exception e) {
            log.error("xml生成失败: {}", e.getMessage(), e);
        }
        return xml;
    }
    
    /**
     * 返回流程新数据
     *
     * @param flowXml xml
     */
    public static String xml(String flowXml) {
        String xml = flowXml;
        try {
            xml = URLDecoder.decode(flowXml, CharsetKit.UTF_8);
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (StringUtil.isEmpty(xml)) {
            return xml;
        }
        JSONObject jsonObject = XML.toJSONObject(xml);
        XmlModel xmlModel = JsonUtil.getJsonToBean(jsonObject, XmlModel.class);
        Definitions definitions = xmlModel.getDefinitions();
        Process process = definitions.getProcess();
        List<Sequence> sequenceFlow = process.getSequenceFlow();
        for (Sequence sequence : sequenceFlow) {
            String id = sequence.getId();
            Condition condition = sequence.getConditionExpression();
            if (!Objects.equals(condition.getContent(), "${" + id + "}")) {
                condition.setContent("${" + id + "}");
            }
            sequence.setConditionExpression(condition);
        }
        return xml(xmlModel);
    }
    
    /**
     * 返回新编码
     *
     * @param prefix 前缀
     */
    private static String getNodeCode(String prefix) {
        return prefix + RandomUtil.randomString(7);
    }
    
    /**
     * 组装流程数据
     *
     * @param aiFlowModel 流程节点
     */
    public static String getWorkFlowAi(List<AiFlowNodesModel> aiFlowModel) {
        if (CollUtil.isEmpty(aiFlowModel)) {
            return "";
        }
        AiFlowNodesModel startModel = aiFlowModel.stream()
                .filter(e -> START.equals(e.getType()))
                .findFirst()
                .orElse(null);
        
        if (startModel == null) {
            return "";
        }
        List<AiFlowNodesModel> endList = aiFlowModel.stream()
                .filter(e -> END.equals(e.getType()))
                .collect(Collectors.toList());
        List<String> endCodeList = endList.stream().map(AiFlowNodesModel::getEnCode).collect(Collectors.toList());
        
        for (AiFlowNodesModel model : aiFlowModel) {
            List<String> nextId = model.getNextId() != null ? model.getNextId() : new ArrayList<>();
            Set<String> nextList = new HashSet<>();
            for (String code : nextId) {
                AiFlowNodesModel aiModel = aiFlowModel.stream()
                        .filter(e -> e.getEnCode().equals(code))
                        .findFirst()
                        .orElse(null);
                if (endCodeList.contains(code) || aiModel == null) {
                    nextList.add(END);
                } else {
                    nextList.add(code);
                }
            }
            if (nextList.isEmpty()) {
                nextList.add(END);
            }
            model.setNextId(new ArrayList<>(nextList));
        }
        
        aiFlowModel.removeAll(endList);
        
        AiFlowNodesModel end = new AiFlowNodesModel();
        end.setType(END);
        end.setEnCode(END);
        end.setName("流程结束");
        aiFlowModel.add(end);
        
        Definitions definitions = new Definitions();
        List<String> idList = new ArrayList<>();
        for (AiFlowNodesModel model : aiFlowModel) {
            model.setId(getNodeCode("Activity_"));
        }
        flowXml(definitions, null, startModel, aiFlowModel, idList);
        XmlModel xmlModel = new XmlModel();
        xmlModel.setDefinitions(definitions);
        String xml = xml(xmlModel);
        return xml;
    }
    
    /**
     * 组装流程数据
     *
     * @param definitions  对象
     * @param incoming     进线
     * @param model        对象
     * @param aiFlowModels 流程数据
     * @param idList       节点数据
     */
    private static void flowXml(Definitions definitions, String incoming, AiFlowNodesModel model,
            List<AiFlowNodesModel> aiFlowModels, List<String> idList) {
        if (model == null || idList.contains(model.getId())) {
            return;
        }
        
        Process process = definitions.getProcess();
        Diagram bpmnDiagram = definitions.getBpmnDiagram();
        Plane bpmnPlane = bpmnDiagram.getBpmnPlane();
        
        idList.add(model.getId());
        
        Map<String, AiFlowNodesModel> flowCodeMap = new HashMap<>();
        List<String> nextId = model.getNextId() != null ? model.getNextId() : new ArrayList<>();
        for (String id : nextId) {
            List<AiFlowNodesModel> nextModelList = aiFlowModels.stream()
                    .filter(e -> Objects.equals(id, e.getEnCode()))
                    .collect(Collectors.toList());
            for (AiFlowNodesModel nextModel : nextModelList) {
                //线的走向
                String flowCode = getNodeCode("Flow_");
                List<Sequence> sequenceFlow =
                        process.getSequenceFlow() != null ? process.getSequenceFlow() : new ArrayList<>();
                Sequence sequence = new Sequence();
                sequence.setId(flowCode);
                flowCodeMap.put(flowCode, nextModel);
                sequence.setSourceRef(model.getId());
                sequence.setTargetRef(nextModel.getId());
                sequenceFlow.add(sequence);
                process.setSequenceFlow(sequenceFlow);
                
                //线的画布
                List<Edge> bpmnEdge = bpmnPlane.getBpmnEdge() != null ? bpmnPlane.getBpmnEdge() : new ArrayList<>();
                Edge edge = new Edge();
                edge.setWaypoint(Collections.singletonList(new Waypoint()));
                edge.setId(flowCode + "_di");
                edge.setBpmnElement(flowCode);
                bpmnEdge.add(edge);
                bpmnPlane.setBpmnEdge(bpmnEdge);
            }
        }
        
        //开始、结束
        Event event = new Event();
        event.setId(model.getId());
        event.setOutgoing(new ArrayList<>(flowCodeMap.keySet()));
        if (StringUtil.isNotEmpty(incoming)) {
            event.setIncoming(Collections.singletonList(incoming));
        }
        
        //用户节点
        Task task = new Task();
        task.setId(model.getId());
        task.setOutgoing(new ArrayList<>(flowCodeMap.keySet()));
        if (StringUtil.isNotEmpty(incoming)) {
            task.setIncoming(Collections.singletonList(incoming));
        }
        
        boolean isStart = START.equals(model.getType());
        boolean isEnd = END.equals(model.getType());
        
        Shape shape = new Shape();
        shape.setId(model.getId() + "_di");
        shape.setBpmnElement(model.getId());
        
        if (isStart || isEnd) {
            if (isStart) {
                process.setStartEvent(event);
            } else {
                process.setEndEvent(event);
            }
            Bounds bounds = new Bounds();
            bounds.setWidth("90");
            bounds.setHeight("32");
            shape.setBounds(bounds);
        } else {
            List<Task> userTask = process.getUserTask() != null ? process.getUserTask() : new ArrayList<>();
            userTask.add(task);
            process.setUserTask(userTask);
        }
        List<Shape> shapes = bpmnPlane.getBpmnShape() != null ? bpmnPlane.getBpmnShape() : new ArrayList<>();
        shapes.add(shape);
        bpmnPlane.setBpmnShape(shapes);
        for (Map.Entry<String, AiFlowNodesModel> object : flowCodeMap.entrySet()) {
            String key = object.getKey();
            AiFlowNodesModel nextModel = object.getValue();
            flowXml(definitions, key, nextModel, aiFlowModels, idList);
        }
    }
    
}
