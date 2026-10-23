package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMilePagination;
import com.kingcmaioa.service.KcgFirstMileService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "头程运输单", description = "KcgFirstMile")
@RequestMapping("/api/example/KcgFirstMile")
public class KcgFirstMileController {

    private final KcgFirstMileService kcgFirstMileService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgFirstMilePagination pagination) {
        List<KcgFirstMileEntity> list = kcgFirstMileService.getList(pagination);
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list)));
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Long>> kpi() {
        return ActionResult.success(kcgFirstMileService.kpi());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> detail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgFirstMileService.detail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "创建")
    @PostMapping("/create")
    public ActionResult<Map<String, Object>> create(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(kcgFirstMileService.create(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "标记装箱")
    @PostMapping("/{id}/markPacked")
    public ActionResult<Object> markPacked(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.markPacked(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "标记发运")
    @PostMapping("/{id}/markShip")
    public ActionResult<Object> markShip(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.markShip(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "完善物流信息")
    @PostMapping("/{id}/updateLogistics")
    public ActionResult<Object> updateLogistics(@PathVariable("id") String id, @RequestBody Map<String, Object> body) {
        try {
            kcgFirstMileService.updateLogistics(id, body);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "标记到仓")
    @PostMapping("/{id}/markArrive")
    public ActionResult<Object> markArrive(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.markArrive(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认入库并生成RCV（联调国外仓入库）")
    @PostMapping("/{id}/confirmInbound")
    public ActionResult<Map<String, Object>> confirmInbound(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgFirstMileService.confirmInbound(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "作废")
    @PostMapping("/{id}/cancel")
    public ActionResult<Object> cancel(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.cancel(id);
            return ActionResult.success("ok");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "采购单选项")
    @GetMapping("/poOptions")
    public ActionResult<List<Map<String, String>>> poOptions(@RequestParam(value = "warehouseCodes", required = false) String warehouseCodes) {
        return ActionResult.success(kcgFirstMileService.poOptions(warehouseCodes));
    }

    @Operation(summary = "商品选项")
    @GetMapping("/productOptions")
    public ActionResult<List<Map<String, Object>>> productOptions(
            @RequestParam(value = "warehouseCodes", required = false) String warehouseCodes,
            @RequestParam(value = "keyword", required = false) String keyword) {
        return ActionResult.success(kcgFirstMileService.productOptions(warehouseCodes, keyword));
    }
}
