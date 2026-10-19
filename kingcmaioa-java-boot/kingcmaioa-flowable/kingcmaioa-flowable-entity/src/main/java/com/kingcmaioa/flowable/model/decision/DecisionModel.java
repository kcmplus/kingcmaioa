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
package com.kingcmaioa.flowable.model.decision;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.model.templatenode.nodejson.GroupsModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.RuleModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Data
public class DecisionModel extends RuleModel {
    
    //------------------------决策异常-------------------
    
    /**
     * 判断方式
     **/
    @Schema(description = "判断方式")
    private Integer way = FlowNature.DECISION_AFTER;
    
    /**
     * 编码
     **/
    @Schema(description = "编码")
    private Integer code;
    
    /**
     * 描述
     **/
    @Schema(description = "描述")
    private String msg;
    
    //------------------------规则集-------------------
    
    /**
     * 规则集
     */
    @Schema(description = "规则集")
    private Integer resultType = FlowNature.PASS;
    
    //------------------------赋值-------------------
    
    @Schema(description = "数据赋值")
    private List<GroupsModel> assignmentList = new ArrayList<>();
    
    //------------------------多元计算-------------------
    
    /**
     * 多元计算
     */
    @Schema(description = "多元计算")
    private String expression;
    
    //------------------------交叉决策-------------------
    
    /**
     * id
     */
    @Schema(description = "id")
    private String id;
    
    /**
     * 层级
     */
    @Schema(description = "层级")
    private Integer level = 0;
    
    /**
     * 列条件
     */
    @Schema(description = "列条件")
    private List<DecisionModel> topHeaders = new ArrayList<>();
    
    /**
     * 行条件
     */
    @Schema(description = "行条件")
    private List<DecisionModel> leftHeaders = new ArrayList<>();
    
    /**
     * 结果
     */
    @Schema(description = "结果")
    private Map<String, GroupsModel> resultData = new HashMap<>();
    
    /**
     * 列字段
     */
    @Schema(description = "列字段")
    private Map<Integer, String> topField = new HashMap<>();
    
    /**
     * 行字段
     */
    @Schema(description = "行字段")
    private Map<Integer, String> leftField = new HashMap<>();
    
    /**
     * 子集集合
     */
    @Schema(description = "子集集合")
    private List<DecisionModel> children = new ArrayList<>();
    
    //------------------------简单评分-------------------
    
    /**
     * 名称
     */
    @Schema(description = "名称")
    private String name;
    
    /**
     * 评分求和
     */
    @Schema(description = "评分求和")
    private Integer compute = FlowNature.SCORE;
    
    /**
     * 权重值
     */
    @Schema(description = "权重值")
    private Integer weight = 100;
    
    /**
     * 评分设置
     */
    @Schema(description = "评分设置")
    private List<DecisionModel> data = new ArrayList<>();
    
    /**
     * 评分条件
     */
    @Schema(description = "评分条件")
    private List<GroupsModel> scorecardsSettings = new ArrayList<>();
    
}
