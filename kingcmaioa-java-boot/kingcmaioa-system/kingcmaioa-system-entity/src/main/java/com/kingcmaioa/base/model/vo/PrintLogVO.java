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
package com.kingcmaioa.base.model.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;

@Data
public class PrintLogVO {
    
    /**
     * 打印人
     */
    private String printMan;
    
    /**
     * 打印时间
     */
    private Long printTime;
    
    /**
     * 打印条数
     */
    private Integer printNum;
    
    /**
     * 打印功能名称
     */
    private String printTitle;
    
    /**
     * 基于哪一个模板
     */
    private String printId;
    
    /**
     * 日志id
     */
    @JsonIgnore
    private String id;
    
    /**
     * 账号
     */
    @JsonIgnore
    private String account;
    
    /**
     * 名称
     */
    @JsonIgnore
    private String realName;
    
    /**
     * 打印时间
     */
    @JsonIgnore
    private Date creatorTime;
    
    public Long getPrintTime() {
        if (this.creatorTime == null) {
            return null;
        }
        return this.creatorTime.getTime();
    }
    
    public String getPrintMan() {
        return this.realName + "/" + this.account;
    }
}
