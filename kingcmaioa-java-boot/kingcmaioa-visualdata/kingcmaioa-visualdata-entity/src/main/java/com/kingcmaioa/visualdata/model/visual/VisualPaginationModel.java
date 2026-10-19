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
package com.kingcmaioa.visualdata.model.visual;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.visualdata.model.VisualPagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class VisualPaginationModel extends VisualPagination {
    
    @Schema(description = "分类")
    private Integer category;
    
    @Schema(description = "名称")
    private String title;
    
    @Schema(description = "名称")
    private String categoryValue;
    
    @Schema(description = "名称")
    private String name;
    
    @Schema(description = "名称")
    private String globalName;
    
    @Schema(description = "名称")
    private String assetsName;
    
    @Schema(description = "组件类型(0,1)")
    private Integer type;
    
    @Schema(description = "上级编码")
    private String parentId;
    
}
