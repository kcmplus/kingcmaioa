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
package com.kingcmaioa.util.flow.xml;

import com.alibaba.fastjson2.annotation.JSONField;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import com.kingcmaioa.util.flow.xml.diagram.Diagram;
import com.kingcmaioa.util.flow.xml.process.Process;
import lombok.Data;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "bpmn2:definitions")
public class Definitions {
    
    @JSONField(name = "xmlns:xsi")
    @XmlAttribute(name = "xmlns:xsi")
    private String xsi = "http://www.w3.org/2001/XMLSchema-instance";
    
    @JSONField(name = "xmlns:bpmn2")
    @XmlAttribute(name = "xmlns:bpmn2")
    private String bpmn2 = "http://www.omg.org/spec/BPMN/20100524/MODEL";
    
    @JSONField(name = "xmlns:bpmndi")
    @XmlAttribute(name = "xmlns:bpmndi")
    private String bpmndi = "http://www.omg.org/spec/BPMN/20100524/DI";
    
    @JSONField(name = "xmlns:dc")
    @XmlAttribute(name = "xmlns:dc")
    private String dc = "http://www.omg.org/spec/DD/20100524/DC";
    
    @JSONField(name = "xmlns:di")
    @XmlAttribute(name = "xmlns:di")
    private String di = "http://www.omg.org/spec/DD/20100524/DI";
    
    @XmlAttribute
    private String id = "sample-diagram";
    
    @XmlAttribute
    private String targetNamespace = "http://www.flowable.org/processdef";
    
    @JSONField(name = "xsi:schemaLocation")
    @XmlAttribute(name = "xsi:schemaLocation")
    private String schemaLocation = "http://www.omg.org/spec/BPMN/20100524/MODEL BPMN20.xsd";
    
    @JSONField(name = "bpmn2:process")
    @XmlElement(name = "bpmn2:process")
    private Process process = new Process();
    
    @JSONField(name = "bpmndi:BPMNDiagram")
    @XmlElement(name = "bpmndi:BPMNDiagram")
    private Diagram bpmnDiagram = new Diagram();
    
}
