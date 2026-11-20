package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMileCreateForm;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMilePagination;
import com.kingcmaioa.service.KcgFirstMileService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.kingcmaioa.constant.MsgCode;

/**
 * 头程运输单
 */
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
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "状态KPI")
    @GetMapping("/kpi")
    public ActionResult<Map<String, Object>> kpi() {
        return ActionResult.success(kcgFirstMileService.kpi());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> detail(@PathVariable("id") String id) {
        try {
            KcgFirstMileEntity entity = kcgFirstMileService.getDetail(id);
            return ActionResult.success(JsonUtil.entityToMap(entity));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "创建头程单（锁定库存）")
    @PostMapping("/create")
    public ActionResult<Map<String, Object>> create(@RequestBody KcgFirstMileCreateForm form) {
        try {
            return ActionResult.success(kcgFirstMileService.create(form));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认装箱 → 待发运")
    @PostMapping("/{id}/markPacked")
    public ActionResult<Object> markPacked(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgFirstMileService.markPacked(id, body);
            return ActionResult.success("已确认装箱");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认发运 → 在途（扣锁定）")
    @PostMapping("/{id}/markShip")
    public ActionResult<Object> markShip(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgFirstMileService.markShip(id, body);
            return ActionResult.success("已发运");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "完善物流信息")
    @PostMapping("/{id}/updateLogistics")
    public ActionResult<Object> updateLogistics(@PathVariable("id") String id,
                                                @RequestBody(required = false) Map<String, Object> body) {
        try {
            kcgFirstMileService.updateLogistics(id, body);
            return ActionResult.success("物流信息已保存");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "标记已到仓（不入库）")
    @PostMapping("/{id}/markArrive")
    public ActionResult<Object> markArrive(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.markArrive(id);
            return ActionResult.success("已标记到仓");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "办理入库验收（生成入库单，确认分摊后才加库存）")
    @PostMapping("/{id}/confirmInbound")
    public ActionResult<Map<String, Object>> confirmInbound(@PathVariable("id") String id) {
        try {
            return ActionResult.success(kcgFirstMileService.confirmInbound(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "作废（释放锁定）")
    @PostMapping("/{id}/cancel")
    public ActionResult<Object> cancel(@PathVariable("id") String id) {
        try {
            kcgFirstMileService.cancel(id);
            return ActionResult.success("已作废");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "可发货采购单选项（warehouseCodes 逗号分隔，空/all=全部国内仓）")
    @GetMapping("/poOptions")
    public ActionResult<List<Map<String, Object>>> poOptions(
            @RequestParam(value = "warehouseCodes", required = false) String warehouseCodes,
            @RequestParam(value = "warehouseCode", required = false) String warehouseCode) {
        try {
            String codes = StringUtil.isNotEmpty(warehouseCodes) ? warehouseCodes : warehouseCode;
            return ActionResult.success(kcgFirstMileService.poOptions(codes));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "可发货商品选项（warehouseCodes 逗号分隔，空/all=全部国内仓）")
    @GetMapping("/productOptions")
    public ActionResult<List<Map<String, Object>>> productOptions(
            @RequestParam(value = "warehouseCodes", required = false) String warehouseCodes,
            @RequestParam(value = "warehouseCode", required = false) String warehouseCode,
            @RequestParam(value = "keyword", required = false) String keyword) {
        try {
            String codes = StringUtil.isNotEmpty(warehouseCodes) ? warehouseCodes : warehouseCode;
            return ActionResult.success(kcgFirstMileService.productOptions(codes, keyword));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgFirstMileService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除")
    @DeleteMapping("/batchRemove")
    public ActionResult<Object> batchDelete(@RequestBody List<String> ids) {
        kcgFirstMileService.batchDelete(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
