package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgPreCoopProductEntity;
import com.kingcmaioa.model.kcgprecoopproduct.KcgPreCoopProductPagination;
import com.kingcmaioa.service.KcgPreCoopProductService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 预合作商品
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "预合作商品", description = "KcgPreCoopProduct")
@RequestMapping("/api/example/KcgPreCoopProduct")
public class KcgPreCoopProductController {

    private final KcgPreCoopProductService kcgPreCoopProductService;

    @Operation(summary = "分页列表")
    @PostMapping("/getList")
    public ActionResult<PageListVO<Map<String, Object>>> list(@RequestBody KcgPreCoopProductPagination pagination) {
        List<KcgPreCoopProductEntity> list = kcgPreCoopProductService.getList(pagination);
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgPreCoopProductEntity entity = kcgPreCoopProductService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("预合作商品不存在");
        }
        Map<String, Object> data = JsonUtil.entityToMap(entity);
        return ActionResult.success(data);
    }
}
