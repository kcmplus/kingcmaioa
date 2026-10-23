package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgCustomerEntity;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerForm;
import com.kingcmaioa.model.kcgcustomer.KcgCustomerPagination;
import com.kingcmaioa.service.KcgCustomerService;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 客户与门店（Vuexy 风格自定义前后端）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "客户与门店", description = "KcgCustomer")
@RequestMapping("/api/example/KcgCustomer")
public class KcgCustomerController {

    private final KcgCustomerService kcgCustomerService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgCustomerPagination pagination) {
        List<KcgCustomerEntity> list = kcgCustomerService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgCustomerEntity entity = kcgCustomerService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("客户不存在");
        }
        Map<String, Object> data = JsonUtil.getJsonToBean(JsonUtil.getObjectToString(entity), Map.class);
        if (data != null && !data.containsKey("id") && entity.getId() != null) {
            data.put("id", entity.getId());
        }
        return ActionResult.success(data);
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid KcgCustomerForm form) {
        String err = validate(form);
        if (StringUtil.isNotEmpty(err)) {
            return ActionResult.fail(err);
        }
        try {
            kcgCustomerService.create(form);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody @Valid KcgCustomerForm form) {
        String err = validate(form);
        if (StringUtil.isNotEmpty(err)) {
            return ActionResult.fail(err);
        }
        try {
            kcgCustomerService.update(id, form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (RuntimeException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgCustomerService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgCustomerService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    private String validate(KcgCustomerForm form) {
        // 客户为主数据：不必先选客户公司；无公司时由服务端自动建壳并双向绑定
        if (StringUtil.isEmpty(form.getLegalName()) && StringUtil.isEmpty(form.getDbaName())) {
            return "客户名称不能为空（法律名称或DBA名称至少填写一项）";
        }

        // 其他字段全部可选，用户可以随时补充
        return null;
    }
}
