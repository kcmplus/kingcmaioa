package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.model.kcgproduct.KcgProductBatchLinkSupplierForm;
import com.kingcmaioa.model.kcgproduct.KcgProductForm;
import com.kingcmaioa.model.kcgproduct.KcgProductPagination;
import com.kingcmaioa.service.KcgProductService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import cn.dev33.satoken.stp.StpUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 商品中心（Vuexy 风格自定义前后端）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "商品中心", description = "KcgProduct")
@RequestMapping("/api/example/KcgProduct")
public class KcgProductController {

    private final KcgProductService kcgProductService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgProductPagination pagination) {
        List<KcgProductEntity> list = kcgProductService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "供应商选项")
    @GetMapping("/supplierOptions")
    public ActionResult<List<Map<String, Object>>> supplierOptions() {
        return ActionResult.success(kcgProductService.listSupplierOptions());
    }

    @Operation(summary = "下载导入模板")
    @GetMapping("/exportTemplate")
    public ActionResult<Map<String, Object>> exportTemplate() {
        return ActionResult.success(kcgProductService.exportTemplate());
    }

    @Operation(summary = "导出商品")
    @PostMapping("/exportData")
    public ActionResult<Map<String, Object>> exportData(@RequestBody Map<String, Object> body) {
        KcgProductPagination pagination = body != null
                ? JsonUtil.getJsonToBean(body.get("query"), KcgProductPagination.class)
                : null;
        @SuppressWarnings("unchecked")
        List<String> ids = body != null ? (List<String>) body.get("ids") : null;
        return ActionResult.success(kcgProductService.exportData(pagination, ids));
    }

    @Operation(summary = "导入商品")
    @PostMapping("/importData")
    public ActionResult<Map<String, Object>> importData(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = kcgProductService.importData(file);
        return ActionResult.success(String.valueOf(result.getOrDefault("message", "导入完成")), result);
    }

    @Operation(summary = "商品各家供应商报价")
    @GetMapping("/{id}/supplierQuotes")
    public ActionResult<List<Map<String, Object>>> supplierQuotes(@PathVariable("id") String id) {
        return ActionResult.success(kcgProductService.listSupplierQuotes(id));
    }

    @Operation(summary = "商品相关线索订单")
    @GetMapping("/{id}/clueOrders")
    public ActionResult<List<Map<String, Object>>> clueOrders(@PathVariable("id") String id) {
        return ActionResult.success(kcgProductService.listClueOrders(id));
    }

    @Operation(summary = "按条码查重：返回已存在的商品，用于引导关联供应商而不是重复建品")
    @GetMapping("/checkBarcode")
    public ActionResult<Map<String, Object>> checkBarcode(
            @RequestParam("barcode") String barcode,
            @RequestParam(value = "excludeId", required = false) String excludeId) {
        return ActionResult.success(kcgProductService.findByBarcode(barcode, excludeId));
    }

    @Operation(summary = "商品相关门店订单")
    @GetMapping("/{id}/storeOrders")
    public ActionResult<List<Map<String, Object>>> storeOrders(@PathVariable("id") String id) {
        return ActionResult.success(kcgProductService.listStoreOrders(id));
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgProductEntity entity = kcgProductService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("商品不存在");
        }
        Map<String, Object> data = JsonUtil.entityToMap(entity);
        data.put("clueOrders", kcgProductService.listClueOrders(id));
        data.put("storeOrders", kcgProductService.listStoreOrders(id));
        data.put("supplierQuotes", kcgProductService.listSupplierQuotes(id));
        return ActionResult.success(data);
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid KcgProductForm form) {
        String err = validate(form, true);
        if (StringUtil.isNotEmpty(err)) {
            return ActionResult.fail(err);
        }
        kcgProductService.create(form);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid KcgProductForm form) {
        String err = validate(form, false);
        if (StringUtil.isNotEmpty(err)) {
            return ActionResult.fail(err);
        }
        kcgProductService.update(id, form);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgProductService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgProductService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "移入回收站")
    @PostMapping("/recycle")
    public ActionResult<Object> moveToRecycleBin(@RequestBody List<String> ids) {
        kcgProductService.moveToRecycleBin(ids);
        return ActionResult.success("已移入回收站");
    }

    @Operation(summary = "从回收站恢复")
    @PostMapping("/restore")
    public ActionResult<Object> restoreFromRecycleBin(@RequestBody List<String> ids) {
        kcgProductService.restoreFromRecycleBin(ids);
        return ActionResult.success("已恢复商品");
    }

    @Operation(summary = "查询永久删除权限")
    @GetMapping("/recycleCapabilities")
    public ActionResult<Map<String, Object>> recycleCapabilities() {
        boolean administrator = Boolean.TRUE.equals(UserProvider.getUser().getIsAdministrator());
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("canPermanentDelete", administrator && StpUtil.hasPermission("btn_remove"));
        result.put("canBatchPermanentDelete", administrator && StpUtil.hasPermission("btn_batchRemove"));
        return ActionResult.success(result);
    }

    @Operation(summary = "批量关联供应商")
    @PostMapping("/batchLinkSupplier")
    public ActionResult<Map<String, Object>> batchLinkSupplier(@RequestBody KcgProductBatchLinkSupplierForm form) {
        if (form == null || form.getProductIds() == null || form.getProductIds().isEmpty()) {
            return ActionResult.fail("请先勾选商品");
        }
        if (StringUtil.isEmpty(form.getSupplierId())) {
            return ActionResult.fail("请选择供应商");
        }
        Map<String, Object> result = kcgProductService.batchLinkSupplier(form);
        return ActionResult.success(result);
    }

    @Operation(summary = "同步线索池（写入 clueSyncStatus，采购线索池仅展示已同步商品）")
    @PostMapping("/syncCluePool")
    public ActionResult<Map<String, Object>> syncCluePool(@RequestBody Map<String, Object> body) {
        List<String> ids = extractIds(body);
        if (ids.isEmpty()) {
            return ActionResult.fail("请先勾选商品");
        }
        Map<String, Object> result = kcgProductService.syncCluePool(ids);
        String message = String.valueOf(result.getOrDefault("message", "同步完成"));
        return ActionResult.success(message, result);
    }

    @Operation(summary = "提交审核（type=supplier|internal）")
    @PostMapping("/{id}/submitAudit")
    public ActionResult<Object> submitAudit(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        String type = body == null || body.get("type") == null ? "internal" : String.valueOf(body.get("type"));
        kcgProductService.submitAudit(id, type);
        boolean supplier = "supplier".equalsIgnoreCase(type) || "供应商".equals(type) || "供应商审核".equals(type);
        return ActionResult.success(supplier ? "已提交供应商审核" : "已提交内部审核");
    }

    @Operation(summary = "审核通过/驳回（type=supplier|internal）")
    @PostMapping("/{id}/audit")
    public ActionResult<Object> audit(@PathVariable("id") String id, @RequestBody Map<String, Object> body) {
        Object passObj = body == null ? null : body.get("pass");
        boolean pass = passObj instanceof Boolean ? (Boolean) passObj : "true".equalsIgnoreCase(String.valueOf(passObj));
        Object commentObj = body == null ? null : body.get("comment");
        String type = body == null || body.get("type") == null ? "internal" : String.valueOf(body.get("type"));
        kcgProductService.audit(id, type, pass, commentObj == null ? null : String.valueOf(commentObj));
        boolean supplier = "supplier".equalsIgnoreCase(type) || "供应商".equals(type) || "供应商审核".equals(type);
        String label = supplier ? "供应商审核" : "内部审核";
        return ActionResult.success(pass ? (label + "通过") : (label + "已驳回"));
    }

    private List<String> extractIds(Map<String, Object> body) {
        if (body == null) {
            return Collections.emptyList();
        }
        Object raw = body.get("ids");
        if (raw == null) {
            raw = body.get("productIds");
        }
        if (!(raw instanceof List)) {
            return Collections.emptyList();
        }
        List<String> ids = new ArrayList<>();
        for (Object o : (List<?>) raw) {
            if (o != null && StringUtil.isNotEmpty(String.valueOf(o))) {
                ids.add(String.valueOf(o));
            }
        }
        return ids;
    }

    private String validate(KcgProductForm form, boolean isCreate) {
        if (StringUtil.isEmpty(form.getProductName())) {
            return "商品名称不能为空";
        }
        if (StringUtil.isEmpty(form.getMaterialType())) {
            form.setMaterialType("finished");
        }
        if (StringUtil.isEmpty(form.getProductType())) {
            form.setProductType(form.getMaterialType());
        }
        if (StringUtil.isEmpty(form.getCategory1())) {
            return "一级类目不能为空";
        }
        if (StringUtil.isEmpty(form.getCategory2())) {
            form.setCategory2(form.getCategory1());
        }
        if (StringUtil.isEmpty(form.getBrand())) {
            return "品牌不能为空";
        }
        if (form.getSalePrice() == null) {
            form.setSalePrice(java.math.BigDecimal.ZERO);
        }
        if (form.getSalePrice().signum() < 0) {
            return "基本售价不能为负数";
        }
        if (StringUtil.isEmpty(form.getCurrency())) {
            form.setCurrency("CNY");
        }
        return null;
    }
}
