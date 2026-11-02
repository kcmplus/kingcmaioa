package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgDomesticInboundEntity;
import com.kingcmaioa.model.kcgdomesticinbound.KcgDomesticInboundPagination;
import com.kingcmaioa.service.KcgDomesticInboundService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.kingcmaioa.constant.MsgCode;

/**
 * 国内仓入库 + 运费分摊
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "国内仓入库", description = "KcgDomesticInbound")
@RequestMapping("/api/example/KcgDomesticInbound")
public class KcgDomesticInboundController {

    private final KcgDomesticInboundService kcgDomesticInboundService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgDomesticInboundPagination pagination) {
        List<KcgDomesticInboundEntity> list = kcgDomesticInboundService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "状态KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Object>> kpi() {
        return ActionResult.success(kcgDomesticInboundService.kpi());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> detail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgDomesticInboundService.getDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "从采购单生成入库验收单")
    @PostMapping("/createFromPurchase")
    public ActionResult<Map<String, Object>> createFromPurchase(@RequestBody Map<String, Object> body) {
        try {
            Object purchaseId = body == null ? null : body.get("purchaseId");
            Object warehouseCode = body == null ? null : body.get("warehouseCode");
            return ActionResult.success(kcgDomesticInboundService.createFromPurchase(
                    purchaseId == null ? null : String.valueOf(purchaseId),
                    warehouseCode == null ? null : String.valueOf(warehouseCode)));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "保存验收草稿")
    @PutMapping("/{id}/saveAccept")
    public ActionResult<Object> saveAccept(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgDomesticInboundService.saveAccept(id, body);
            return ActionResult.success("已保存");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "提交验收 → 待分摊")
    @PostMapping("/{id}/submitAccept")
    public ActionResult<Object> submitAccept(@PathVariable("id") String id) {
        try {
            kcgDomesticInboundService.submitAccept(id);
            return ActionResult.success("已提交验收");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "预览运费分摊")
    @PostMapping("/{id}/previewAlloc")
    public ActionResult<Map<String, Object>> previewAlloc(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgDomesticInboundService.previewAlloc(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认分摊并入库")
    @PostMapping("/{id}/confirmAlloc")
    public ActionResult<Object> confirmAlloc(@PathVariable("id") String id) {
        try {
            kcgDomesticInboundService.confirmAlloc(id);
            return ActionResult.success("已确认分摊并入库");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "可选待收货采购单（尚无入库单）")
    @GetMapping("/pendingPurchaseOptions")
    public ActionResult<List<Map<String, Object>>> pendingPurchaseOptions() {
        return ActionResult.success(kcgDomesticInboundService.pendingPurchaseOptions());
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgDomesticInboundService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgDomesticInboundService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
