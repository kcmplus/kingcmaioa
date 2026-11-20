package com.kingcmaioa.base.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.bizTodo.BizTodoConsoleVO;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalQuery;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalVO;
import com.kingcmaioa.base.service.BizTodoRuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "业务待办控制台", description = "BizTodo")
@RestController
@RequestMapping("/api/system/BizTodo")
@RequiredArgsConstructor
public class BizTodoController {

    private final BizTodoRuleService bizTodoRuleService;

    @Operation(summary = "控制台聚合")
    @GetMapping("/console")
    public ActionResult<BizTodoConsoleVO> console() {
        return ActionResult.success(bizTodoRuleService.console());
    }

    @Operation(summary = "待办门户（统计+图表+按应用分组）")
    @GetMapping("/portal")
    public ActionResult<BizTodoPortalVO> portal(BizTodoPortalQuery query) {
        return ActionResult.success(bizTodoRuleService.portal(query));
    }

    @Operation(summary = "高危弹窗确认")
    @PostMapping("/popup/ack")
    public ActionResult<Object> popupAck() {
        bizTodoRuleService.popupAck();
        return ActionResult.success("ok");
    }

    @Operation(summary = "再次弹出高危提醒")
    @PostMapping("/popup/reset")
    public ActionResult<Object> popupReset() {
        bizTodoRuleService.popupReset();
        return ActionResult.success("ok");
    }

    @Operation(summary = "手动触发扫描推送")
    @PostMapping("/scan")
    public ActionResult<Map<String, Object>> scan() {
        int sent = bizTodoRuleService.scanNotify();
        Map<String, Object> map = new HashMap<>();
        map.put("sent", sent);
        return ActionResult.success(map);
    }
}
