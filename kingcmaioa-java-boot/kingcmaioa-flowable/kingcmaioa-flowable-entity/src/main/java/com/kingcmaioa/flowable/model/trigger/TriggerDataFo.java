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

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/19 14:55
 */
@Data
public class TriggerDataFo {
    
    /**
     * 表单模板id
     */
    private String modelId;
    
    /**
     * 事件触发类型，1新增 2修改 3删除
     */
    private Integer trigger;
    
    /**
     * 数据id
     */
    private List<String> dataId = new ArrayList<>();
    
    /**
     * 删除，异步执行会存在数据先被删除的情况
     */
    private List<Map<String, Object>> dataMap = new ArrayList<>();
    
    /**
     * 发生修改的表单字段
     */
    private List<String> updateFields = new ArrayList<>();
}
