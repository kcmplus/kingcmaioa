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
package com.kingcmaioa.base.model.dataset;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "数据集树形属性")
@NoArgsConstructor
@AllArgsConstructor
public class DataSetTree extends SumTree<DataSetTree> {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "数据集名称")
    private String fullName;
    
    @Schema(description = "分类：0-目录，1-数据")
    private Integer type;
    
    @Schema(description = "数据集名称")
    private String parentId;
    
    @Schema(description = "接口类型：0-数据集，1-数据服务")
    private Integer interfaceType;
}
