package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.entity.KcgBaseTypeEntity;
import com.kingcmaioa.service.KcgBaseTypeService;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "KCG基础数据分类", description = "KcgBaseType")
@RequestMapping("/api/example/KcgBaseType")
public class KcgBaseTypeController {

    private final KcgBaseTypeService kcgBaseTypeService;

    @Operation(summary = "分类树列表")
    @GetMapping
    public ActionResult<ListVO<Map<String, Object>>> list() {
        List<KcgBaseTypeEntity> tree = kcgBaseTypeService.listTree();
        ListVO<Map<String, Object>> vo = new ListVO<>();
        vo.setList(JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(tree)));
        return ActionResult.success(vo);
    }

    @Operation(summary = "分类下拉")
    @GetMapping("/Selector")
    public ActionResult<List<Map<String, Object>>> selector() {
        return ActionResult.success(kcgBaseTypeService.selector());
    }

    @Operation(summary = "详情")
    @GetMapping("/{id}")
    public ActionResult<Map<String, Object>> info(@PathVariable("id") String id) {
        KcgBaseTypeEntity entity = kcgBaseTypeService.getById(id);
        if (entity == null) {
            return ActionResult.fail("分类不存在");
        }
        return ActionResult.success(JsonUtil.entityToMap(entity));
    }

    @Operation(summary = "新建")
    @PostMapping
    public ActionResult<Object> create(@RequestBody KcgBaseTypeEntity entity) {
        if (StringUtil.isEmpty(entity.getFullName()) || StringUtil.isEmpty(entity.getEnCode())) {
            return ActionResult.fail("名称和编码不能为空");
        }
        kcgBaseTypeService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "修改")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id, @RequestBody KcgBaseTypeEntity entity) {
        kcgBaseTypeService.update(id, entity);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        kcgBaseTypeService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }
}
