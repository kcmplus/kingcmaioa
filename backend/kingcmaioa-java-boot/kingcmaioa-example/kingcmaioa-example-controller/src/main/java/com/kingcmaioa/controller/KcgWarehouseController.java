package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehouseForm;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehousePagination;
import com.kingcmaioa.service.KcgWarehouseService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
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

import java.util.List;
import java.util.Map;

/**
 * 仓库管理（国内仓 / 国外仓）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "仓库管理", description = "KcgWarehouse")
@RequestMapping("/api/example/KcgWarehouse")
public class KcgWarehouseController {

    private final KcgWarehouseService kcgWarehouseService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgWarehousePagination pagination) {
        List<KcgWarehouseEntity> list = kcgWarehouseService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "下拉选项")
    @GetMapping("/options")
    public ActionResult<List<Map<String, Object>>> options(
            @RequestParam(value = "regionType", required = false) String regionType) {
        return ActionResult.success(kcgWarehouseService.options(regionType));
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgWarehouseEntity entity = kcgWarehouseService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("仓库不存在");
        }
        return ActionResult.success(JsonUtil.entityToMap(entity));
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody KcgWarehouseForm form) {
        try {
            kcgWarehouseService.create(form);
            return ActionResult.success(MsgCode.SU001.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody KcgWarehouseForm form) {
        try {
            if (StringUtil.isEmpty(form.getId())) {
                form.setId(id);
            }
            kcgWarehouseService.update(id, form);
            return ActionResult.success(MsgCode.SU004.get());
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgWarehouseService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgWarehouseService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }
}
