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
import com.kingcmaioa.base.model.monitor.MonitorListVO;
import com.kingcmaioa.base.util.MonitorUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 系统监控
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Tag(name = "系统监控", description = "SystemMonitor")
@RestController
@RequestMapping("/api/system/Monitor")
@Slf4j
public class SystemMonitorController {
    
    /**
     * 系统监控
     *
     * @return ignore
     */
    @Operation(summary = "系统监控")
    @GetMapping
    public ActionResult<MonitorListVO> list() {
        try {
            MonitorUtil monitorUtil = new MonitorUtil();
            MonitorListVO vo = JsonUtil.getJsonToBean(monitorUtil, MonitorListVO.class);
            vo.setTime(System.currentTimeMillis());
            return ActionResult.success(vo);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return ActionResult.success();
    }
}
