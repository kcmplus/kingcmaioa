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
package com.kingcmaioa.base.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.database.util.LoginSaasUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.login.JoinCompanyVo;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
@Tag(name = "租户", description = "tenant")
@RestController
@RequestMapping("/api/system/tenant/saas")
public class TenantController {
    
    @Operation(summary = "企业信息数据")
    @GetMapping("/inviteurl")
    public ActionResult<Object> analysisUrl(@RequestParam("encryption") String encryption) {
        
        String decrypt = DesUtil.aesOrDecode(encryption, false, true);
        String[] split = decrypt.split("\\|");
        if (split.length != 2) {
            throw new DataException("链接失效");
        }
        String time = split[1];
        String now = new SimpleDateFormat("yyyyMMdd").format(new Date());
        if (time.compareTo(now) < 0) {
            throw new DataException("邀请链接过期");
        }
        JoinCompanyVo joinCompanyVo = LoginSaasUtil.getJoinCompanyVo(split[0]);
        String encrypt = DesUtil.aesOrDecode(JsonUtil.getObjectToString(joinCompanyVo), true, true);
        return ActionResult.success("", encrypt);
    }
    
}
