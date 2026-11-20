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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.model.login.LoginSaasVo;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.TenantHolder;
import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class LoginVO {
    
    @Schema(description = "token")
    private String token;
    
    @Schema(description = "主题")
    private String theme;
    
    /**
     * 卫翎信息 官网专用
     */
    private Map<String, String> wlQrcode;
    
    @Schema(description = "是否多租户")
    private Boolean isSaas = false;
    
    @Schema(description = "租户列表")
    private List<LoginSaasVo> saasList;
    
    public String getMessage() {
        String message = "";
        if (TenantHolder.getLocalTenantCache() != null && TenantHolder.getLocalTenantCache().getExpiresTime() != null) {
            String afterStr = TenantHolder.getLocalTenantCache().getExpiresTime().toString();
            Date after = DateUtil.checkDate(afterStr, "yyyyMMdd");
            Date now = new Date();
            if (DateUtil.getDiffDays(now, after) < 10) {
                message = String.format("账号将于【%s】到期, 到期后将清空账号数据, 请提前联系销售人员续期账号。",
                        DateUtil.dateToString(after, "yyyy-MM-dd"));
            }
        }
        return message;
    }
}
