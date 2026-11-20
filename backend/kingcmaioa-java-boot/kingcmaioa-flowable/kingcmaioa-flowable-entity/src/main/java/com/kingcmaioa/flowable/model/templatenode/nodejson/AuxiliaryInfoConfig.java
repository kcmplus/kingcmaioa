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
package com.kingcmaioa.flowable.model.templatenode.nodejson;

import com.kingcmaioa.flowable.enums.ConfigEnum;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/12/4 14:25
 */
@Data
public class AuxiliaryInfoConfig {
    
    private Integer on = ConfigEnum.NONE.getType();
    
    private String content;
    
    private List<Map<String, Object>> linkList = new ArrayList<>();
    
    private List<Map<String, Object>> dataList = new ArrayList<>();
    
    private List<Map<String, Object>> fileList = new ArrayList<>();
    
    /**
     * 数据读取范围，近七天、近一个月、近半年、近一年、全部
     */
    private Integer dataRange = 0;
}
