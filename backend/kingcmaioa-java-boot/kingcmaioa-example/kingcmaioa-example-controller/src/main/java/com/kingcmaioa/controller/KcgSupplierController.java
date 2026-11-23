package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgSupplierEntity;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierForm;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierPagination;
import com.kingcmaioa.service.KcgSupplierService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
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

import java.util.List;
import java.util.Map;

/**
 * 供应商中心（Vuexy 风格自定义前后端）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "供应商中心", description = "KcgSupplier")
@RequestMapping("/api/example/KcgSupplier")
public class KcgSupplierController {

    private final KcgSupplierService kcgSupplierService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgSupplierPagination pagination) {
        List<KcgSupplierEntity> list = kcgSupplierService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "按供应商名称查重：前端输入后即时提示，避免填完整再被拦截")
    @GetMapping("/checkName")
    public ActionResult<Map<String, Object>> checkName(
            @RequestParam("supplierName") String supplierName,
            @RequestParam(value = "excludeId", required = false) String excludeId) {
        return ActionResult.success(kcgSupplierService.findByName(supplierName, excludeId));
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgSupplierEntity entity = kcgSupplierService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("供应商不存在");
        }
        // 与列表一致：走 JSON 序列化，保证字段名（id / tableCert 等）与前端对齐
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid KcgSupplierForm form) {
        fillDefaults(form);
        kcgSupplierService.create(form);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid KcgSupplierForm form) {
        fillDefaults(form);
        kcgSupplierService.update(id, form);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "供应商关联的需求单与采购单")
    @GetMapping("/{id}/relatedOrders")
    public ActionResult<Map<String, Object>> relatedOrders(@PathVariable("id") String id) {
        return ActionResult.success(kcgSupplierService.listRelatedOrders(id));
    }

    @Operation(summary = "供应商关联商品（商品总表，支持分页筛选）")
    @GetMapping("/{id}/products")
    public ActionResult<PageListVO<Map<String, Object>>> products(
            @PathVariable("id") String id,
            com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination pagination) {
        List<Map<String, Object>> list = kcgSupplierService.listProducts(id, pagination);
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(list);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgSupplierService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgSupplierService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "合作审核")
    @PostMapping("/{id}/audit")
    public ActionResult<Object> audit(@PathVariable("id") String id, @RequestBody Map<String, Object> body) {
        Object passObj = body == null ? null : body.get("pass");
        boolean pass = passObj instanceof Boolean ? (Boolean) passObj : "true".equalsIgnoreCase(String.valueOf(passObj));
        Object commentObj = body == null ? null : body.get("comment");
        kcgSupplierService.audit(id, pass, commentObj == null ? null : String.valueOf(commentObj));
        return ActionResult.success(pass ? "审核通过，供应商已进入合作中" : "已驳回，供应商退回建联中");
    }

    @Operation(summary = "批量合作审核")
    @PostMapping("/batchAudit")
    @SuppressWarnings("unchecked")
    public ActionResult<Object> batchAudit(@RequestBody Map<String, Object> body) {
        List<String> ids = body == null ? null : (List<String>) body.get("ids");
        Object passObj = body == null ? null : body.get("pass");
        boolean pass = passObj instanceof Boolean ? (Boolean) passObj : "true".equalsIgnoreCase(String.valueOf(passObj));
        Object commentObj = body == null ? null : body.get("comment");
        int n = kcgSupplierService.batchAudit(ids, pass, commentObj == null ? null : String.valueOf(commentObj));
        return ActionResult.success(pass
                ? ("批量审核通过 " + n + " 条，已进入合作中")
                : ("批量驳回 " + n + " 条，已退回建联中"));
    }

    @Operation(summary = "批量变更合作状态")
    @PostMapping("/batchChangeStatus")
    @SuppressWarnings("unchecked")
    public ActionResult<Object> batchChangeStatus(@RequestBody Map<String, Object> body) {
        List<String> ids = body == null ? null : (List<String>) body.get("ids");
        Object statusObj = body == null ? null : body.get("supplierStatus");
        String supplierStatus = statusObj == null ? null : String.valueOf(statusObj);
        List<String> allowFrom = body == null ? null : (List<String>) body.get("allowFrom");
        int n = kcgSupplierService.batchChangeStatus(ids, supplierStatus, allowFrom);
        return ActionResult.success("已处理 " + n + " 条");
    }

    /** 提交不再做必填空值校验，仅补默认值 */
    private void fillDefaults(KcgSupplierForm form) {
        if (StringUtil.isEmpty(form.getCurrency())) {
            form.setCurrency("CNY");
        }
    }
}
