package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseCartForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchasePagination;
import com.kingcmaioa.service.KcgPurchaseService;
import com.kingcmaioa.service.KcgOverseasStockService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 采购订单（自定义前后端）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "采购订单", description = "KcgPurchase")
@RequestMapping("/api/example/KcgPurchase")
public class KcgPurchaseController {

    private final KcgPurchaseService kcgPurchaseService;
    private final KcgOverseasStockService kcgOverseasStockService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgPurchasePagination pagination) {
        List<KcgPurchaseEntity> list = kcgPurchaseService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "状态KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Object>> kpi() {
        return ActionResult.success(kcgPurchaseService.kpi());
    }

    @Operation(summary = "预览：已通过线索单按供应商归类拆单")
    @PostMapping("/previewFromClueOrders")
    public ActionResult<Map<String, Object>> previewFromClueOrders(@RequestBody Map<String, Object> body) {
        try {
            List<String> ids = new java.util.ArrayList<>();
            Object raw = body == null ? null : body.get("clueOrderIds");
            if (raw == null && body != null) {
                raw = body.get("ids");
            }
            if (raw instanceof List) {
                for (Object o : (List<?>) raw) {
                    if (o != null) {
                        ids.add(String.valueOf(o));
                    }
                }
            }
            return ActionResult.success(kcgPurchaseService.previewFromClueOrders(ids));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "从已审核线索订单按供应商拆单（一供应商一张采购单）")
    @PostMapping("/createFromClueOrders")
    public ActionResult<Map<String, Object>> createFromClueOrders(@RequestBody Object body) {
        try {
            if (body instanceof List) {
                List<String> ids = new java.util.ArrayList<>();
                for (Object o : (List<?>) body) {
                    if (o != null) {
                        ids.add(String.valueOf(o));
                    }
                }
                return ActionResult.success(kcgPurchaseService.createFromClueOrders(ids));
            }
            @SuppressWarnings("unchecked")
            Map<String, Object> map = body instanceof Map ? (Map<String, Object>) body : new java.util.LinkedHashMap<>();
            return ActionResult.success(kcgPurchaseService.createFromClueOrders(map));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "选品购物车创建采购草稿")
    @PostMapping("/createFromCart")
    public ActionResult<Map<String, Object>> createFromCart(@RequestBody KcgPurchaseCartForm form) {
        try {
            return ActionResult.success(kcgPurchaseService.createFromCart(form));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgPurchaseEntity entity = kcgPurchaseService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("采购单不存在");
        }
        return ActionResult.success(JsonUtil.entityToMap(entity));
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody KcgPurchaseForm form) {
        kcgPurchaseService.create(form);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody KcgPurchaseForm form) {
        try {
            kcgPurchaseService.update(id, form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "订单补货")
    @PostMapping("/{id}/replenish")
    public ActionResult<Map<String, Object>> replenish(@PathVariable("id") String id,
                                                       @RequestBody(required = false) KcgPurchaseForm form) {
        try {
            return ActionResult.success(kcgPurchaseService.replenish(id, form));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "提交审批")
    @PostMapping("/{id}/submitApprove")
    public ActionResult<Object> submitApprove(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.submitApprove(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "审批通过")
    @PostMapping("/{id}/approvePass")
    public ActionResult<Object> approvePass(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.approvePass(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "作废")
    @PostMapping("/{id}/invalidate")
    public ActionResult<Object> invalidate(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.invalidate(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认发货（填写发货单号）")
    @PostMapping("/{id}/markShip")
    public ActionResult<Object> markShip(@PathVariable("id") String id,
                                         @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgPurchaseService.markShip(id, body);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认到达国内仓库")
    @PostMapping("/{id}/markArriveDomestic")
    public ActionResult<Object> markArriveDomestic(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.markArriveDomestic(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "填写头程并发运国外仓")
    @PostMapping("/{id}/markFirstLeg")
    public ActionResult<Object> markFirstLeg(@PathVariable("id") String id,
                                             @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgPurchaseService.markFirstLeg(id, body);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认到达国外仓库")
    @PostMapping("/{id}/markArrive")
    public ActionResult<Object> markArrive(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.markArrive(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认收货")
    @PostMapping("/{id}/markReceive")
    public ActionResult<Object> markReceive(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.markReceive(id);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        try {
            kcgPurchaseService.delete(id);
            return ActionResult.success(MsgCode.SU003.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgPurchaseService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }
    @Operation(summary = "clueList")
    @PostMapping("/clueList")
    public ActionResult<java.util.Map<String, Object>> clueList(@RequestBody(required = false) java.util.Map<String, Object> body) {
        try {
            java.util.Map<String, Object> page = kcgPurchaseService.listClueOrders(body);
            java.util.Map<String, Object> data = new java.util.LinkedHashMap<>();
            data.put("list", page.getOrDefault("list", java.util.Collections.emptyList()));
            data.put("total", page.getOrDefault("total", 0));
            data.put("counts", kcgPurchaseService.clueCounts());
            return ActionResult.success(data);
        } catch (Throwable ex) {
            String m = ex.getMessage() == null ? "系统异常" : ex.getMessage();
            if (m.contains("数据库连接失败") || m.contains("Connection") || m.contains("timed out") || m.contains("wait millis")) {
                return ActionResult.fail("数据库连接超时，请检查线上 PG 数据源连通性（安全组/白名单/地址端口）后重试");
            }
            return ActionResult.fail("查询线索订单失败：" + m);
        }
    }
    @Operation(summary = "clueCreate")
    @PostMapping("/clueCreate")
    public ActionResult<Map<String, Object>> clueCreate(@RequestBody java.util.Map<String, Object> b) {
        try { return ActionResult.success(kcgPurchaseService.createClueOrder(b)); }
        catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary = "clueInfo")
    @GetMapping("/clueInfo/{id}")
    public ActionResult<Map<String, Object>> clueInfo(@PathVariable("id") String id) {
        try { return ActionResult.success(kcgPurchaseService.getClueOrder(id)); }
        catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary = "clueAudit")
    @PostMapping("/clueAudit")
    public ActionResult<Object> clueAudit(@RequestBody java.util.Map<String, Object> b) {
        try {
            Object lv = b.get("level"); int level = lv == null ? 1 : Integer.parseInt(String.valueOf(lv));
            boolean pass = !"false".equals(String.valueOf(b.getOrDefault("pass", "true")));
            kcgPurchaseService.auditClueOrder((String) b.get("id"), pass, level, (String) b.get("opinion"));
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary = "shipCreate")
    @PostMapping("/shipCreate")
    public ActionResult<Map<String, Object>> shipCreate(@RequestBody java.util.Map<String, Object> b) {
        try { return ActionResult.success(kcgPurchaseService.createShip(b)); }
        catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary = "calcAllocation")
    @PostMapping("/calcAllocation")
    public ActionResult<Map<String, Object>> calcAllocation(@RequestBody java.util.Map<String, Object> b) {
        try {
            java.util.Map<String, Object> r = kcgPurchaseService.calcAllocation((String) b.get("shipId"));
            kcgOverseasStockService.confirmCostAllocation((String) b.get("shipId"));
            return ActionResult.success(r);
        } catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary = "financeCreate")
    @PostMapping("/financeCreate")
    public ActionResult<Map<String, Object>> financeCreate(@RequestBody java.util.Map<String, Object> b) {
        try {
            return ActionResult.success(kcgPurchaseService.createFinanceDoc((String) b.get("type"), (String) b.get("salesOrderId"),
                b.get("amount") == null ? java.math.BigDecimal.ZERO : new java.math.BigDecimal(String.valueOf(b.get("amount")))));
        } catch (IllegalArgumentException ex) { return ActionResult.fail(ex.getMessage()); }
    }
    @Operation(summary="dashboard")
    @GetMapping("/dashboardData")
    public ActionResult<java.util.List<java.util.Map<String,Object>>> dashboardData(){return ActionResult.success(kcgPurchaseService.dashboard());}
    @Operation(summary="newProducts")
    @GetMapping("/newProducts")
    public ActionResult<java.util.List<java.util.Map<String,Object>>> newProducts(){return ActionResult.success(kcgPurchaseService.listNewProducts());}
    @Operation(summary="salesCreate")
    @PostMapping("/salesCreate")
    public ActionResult<java.util.Map<String,Object>> salesCreate(@RequestBody java.util.Map<String,Object> b){try{return ActionResult.success(kcgPurchaseService.createSalesOrder(b));}catch(IllegalArgumentException e){return ActionResult.fail(e.getMessage());}}
    @GetMapping("/salesList")
    public ActionResult<java.util.List<java.util.Map<String,Object>>> salesList(){return ActionResult.success(kcgPurchaseService.listSalesOrders());}
    @PostMapping("/salesShip/{id}")
    public ActionResult<Object> salesShip(@PathVariable String id){kcgPurchaseService.shipSalesOrder(id);return ActionResult.success("ok");}
    @PostMapping("/storeApprove")
    public ActionResult<Object> storeApprove(@RequestBody java.util.Map<String,Object> b){kcgPurchaseService.approveStore((String)b.get("id"),!"false".equals(String.valueOf(b.getOrDefault("pass","true"))));return ActionResult.success("ok");}
    @PostMapping("/visitCreate")
    public ActionResult<java.util.Map<String,Object>> visitCreate(@RequestBody java.util.Map<String,Object> b){return ActionResult.success(kcgPurchaseService.createVisit(b));}
    @GetMapping("/visitList")
    public ActionResult<java.util.List<java.util.Map<String,Object>>> visitList(){return ActionResult.success(kcgPurchaseService.listVisits());}

}
