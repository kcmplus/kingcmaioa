package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.model.kcginboundexception.KcgInboundExceptionPagination;
import com.kingcmaioa.service.KcgInboundExceptionService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.kingcmaioa.constant.MsgCode;

/**
 * 入库异常单（破损/丢件）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "入库异常单", description = "KcgInboundException")
@RequestMapping("/api/example/KcgInboundException")
public class KcgInboundExceptionController {

    private final KcgInboundExceptionService kcgInboundExceptionService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgInboundExceptionPagination pagination) {
        List<KcgInboundExceptionEntity> list = kcgInboundExceptionService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "状态KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Object>> kpi() {
        return ActionResult.success(kcgInboundExceptionService.kpi());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> detail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgInboundExceptionService.getDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "按业务单反查")
    @GetMapping("/byBiz")
    public ActionResult<KcgInboundExceptionEntity> byBiz(@RequestParam("bizType") String bizType,
                                                         @RequestParam("bizId") String bizId) {
        return ActionResult.success(kcgInboundExceptionService.findByBiz(bizType, bizId));
    }

    @Operation(summary = "更新明细责任方/原因")
    @PutMapping("/{id}/lines")
    public ActionResult<Object> updateLines(@PathVariable("id") String id,
                                            @RequestBody List<Map<String, Object>> lines) {
        try {
            kcgInboundExceptionService.updateLines(id, lines);
            return ActionResult.success("已保存");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "推进状态")
    @PostMapping("/{id}/updateStatus")
    public ActionResult<Object> updateStatus(@PathVariable("id") String id,
                                             @RequestBody Map<String, Object> body) {
        try {
            String status = body == null || body.get("status") == null ? null : String.valueOf(body.get("status"));
            String handleResult = body == null || body.get("handleResult") == null
                    ? null : String.valueOf(body.get("handleResult"));
            kcgInboundExceptionService.updateStatus(id, status, handleResult);
            return ActionResult.success("状态已更新");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgInboundExceptionService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgInboundExceptionService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
