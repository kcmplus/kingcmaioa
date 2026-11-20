package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** 流程结束回调: TABLE 5 状态回写. */
@RestController
@RequiredArgsConstructor
@Tag(name = "KCG流程回调", description = "KcgFlowCallback")
@RequestMapping("/api/example/KcgFlowCallback")
public class KcgFlowCallbackController {
    private final JdbcTemplate jdbc;
    @Operation(summary = "流程回调")
    @PostMapping("/{bizType}/{id}")
    public ActionResult<Object> callback(@PathVariable("bizType") String bizType, @PathVariable("id") String id,
                                         @RequestBody(required = false) Map<String, Object> body) {
        String result = body == null ? "pass" : String.valueOf(body.getOrDefault("result", "pass"));
        boolean pass = !"reject".equalsIgnoreCase(result) && !"refuse".equalsIgnoreCase(result);
        try {
            switch (bizType) {
                case "clue_order": jdbc.update("UPDATE mt_kcg_clue_order SET auditStatus=? WHERE f_id=?", pass ? "approved" : "rejected", id); break;
                case "purchase_order": jdbc.update("UPDATE mt_kcg_purchase SET poStatus=? WHERE f_id=?", pass ? "toShip" : "rejected", id); break;
                case "product_compliance": jdbc.update("UPDATE mt_kcg_product SET complianceStatus=?, enableStatus=? WHERE f_id=?", pass ? "approved" : "rejected", pass ? "enabled" : "disabled", id); break;
                case "store_account": jdbc.update("UPDATE mt_kcg_customer SET approvalStatus=? WHERE f_id=?", pass ? "approved" : "rejected", id); break;
                case "cost_adjust":
                    jdbc.update("UPDATE mt_kcg_cost_adjustment SET status=? WHERE f_id=?", pass ? "approved" : "rejected", id);
                    if (pass) {
                        Map<String, Object> adj = jdbc.queryForMap("SELECT batchId, deltaAmount FROM mt_kcg_cost_adjustment WHERE f_id=?", id);
                        jdbc.update("UPDATE mt_kcg_overseas_stock SET landedUnitCost=COALESCE(landedUnitCost,0)+? WHERE f_id=?",
                                adj.get("deltaAmount"), String.valueOf(adj.get("batchId")));
                    }
                    break;
                default: return ActionResult.fail("未知bizType");
            }
        } catch (Exception e) { return ActionResult.fail(e.getMessage()); }
        return ActionResult.success("ok");
    }
}
