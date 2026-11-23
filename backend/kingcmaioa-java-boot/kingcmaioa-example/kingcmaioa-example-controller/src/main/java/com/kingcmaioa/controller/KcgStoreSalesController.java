package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.model.kcgstoresales.KcgStoreSalesPagination;
import com.kingcmaioa.service.KcgStoreSalesService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.kingcmaioa.constant.MsgCode;

/**
 * 门店销售履约
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "门店销售", description = "KcgStoreSales")
@RequestMapping("/api/example/KcgStoreSales")
public class KcgStoreSalesController {

    private final KcgStoreSalesService storeSalesService;

    @Operation(summary = "我的门店列表")
    @GetMapping("/myStores")
    public ActionResult<List<Map<String, Object>>> myStores(
            @RequestParam(value = "onlyMine", required = false, defaultValue = "false") boolean onlyMine,
            @RequestParam(value = "ownerId", required = false) String ownerId) {
        return ActionResult.success(storeSalesService.myStores(onlyMine, ownerId));
    }

    @Operation(summary = "可切换的销售人员（主管可见下属）")
    @GetMapping("/salesStaff")
    public ActionResult<List<Map<String, Object>>> salesStaff() {
        return ActionResult.success(storeSalesService.salesStaff());
    }

    @Operation(summary = "美国仓可售商品池")
    @PostMapping("/productPool")
    public ActionResult<List<Map<String, Object>>> productPool(@RequestBody Map<String, Object> query) {
        return ActionResult.success(storeSalesService.productPool(query));
    }

    @Operation(summary = "创建门店订单（进货单提交）")
    @PostMapping("/so/create")
    public ActionResult<Map<String, Object>> createSo(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(storeSalesService.createSo(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改门店订单下单日期")
    @PostMapping("/so/{id}/orderDate")
    public ActionResult<Object> updateSoOrderDate(@PathVariable("id") String id,
                                                  @RequestBody Map<String, Object> body) {
        try {
            storeSalesService.updateSoOrderDate(id, body);
            return ActionResult.success("已更新");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "门店订单列表")
    @PostMapping("/so/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listSo(@RequestBody KcgStoreSalesPagination pagination) {
        List<KcgStoreSoEntity> list = storeSalesService.listSo(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "门店订单KPI")
    @GetMapping("/so/kpi")
    public ActionResult<Map<String, Object>> soKpi(
            @RequestParam(value = "storeId", required = false) String storeId,
            @RequestParam(value = "onlyMine", required = false) Boolean onlyMine,
            @RequestParam(value = "ownerId", required = false) String ownerId) {
        return ActionResult.success(storeSalesService.soKpi(storeId, onlyMine, ownerId));
    }

    @Operation(summary = "门店订单详情")
    @GetMapping("/so/{id}")
    public ActionResult<Map<String, Object>> soDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(storeSalesService.soDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "审核门店订单")
    @PostMapping("/so/{id}/audit")
    public ActionResult<Object> auditSo(@PathVariable("id") String id, @RequestBody Map<String, Object> body) {
        try {
            storeSalesService.auditSo(id, body);
            return ActionResult.success("已处理");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "取消门店订单")
    @PostMapping("/so/{id}/cancel")
    public ActionResult<Object> cancelSo(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            String reason = body != null && body.get("reason") != null ? String.valueOf(body.get("reason")) : null;
            storeSalesService.cancelSo(id, reason);
            return ActionResult.success("已取消");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "创建销售出库")
    @PostMapping("/out/create")
    public ActionResult<Map<String, Object>> createOut(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(storeSalesService.createOut(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "销售出库列表")
    @PostMapping("/out/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listOut(@RequestBody KcgStoreSalesPagination pagination) {
        List<KcgStoreOutEntity> list = storeSalesService.listOut(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "销售出库详情")
    @GetMapping("/out/{id}")
    public ActionResult<Map<String, Object>> outDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(storeSalesService.outDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认出库并生成送货单/发票")
    @PostMapping("/out/{id}/confirm")
    public ActionResult<Map<String, Object>> confirmOut(@PathVariable("id") String id,
                                                        @RequestBody(required = false) Map<String, Object> body) {
        try {
            return ActionResult.success(storeSalesService.confirmOut(id, body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "送货单列表")
    @PostMapping("/delivery/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listDelivery(@RequestBody KcgStoreSalesPagination pagination) {
        List<KcgStoreDeliveryEntity> list = storeSalesService.listDelivery(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "送货单详情")
    @GetMapping("/delivery/{id}")
    public ActionResult<Map<String, Object>> deliveryDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(storeSalesService.deliveryDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "送货签收")
    @PostMapping("/delivery/{id}/sign")
    public ActionResult<Object> signDelivery(@PathVariable("id") String id,
                                             @RequestBody(required = false) Map<String, Object> body) {
        try {
            storeSalesService.signDelivery(id, body);
            return ActionResult.success("已签收");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "创建退货单")
    @PostMapping("/return/create")
    public ActionResult<Map<String, Object>> createReturn(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(storeSalesService.createReturn(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "退货单列表")
    @PostMapping("/return/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listReturn(@RequestBody KcgStoreSalesPagination pagination) {
        List<KcgStoreReturnEntity> list = storeSalesService.listReturn(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "退货单详情")
    @GetMapping("/return/{id}")
    public ActionResult<Map<String, Object>> returnDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(storeSalesService.returnDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "退货仓库验收")
    @PostMapping("/return/{id}/inspect")
    public ActionResult<Map<String, Object>> inspectReturn(@PathVariable("id") String id,
                                                           @RequestBody(required = false) Map<String, Object> body) {
        try {
            return ActionResult.success(storeSalesService.inspectReturn(id, body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    private <T> ActionResult<PageListVO<Map<String, Object>>> page(List<T> list, KcgStoreSalesPagination pagination) {
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "删除门店订单")
    @DeleteMapping("/so/{id}")
    public ActionResult<Object> deleteSo(@PathVariable("id") String id) {
        storeSalesService.deleteSo(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除门店订单")
    @DeleteMapping("/so/batchRemove")
    public ActionResult<Object> batchDeleteSo(@RequestBody List<String> ids) {
        storeSalesService.batchDeleteSo(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除拣货出库单")
    @DeleteMapping("/out/{id}")
    public ActionResult<Object> deleteOut(@PathVariable("id") String id) {
        storeSalesService.deleteOut(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除拣货出库单")
    @DeleteMapping("/out/batchRemove")
    public ActionResult<Object> batchDeleteOut(@RequestBody List<String> ids) {
        storeSalesService.batchDeleteOut(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除送货单")
    @DeleteMapping("/delivery/{id}")
    public ActionResult<Object> deleteDelivery(@PathVariable("id") String id) {
        storeSalesService.deleteDelivery(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除送货单")
    @DeleteMapping("/delivery/batchRemove")
    public ActionResult<Object> batchDeleteDelivery(@RequestBody List<String> ids) {
        storeSalesService.batchDeleteDelivery(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除售后单")
    @DeleteMapping("/return/{id}")
    public ActionResult<Object> deleteReturn(@PathVariable("id") String id) {
        storeSalesService.deleteReturn(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除售后单")
    @DeleteMapping("/return/batchRemove")
    public ActionResult<Object> batchDeleteReturn(@RequestBody List<String> ids) {
        storeSalesService.batchDeleteReturn(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
