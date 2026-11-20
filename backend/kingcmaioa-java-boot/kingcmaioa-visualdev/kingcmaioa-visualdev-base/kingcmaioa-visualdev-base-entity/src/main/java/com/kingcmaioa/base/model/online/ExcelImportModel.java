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
package com.kingcmaioa.base.model.online;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * 在线开发导入数据结果集
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.3
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/9/6
 */
@Data
public class ExcelImportModel {
    
    /**
     * 导入成功条数
     */
    private int snum;
    
    /**
     * 导入失败条数
     */
    private int fnum;
    
    /**
     * 导入结果状态(0,成功  1，失败)
     */
    private int resultType;
    
    /**
     * 失败结果
     */
    private List<Map<String, Object>> failResult;
    
    /**
     * 数据字段
     */
    private List<Map<String, Object>> headerRow;
    
    /**
     * 集成调用哦个
     */
    private List<VisualdevModelDataInfoVO> dataInfoList = new ArrayList<>();
}
