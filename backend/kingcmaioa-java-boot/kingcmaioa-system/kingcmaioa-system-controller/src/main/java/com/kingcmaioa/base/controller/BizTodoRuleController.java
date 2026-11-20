package com.kingcmaioa.base.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleForm;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleListVO;
import com.kingcmaioa.base.model.bizTodo.PaginationBizTodo;
import com.kingcmaioa.base.service.BizTodoRuleService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Tag(name = "业务待办规则", description = "BizTodoRule")
@RestController
@RequestMapping("/api/system/BizTodoRule")
@RequiredArgsConstructor
public class BizTodoRuleController {

    private final BizTodoRuleService bizTodoRuleService;

    @Operation(summary = "规则列表")
    @GetMapping
    public ActionResult<PageListVO<BizTodoRuleListVO>> list(PaginationBizTodo pagination) {
        List<BizTodoRuleListVO> list = bizTodoRuleService.getList(pagination);
        list = pagination.setData(list, list.size());
        PageListVO<BizTodoRuleListVO> vo = new PageListVO<>();
        vo.setList(list);
        PaginationVO page = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }

    @Operation(summary = "规则详情")
    @GetMapping("/{id}")
    public ActionResult<BizTodoRuleForm> info(@PathVariable String id) {
        return ActionResult.success(bizTodoRuleService.getInfo(id));
    }

    @Operation(summary = "新建规则")
    @PostMapping
    public ActionResult<Object> create(@RequestBody BizTodoRuleForm form) {
        bizTodoRuleService.create(form);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "更新规则")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable String id, @RequestBody BizTodoRuleForm form) {
        bizTodoRuleService.update(id, form);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "删除规则")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable String id) {
        bizTodoRuleService.delete(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "启停")
    @PutMapping("/{id}/Actions/State")
    public ActionResult<Object> state(@PathVariable String id, @RequestParam Integer enabledMark) {
        bizTodoRuleService.updateEnabled(id, enabledMark);
        return ActionResult.success(MsgCode.SU004.get());
    }

    @Operation(summary = "复制")
    @PostMapping("/{id}/Actions/Copy")
    public ActionResult<Object> copy(@PathVariable String id) {
        bizTodoRuleService.copy(id);
        return ActionResult.success(MsgCode.SU001.get());
    }

    @Operation(summary = "预览命中")
    @GetMapping("/{id}/preview")
    public ActionResult<ListVO<Map<String, Object>>> preview(@PathVariable String id) {
        ListVO<Map<String, Object>> vo = new ListVO<>();
        vo.setList(bizTodoRuleService.preview(id));
        return ActionResult.success(vo);
    }

    @Operation(summary = "测试发送（忽略每日发送时刻）")
    @PostMapping("/{id}/Actions/TestSend")
    public ActionResult<Map<String, Object>> testSend(@PathVariable String id) {
        int sent = bizTodoRuleService.testSend(id);
        Map<String, Object> map = new java.util.HashMap<>();
        map.put("sent", sent);
        return ActionResult.success(map);
    }
}
