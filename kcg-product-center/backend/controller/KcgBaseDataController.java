package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgBaseDataEntity;
import com.kingcmaioa.service.KcgBaseDataService;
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

@RestController
@RequiredArgsConstructor
@Tag(name = "KCG基础数据字典项", description = "KcgBaseData")
@RequestMapping("/api/example/KcgBaseData")
public class KcgBaseDataController {

    private final KcgBaseDataService kcgBaseDataService;

    @Operation(summary = "按分类查字典项树")
    @GetMapping("/{typeId}")
    public ActionResult<ListVO<Map<String, Object>>> list(
            @PathVariable("typeId") String typeId,
            @RequestParam(value = "keyword", required = false) String keyword) {
        List<KcgBaseDataEntity> tree = kcgBaseDataService.listByTypeId(typeId, keyword);
        ListVO<Map<String, Object>> vo = new ListVO<>();
        vo.setList(JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(tree)));
        return ActionResult.success(vo);
    }

    @Operation(summary = "按下拉编码取选项（商品中心用）")
    @GetMapping("/Selector/ByCode/{typeCode}")
    public ActionResult<List<Map<String, Object>>> selectorByCode(@PathVariable("typeCode") String typeCode) {
        return ActionResult.success(kcgBaseDataService.selectorByTypeCode(typeCode));
    }

    @Operation(summary = "按分类ID取选项")
    @GetMapping("/{typeId}/Data/Selector")
    public ActionResult<List<Map<String, Object>>> selectorByTypeId(@PathVariable("typeId") String typeId) {
        return ActionResult.success(kcgBaseDataService.selectorByTypeId(typeId));
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}/Info")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgBaseDataEntity entity = kcgBaseDataService.getById(id);
        if (entity == null) {
            return ActionResult.fail("字典项不存在");
        }
        return ActionResult.success(JsonUtil.entityToMap(entity));
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody KcgBaseDataEntity entity) {
        if (StringUtil.isEmpty(entity.getFullName()) || StringUtil.isEmpty(entity.getEnCode())) {
            return ActionResult.fail("名称和编码不能为空");
        }
        kcgBaseDataService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody KcgBaseDataEntity entity) {
        kcgBaseDataService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgBaseDataService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
}
