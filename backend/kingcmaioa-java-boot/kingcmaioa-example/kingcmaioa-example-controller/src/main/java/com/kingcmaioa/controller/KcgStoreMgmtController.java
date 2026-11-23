package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgSmCreditEntity;
import com.kingcmaioa.entity.KcgSmOnboardEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmAuditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCompanyPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmLinkCustomerForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmCreditPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmOnboardPagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStoreForm;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmStorePagination;
import com.kingcmaioa.model.kcgstoremgmt.KcgSmTransferOwnerForm;
import com.kingcmaioa.service.KcgStoreMgmtService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "门店管理", description = "KcgStoreMgmt")
@RequestMapping("/api/example/KcgStoreMgmt")
public class KcgStoreMgmtController {

    private final KcgStoreMgmtService kcgStoreMgmtService;

    @Operation(summary = "公司分页")
    @PostMapping("/company/getList")
    public ActionResult<PageListVO<Map<String, Object>>> companyList(@RequestBody KcgSmCompanyPagination pagination) {
        List<?> list = kcgStoreMgmtService.getCompanyList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "公司详情（含门店）")
    @GetMapping("/company/{id}")
    public ActionResult<Map<String, Object>> companyInfo(@PathVariable("id") String id) {
        Map<String, Object> data = kcgStoreMgmtService.getCompanyInfo(id);
        if (data == null) {
            return ActionResult.fail("公司不存在");
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建公司")
    @PostMapping("/company")
    public ActionResult<Object> createCompany(@RequestBody KcgSmCompanyForm form) {
        try {
            kcgStoreMgmtService.createCompany(form);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改公司")
    @PutMapping("/company/{id}")
    public ActionResult<Object> updateCompany(@PathVariable("id") String id, @RequestBody KcgSmCompanyForm form) {
        kcgStoreMgmtService.updateCompany(id, form);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "删除公司")
    @DeleteMapping("/company/{id}")
    public ActionResult<Object> deleteCompany(@PathVariable("id") String id) {
        kcgStoreMgmtService.deleteCompany(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除公司")
    @DeleteMapping("/company/batchRemove")
    public ActionResult<Object> batchDeleteCompany(@RequestBody List<String> ids) {
        kcgStoreMgmtService.batchDeleteCompany(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "从客户公司创建客户档案")
    @PostMapping("/company/{id}/createCustomer")
    public ActionResult<Object> createCustomer(@PathVariable("id") String id) {
        try {
            String customerId = kcgStoreMgmtService.createCustomerFromCompany(id);
            return ActionResult.success(customerId);
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "绑定已有客户档案")
    @PostMapping("/company/{id}/linkCustomer")
    public ActionResult<Object> linkCustomer(@PathVariable("id") String id, @RequestBody KcgSmLinkCustomerForm form) {
        try {
            kcgStoreMgmtService.linkCustomer(id, form == null ? null : form.getCustomerId());
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "门店分页")
    @PostMapping("/store/getList")
    public ActionResult<PageListVO<Map<String, Object>>> storeList(@RequestBody KcgSmStorePagination pagination) {
        List<KcgSmStoreEntity> list = kcgStoreMgmtService.getStoreList(pagination);
        List<Map<String, Object>> realList = ensureListIds(list, JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list)));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "门店统计")
    @GetMapping("/store/stats")
    public ActionResult<Map<String, Object>> storeStats() {
        return ActionResult.success(kcgStoreMgmtService.getStoreStats());
    }

    @Operation(summary = "门店详情")
    @GetMapping("/store/{id}")
    public ActionResult<Map<String, Object>> storeInfo(@PathVariable("id") String id) {
        KcgSmStoreEntity entity = kcgStoreMgmtService.getStoreInfo(id);
        if (entity == null) {
            return ActionResult.fail("门店不存在");
        }
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建门店")
    @PostMapping("/store")
    public ActionResult<Object> createStore(@RequestBody KcgSmStoreForm form) {
        try {
            kcgStoreMgmtService.createStore(form);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改门店")
    @PutMapping("/store/{id}")
    public ActionResult<Object> updateStore(@PathVariable("id") String id, @RequestBody KcgSmStoreForm form) {
        try {
            kcgStoreMgmtService.updateStore(id, form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "转让门店负责人")
    @PostMapping("/store/{id}/transferOwner")
    public ActionResult<Object> transferStoreOwner(@PathVariable("id") String id, @RequestBody KcgSmTransferOwnerForm form) {
        try {
            kcgStoreMgmtService.transferStoreOwner(id, form == null ? null : form.getOwnerId());
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除门店")
    @DeleteMapping("/store/{id}")
    public ActionResult<Object> deleteStore(@PathVariable("id") String id) {
        kcgStoreMgmtService.deleteStore(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除门店")
    @DeleteMapping("/store/batchRemove")
    public ActionResult<Object> batchDeleteStore(@RequestBody List<String> ids) {
        kcgStoreMgmtService.batchDeleteStore(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "开户分页")
    @PostMapping("/onboard/getList")
    public ActionResult<PageListVO<Map<String, Object>>> onboardList(@RequestBody KcgSmOnboardPagination pagination) {
        List<KcgSmOnboardEntity> list = kcgStoreMgmtService.getOnboardList(pagination);
        List<Map<String, Object>> realList = ensureListIds(list, JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list)));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "开户详情")
    @GetMapping("/onboard/{id}")
    public ActionResult<Map<String, Object>> onboardInfo(@PathVariable("id") String id) {
        KcgSmOnboardEntity entity = kcgStoreMgmtService.getOnboardInfo(id);
        if (entity == null) {
            return ActionResult.fail("开户申请不存在");
        }
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建开户")
    @PostMapping("/onboard")
    public ActionResult<Object> createOnboard(@RequestBody KcgSmOnboardForm form,
            @RequestParam(value = "submit", required = false, defaultValue = "false") boolean submit) {
        try {
            boolean s = submit || Boolean.TRUE.equals(form.getSubmit());
            kcgStoreMgmtService.saveOnboard(form, s);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改开户")
    @PutMapping("/onboard/{id}")
    public ActionResult<Object> updateOnboard(@PathVariable("id") String id, @RequestBody KcgSmOnboardForm form,
            @RequestParam(value = "submit", required = false, defaultValue = "false") boolean submit) {
        try {
            boolean s = submit || Boolean.TRUE.equals(form.getSubmit());
            kcgStoreMgmtService.updateOnboard(id, form, s);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "审核开户")
    @PostMapping("/onboard/audit")
    public ActionResult<Object> auditOnboard(@RequestBody KcgSmAuditForm form) {
        try {
            kcgStoreMgmtService.auditOnboard(form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "授信分页")
    @PostMapping("/credit/getList")
    public ActionResult<PageListVO<Map<String, Object>>> creditList(@RequestBody KcgSmCreditPagination pagination) {
        List<KcgSmCreditEntity> list = kcgStoreMgmtService.getCreditList(pagination);
        List<Map<String, Object>> realList = ensureListIds(list, JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list)));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "授信详情")
    @GetMapping("/credit/{id}")
    public ActionResult<Map<String, Object>> creditInfo(@PathVariable("id") String id) {
        KcgSmCreditEntity entity = kcgStoreMgmtService.getCreditInfo(id);
        if (entity == null) {
            return ActionResult.fail("授信申请不存在");
        }
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建授信")
    @PostMapping("/credit")
    public ActionResult<Object> createCredit(@RequestBody KcgSmCreditForm form,
            @RequestParam(value = "submit", required = false, defaultValue = "false") boolean submit) {
        try {
            boolean s = submit || Boolean.TRUE.equals(form.getSubmit());
            kcgStoreMgmtService.saveCredit(form, s);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改授信")
    @PutMapping("/credit/{id}")
    public ActionResult<Object> updateCredit(@PathVariable("id") String id, @RequestBody KcgSmCreditForm form,
            @RequestParam(value = "submit", required = false, defaultValue = "false") boolean submit) {
        try {
            boolean s = submit || Boolean.TRUE.equals(form.getSubmit());
            kcgStoreMgmtService.updateCredit(id, form, s);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "审核授信")
    @PostMapping("/credit/audit")
    public ActionResult<Object> auditCredit(@RequestBody KcgSmAuditForm form) {
        try {
            kcgStoreMgmtService.auditCredit(form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }
    @Operation(summary = "删除开户申请")
    @DeleteMapping("/onboard/{id}")
    public ActionResult<Object> deleteOnboard(@PathVariable("id") String id) {
        kcgStoreMgmtService.deleteOnboard(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除开户申请")
    @DeleteMapping("/onboard/batchRemove")
    public ActionResult<Object> batchDeleteOnboard(@RequestBody List<String> ids) {
        kcgStoreMgmtService.batchDeleteOnboard(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除信用申请")
    @DeleteMapping("/credit/{id}")
    public ActionResult<Object> deleteCredit(@PathVariable("id") String id) {
        kcgStoreMgmtService.deleteCredit(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除信用申请")
    @DeleteMapping("/credit/batchRemove")
    public ActionResult<Object> batchDeleteCredit(@RequestBody List<String> ids) {
        kcgStoreMgmtService.batchDeleteCredit(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    /** 列表序列化偶发丢失 id 时，从实体回填，避免前端详情跳转 id=undefined */
    private static List<Map<String, Object>> ensureListIds(List<?> entities, List<Map<String, Object>> maps) {
        if (maps == null) {
            return new ArrayList<>();
        }
        if (entities == null) {
            return maps;
        }
        for (int i = 0; i < maps.size() && i < entities.size(); i++) {
            Map<String, Object> row = maps.get(i);
            if (row == null) {
                continue;
            }
            if (row.get("id") != null && String.valueOf(row.get("id")).length() > 0) {
                continue;
            }
            Object ent = entities.get(i);
            if (ent instanceof KcgSmStoreEntity) {
                row.put("id", ((KcgSmStoreEntity) ent).getId());
            } else if (ent instanceof KcgSmOnboardEntity) {
                row.put("id", ((KcgSmOnboardEntity) ent).getId());
            } else if (ent instanceof KcgSmCreditEntity) {
                row.put("id", ((KcgSmCreditEntity) ent).getId());
            }
        }
        return maps;
    }

}
