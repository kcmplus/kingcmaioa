package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;
import com.kingcmaioa.model.kcgoverseasinbound.KcgOverseasInboundPagination;
import com.kingcmaioa.service.KcgOverseasInboundService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "国外仓入库", description = "KcgOverseasInbound")
@RequestMapping("/api/example/KcgOverseasInbound")
public class KcgOverseasInboundController {

    private final KcgOverseasInboundService kcgOverseasInboundService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgOverseasInboundPagination pagination) {
        List<KcgOverseasInboundEntity> list = kcgOverseasInboundService.getList(pagination);
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list)));
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Long>> kpi() {
        return ActionResult.success(kcgOverseasInboundService.kpi());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> detail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgOverseasInboundService.detail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "从头程生成RCV")
    @PostMapping("/createFromFirstMile")
    public ActionResult<Map<String, Object>> createFromFirstMile(@RequestBody Map<String, Object> b) {
        try {
            return ActionResult.success(kcgOverseasInboundService.createFromFirstMile(String.valueOf(b.get("shipId"))));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "保存验收草稿")
    @PutMapping("/{id}/saveAccept")
    public ActionResult<Object> saveAccept(@PathVariable("id") String id, @RequestBody Map<String, Object> body) {
        try {
            kcgOverseasInboundService.saveAccept(id, body);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "提交验收")
    @PostMapping("/{id}/submitAccept")
    public ActionResult<Object> submitAccept(@PathVariable("id") String id) {
        try {
            kcgOverseasInboundService.submitAccept(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "预览分摊")
    @PostMapping("/{id}/previewAlloc")
    public ActionResult<List<Map<String, Object>>> previewAlloc(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgOverseasInboundService.previewAlloc(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认分摊并入库")
    @PostMapping("/{id}/confirmAlloc")
    public ActionResult<Object> confirmAlloc(@PathVariable("id") String id) {
        try {
            kcgOverseasInboundService.confirmAlloc(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "可选已到仓头程")
    @GetMapping("/arrivedShipOptions")
    public ActionResult<List<Map<String, String>>> arrivedShipOptions() {
        return ActionResult.success(kcgOverseasInboundService.arrivedShipOptions());
    }
}
