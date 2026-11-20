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
package com.kingcmaioa.model.email;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 发邮件
 */
@Data
public class EmailCrForm {
    
    @JsonIgnore
    @Schema(description = "id", hidden = true)
    private String id;
    
    @Schema(description = "抄送人")
    private String cc;
    
    @Schema(description = "密送人")
    private String bcc;
    
    @Schema(description = "正文")
    private String bodyText;
    
    @Schema(description = "附件")
    private String attachment;
    
    @NotBlank(message = "必填")
    @Schema(description = "主题")
    private String subject;
    
    @NotBlank(message = "必填")
    @Schema(description = "收件人")
    private String recipient;
    
}
