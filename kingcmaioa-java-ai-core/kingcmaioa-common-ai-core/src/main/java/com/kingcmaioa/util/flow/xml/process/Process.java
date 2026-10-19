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
package com.kingcmaioa.util.flow.xml.process;

import com.alibaba.fastjson2.annotation.JSONField;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Data;

import java.util.List;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class Process {
    
    @XmlAttribute
    private String id = "Process_1";
    
    @XmlAttribute
    private Boolean isExecutable = true;
    
    @JSONField(name = "bpmn2:startEvent")
    @XmlElement(name = "bpmn2:startEvent")
    private Event startEvent;
    
    @JSONField(name = "bpmn2:userTask")
    @XmlElement(name = "bpmn2:userTask")
    private List<Task> userTask;
    
    @JSONField(name = "bpmn2:sequenceFlow")
    @XmlElement(name = "bpmn2:sequenceFlow")
    private List<Sequence> sequenceFlow;
    
    @JSONField(name = "bpmn2:endEvent")
    @XmlElement(name = "bpmn2:endEvent")
    private Event endEvent;
    
    @JSONField(name = "bpmn2:group")
    @XmlElement(name = "bpmn2:group")
    private List<Group> group;
    
    @JSONField(name = "bpmn2:inclusiveGateway")
    @XmlElement(name = "bpmn2:inclusiveGateway")
    private List<GateWay> inclusiveGateway;
    
    @JSONField(name = "bpmn2:exclusiveGateway")
    @XmlElement(name = "bpmn2:exclusiveGateway")
    private List<GateWay> exclusiveGateway;
    
    @JSONField(name = "bpmn2:parallelGateway")
    @XmlElement(name = "bpmn2:parallelGateway")
    private List<GateWay> parallelGateway;
    
}
