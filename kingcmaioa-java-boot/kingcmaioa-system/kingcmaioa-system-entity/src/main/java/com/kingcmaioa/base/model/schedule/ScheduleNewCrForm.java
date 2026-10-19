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
package com.kingcmaioa.base.model.schedule;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.constant.MsgCode;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Data
public class ScheduleNewCrForm {
    
    private String category;
    
    private String urgent = "1";
    
    private String title;
    
    private String content;
    
    private Integer allDay = 1;
    
    private Long startDay = System.currentTimeMillis();
    
    private String startTime = "00:00";
    
    private Long endDay = System.currentTimeMillis();
    
    private String endTime = "23:59";
    
    private Integer duration = -1;
    
    private List<String> toUserIds = new ArrayList<>();
    
    private String color;
    
    private Integer reminderTime = -2;
    
    private Integer reminderType = 1;
    
    private String send;
    
    private String sendName;
    
    private Integer repetition = 1;
    
    private Long repeatTime;
    
    @Schema(description = "附件")
    private String files;
    
    private String creatorUserId;
    
    /**
     * 错误信息
     */
    private String errMsg = "";
    
    /**
     * 参数验证
     *
     */
    public boolean paramCheck() {
        if (ObjectUtil.isEmpty(category)) {
            errMsg = MsgCode.PS012.get();
            return true;
        }
        if (ObjectUtil.isEmpty(title)) {
            errMsg = MsgCode.SYS130.get();
            return true;
        }
        if (Objects.equals(this.allDay, 1) && (startDay > endDay)) {
            
            errMsg = MsgCode.SYS131.get();
            return true;
            
        }
        return false;
    }
}
