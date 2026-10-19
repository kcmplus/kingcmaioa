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
package com.kingcmaioa.tool.util;

import com.kingcmaioa.model.ai.AiFormModel;
import com.kingcmaioa.model.ai.VisualAiModel;
import com.kingcmaioa.model.ai.chat.ToolResponse;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.form.AiFormUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class CreateFormUtil {
    
    private static final String SECRET_ID = "e17e977fe98e43d0baabb327f70e6549";
    
    public static final String NAME = "createForm";
    
    private static final String DESCRIPTION = """
            ## 表单结构生成工具
            
            ### 工具功能
            根据业务需求智能生成完整的表单结构设计方案。支持主表和子表（一对多）设计，自动适配多种前端组件类型，适用于动态表单设计、低代码平台、数据建模等场景。
            
            ### 输入参数
            - **参数名**：`list`（必填）
            - **类型**：`Array<AiFormModel>`
            - **说明**：一个数组，每个元素代表一个数据表（主表或子表）。
            
            #### AiFormModel 对象结构
            | 属性名 | 类型 | 必填 | 说明 |
            |--------|------|------|------|
            | `tableTitle` | string | 是 | 表中文名称，如“订单主表” |
            | `tableName` | string | 是 | 表英文名称，建议下划线命名（如 `order_main`），**禁止使用数据库保留字**（如 `order`、`group`、`select` 等，应加后缀如 `_info`、`_ref`） |
            | `fields` | `Array<AiFormFieldModel>` | 是 | 该表包含的字段列表，至少一个字段 |
            
            #### AiFormFieldModel 字段结构
            | 属性名 | 类型 | 必填 | 说明 |
            |--------|------|------|------|
            | `fieldTitle` | string | 是 | 字段中文显示名，简洁明确 |
            | `fieldName` | string | 是 | 字段英文名（驼峰或下划线），**禁止使用保留字**（如 `key`、`value`、`status` 等，建议加业务前缀或后缀） |
            | `fieldDbType` | string | 是 | 数据库字段类型，如 `varchar`、`int`、`datetime`、`text`、`decimal` 等 |
            | `fieldComponent` | string | 是 | 表单组件类型，**必须来自下方白名单** |
            | `fieldOptions` | `Array<{id: string, fullName: string}>` | 条件必填 | 仅当 `fieldComponent` 为 `radio`、`checkbox`、`select` 时**必须提供**，其他组件无需此属性 |
            
            ### 组件白名单（fieldComponent 可选值）
            - 基础输入：`input`、`textarea`、`inputNumber`
            - 选择操作：`switch`、`radio`、`checkbox`、`select`、`slider`、`rate`、`colorPicker`
            - 时间日期：`datePicker`、`timePicker`
            - 文件媒体：`uploadFile`、`uploadImg`
            - 富文本：`editor`
            - 组织人员：`organizeSelect`、`posSelect`、`userSelect`、`roleSelect`
            - 地理位置：`areaSelect`、`location`
            - 签批签名：`signature`、`sign`
            
            > 严禁使用白名单以外的任何组件名称，否则工具将拒绝处理。
            
            ### 输出结果
            工具返回一个标准的 JSON 数组，结构与输入 `list` 一致（包含完整的表信息和字段定义），但会进行合法性校验并补全缺失的默认值（如有）。调用方应直接使用该 JSON 作为最终表单设计方案。
            
            ### 示例输入
            ```json
            [
              {
                "tableTitle": "商城订单",
                "tableName": "online_order_form",
                "fields": [
                  {
                    "fieldTitle": "订单编号",
                    "fieldName": "order_id",
                    "fieldDbType": "varchar",
                    "fieldComponent": "input"
                  },
                  {
                    "fieldTitle": "订单状态",
                    "fieldName": "order_status",
                    "fieldDbType": "int",
                    "fieldComponent": "radio",
                    "fieldOptions": [
                      {"id": "1", "fullName": "未付款"},
                      {"id": "2", "fullName": "已付款"}
                    ]
                  }
                ]
              }
            ]
            ```
            
            ### 使用建议
            - 调用前请根据业务场景主动补全核心字段（如编号、状态、创建时间、创建人等），确保表单结构完整。
            - 若业务涉及主从表（如订单+商品明细），请将主表和从表分别作为两个 `AiFormModel` 对象放入 `list` 数组。
            - 所有字段英文名必须规避编程语言和数据库的保留字，推荐使用 `xxx_id`、`xxx_status`、`xxx_name` 等明确含义的命名。
            """;
    
    /**
     * 生成 ToolCallback 实例
     */
    public static ToolCallback createTool() {
        return FunctionToolCallback.builder(NAME, (CreateFormRequest request) -> {
            if (log.isDebugEnabled()) {
                log.debug("{} arg: {}", NAME, JsonUtil.getObjectToString(request));
            }
            VisualAiModel model = AiFormUtil.formUtil(request.getList(), SECRET_ID, true);
            if (model == null) {
                return new ToolResponse().setError("表单生成失败");
            }
            return new ToolResponse().setData(model);
        }).description(DESCRIPTION).inputType(CreateFormRequest.class).build();
    }
    
    /**
     * 输入参数包装类
     */
    @Data
    public static class CreateFormRequest {
        
        private List<AiFormModel> list = new ArrayList<>();
    }
}
