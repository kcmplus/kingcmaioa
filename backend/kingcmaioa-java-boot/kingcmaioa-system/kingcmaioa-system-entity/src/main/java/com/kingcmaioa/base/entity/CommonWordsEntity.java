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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批常用语 Entity
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6
 * @copyrignt 高玥贸易有限公司
 * @date 2023-01-06
 */
@EqualsAndHashCode(callSuper = true)
@TableName("base_common_words")
@Schema(description = "CommonWords对象", name = "审批常用语")
@Data
public class CommonWordsEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> {
    
    /**
     * 应用id
     */
    @TableField("f_system_ids")
    private String systemIds;
    
    /**
     * 常用语
     */
    @TableField("f_common_words_text")
    private String commonWordsText;
    
    /**
     * 常用语类型(0:系统,1:个人)
     */
    @TableField("f_common_words_type")
    private Integer commonWordsType;
    
    /**
     * 使用次数
     */
    @TableField("f_uses_num")
    private Long usesNum;
    
}
