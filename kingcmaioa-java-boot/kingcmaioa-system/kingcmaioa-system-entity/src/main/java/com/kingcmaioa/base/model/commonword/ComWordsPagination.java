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
package com.kingcmaioa.base.model.commonword;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.CommonWordsEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6
 * @copyrignt 高玥贸易有限公司
 * @date 2023-01-07
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ComWordsPagination extends Pagination {
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "类型：0-系统，1-个人")
    @NotNull(message = "必填")
    private Integer commonWordsType;
    
    public Page<CommonWordsEntity> getPage() {
        return new Page<>(getCurrentPage(), getPageSize(), getTotal());
    }
}
