package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgOverseasStockEntity;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockCartForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockManualForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockPagination;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockSalePriceForm;
import com.kingcmaioa.service.KcgOverseasStockService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import com.kingcmaioa.constant.MsgCode;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 国外仓库存
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "国外仓库", description = "KcgOverseasStock")
@RequestMapping("/api/example/KcgOverseasStock")
public class KcgOverseasStockController {

    private final KcgOverseasStockService kcgOverseasStockService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgOverseasStockPagination pagination) {
        List<KcgOverseasStockEntity> list = kcgOverseasStockService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "仓库选项")
    @GetMapping("/warehouseOptions")
    public ActionResult<List<Map<String, String>>> warehouseOptions() {
        return ActionResult.success(kcgOverseasStockService.warehouseOptions());
    }

    @Operation(summary = "商品库存详情（含头程入库流水）")
    @GetMapping("/detail")
    public ActionResult<Map<String, Object>> detail(@RequestParam("warehouseCode") String warehouseCode,
                                                    @RequestParam("productId") String productId) {
        try {
            return ActionResult.success(kcgOverseasStockService.getProductDetail(warehouseCode, productId));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "手工调整库存")
    @PostMapping("/manualAdjust")
    public ActionResult<Object> manualAdjust(@RequestBody KcgOverseasStockManualForm form) {
        try {
            kcgOverseasStockService.manualAdjust(form);
            return ActionResult.success("调整成功");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "购物车建单（占位）")
    @PostMapping("/createOrderFromCart")
    public ActionResult<Map<String, Object>> createOrderFromCart(@RequestBody KcgOverseasStockCartForm form) {
        try {
            return ActionResult.success(kcgOverseasStockService.createOrderFromCart(form));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "批量改售卖价（门店进货价）")
    @PostMapping("/batchUpdateSalePrice")
    public ActionResult<Map<String, Object>> batchUpdateSalePrice(@RequestBody KcgOverseasStockSalePriceForm form) {
        Map<String, Object> result = kcgOverseasStockService.batchUpdateSalePrice(form);
        String message = String.valueOf(result.getOrDefault("message", "改价完成"));
        return ActionResult.success(message, result);
    }

    @Operation(summary = "同步门店进货（写入 storeSyncStatus，门店进货单仅展示已同步商品）")
    @PostMapping("/syncStorePool")
    @SuppressWarnings("unchecked")
    public ActionResult<Map<String, Object>> syncStorePool(@RequestBody Map<String, Object> body) {
        List<String> ids = new ArrayList<>();
        if (body != null && body.get("ids") instanceof List) {
            for (Object o : (List<?>) body.get("ids")) {
                if (o != null) {
                    ids.add(String.valueOf(o));
                }
            }
        }
        Map<String, Object> result = kcgOverseasStockService.syncStorePool(ids);
        String message = String.valueOf(result.getOrDefault("message", "同步完成"));
        return ActionResult.success(message, result);
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgOverseasStockService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgOverseasStockService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
