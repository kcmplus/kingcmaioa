package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgSalesLeadEntity;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadForm;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadPagination;
import com.kingcmaioa.service.KcgSalesLeadService;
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
 * 销售线索表单
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "销售线索", description = "KcgSalesLead")
@RequestMapping("/api/example/KcgSalesLead")
public class KcgSalesLeadController {

    private final KcgSalesLeadService kcgSalesLeadService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody(required = false) KcgSalesLeadPagination pagination) {
        if (pagination == null) {
            pagination = new KcgSalesLeadPagination();
        }
        List<KcgSalesLeadEntity> list = kcgSalesLeadService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgSalesLeadEntity entity = kcgSalesLeadService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("销售线索不存在");
        }
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建（自动生成线索单号）")
    @PostMapping
    public ActionResult<Map<String, Object>> create(@RequestBody KcgSalesLeadForm form) {
        try {
            return ActionResult.success(kcgSalesLeadService.create(form));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody KcgSalesLeadForm form) {
        try {
            kcgSalesLeadService.update(id, form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgSalesLeadService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgSalesLeadService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }
}
