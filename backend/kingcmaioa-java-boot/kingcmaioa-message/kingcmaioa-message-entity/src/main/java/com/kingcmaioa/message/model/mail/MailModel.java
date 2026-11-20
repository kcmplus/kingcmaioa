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
package com.kingcmaioa.message.model.mail;

import lombok.Data;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MailModel {
    
    private String uid;
    
    private String from;
    
    private String fromName;
    
    private String recipient;
    
    private String toName;
    
    private String cc;
    
    private String ccName;
    
    private String bcc;
    
    private String bccName;
    
    private String subject;
    
    private String bodyText;
    
    private List<MailFile> attachment;
    
    private LocalDateTime date;
    
    private List<File> attachmentFile;
}
