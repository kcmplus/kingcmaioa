package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgDomesticStockEntity;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockManualForm;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockPagination;
import com.kingcmaioa.service.KcgDomesticStockService;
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

import java.util.List;
import java.util.Map;

/**
 * 国内仓库存
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "国内仓库商品", description = "KcgDomesticStock")
@RequestMapping("/api/example/KcgDomesticStock")
public class KcgDomesticStockController {

    private final KcgDomesticStockService kcgDomesticStockService;

    @Operation(summary = "商品视图分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgDomesticStockPagination pagination) {
        List<KcgDomesticStockEntity> list = kcgDomesticStockService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "采购单视图列表")
    @PostMapping("/getListByPo")
    public ActionResult<PageListVO<Map<String, Object>>> listByPo(@RequestBody KcgDomesticStockPagination pagination) {
        List<Map<String, Object>> list = kcgDomesticStockService.getListByPo(pagination);
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(list);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "商品库存详情（含采购单追溯）")
    @GetMapping("/detail")
    public ActionResult<Map<String, Object>> detail(@RequestParam("warehouseCode") String warehouseCode,
                                                    @RequestParam("productId") String productId) {
        try {
            return ActionResult.success(kcgDomesticStockService.getProductDetail(warehouseCode, productId));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "手工调整库存")
    @PostMapping("/manualAdjust")
    public ActionResult<Object> manualAdjust(@RequestBody KcgDomesticStockManualForm form) {
        try {
            kcgDomesticStockService.manualAdjust(form);
            return ActionResult.success("调整成功");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "出库（占位）")
    @PostMapping("/outbound")
    public ActionResult<Map<String, Object>> outbound(@RequestBody Map<String, Object> body) {
        return ActionResult.success(kcgDomesticStockService.outboundStub(body));
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgDomesticStockService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgDomesticStockService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
