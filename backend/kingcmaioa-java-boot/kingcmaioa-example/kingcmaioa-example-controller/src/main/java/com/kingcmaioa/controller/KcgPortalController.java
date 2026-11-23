package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.model.kcgportal.KcgSalesFlowQuery;
import com.kingcmaioa.service.KcgPortalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * KCG 供应链数据门户
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "KCG供应链门户", description = "KcgPortal")
@RequestMapping("/api/example/KcgPortal")
public class KcgPortalController {

    private final KcgPortalService kcgPortalService;

    @Operation(summary = "门户总览（支持时间窗）")
    @GetMapping("/overview")
    public ActionResult<Map<String, Object>> overview(
            @RequestParam(value = "start", required = false) Long start,
            @RequestParam(value = "end", required = false) Long end,
            @RequestParam(value = "view", required = false, defaultValue = "all") String view) {
        return ActionResult.success(kcgPortalService.overview(start, end, view));
    }

    @Operation(summary = "商品销售流向看板（实际出库、门店、发票及收款状态）")
    @GetMapping("/sales-flow")
    public ActionResult<Map<String, Object>> salesFlow(@ModelAttribute KcgSalesFlowQuery query) {
        return ActionResult.success(kcgPortalService.salesFlow(query));
    }
}
