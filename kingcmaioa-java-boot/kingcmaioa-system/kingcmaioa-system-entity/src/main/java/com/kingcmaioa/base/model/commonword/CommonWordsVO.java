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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * 审批常用语 Entity
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6
 * @copyrignt 高玥贸易有限公司
 * @date 2023-01-06
 */
@Data
@Schema(description = "CommonWords对象")
public class CommonWordsVO implements Serializable {
    
    @Schema(description = "自然主键")
    private String id;
    
    @Schema(description = "应用id")
    private List<String> systemIds;
    
    @Schema(description = "应用名称")
    private String systemNames;
    
    @Schema(description = "常用语")
    private String commonWordsText;
    
    @Schema(description = "常用语类型(0:系统,1:个人)")
    private Integer commonWordsType;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "使用次数")
    private Long usesNum;
    
    public void setSystemIds(String systemIds) {
        if (systemIds != null) {
            this.systemIds = Arrays.asList(systemIds.split(","));
        }
    }
}
