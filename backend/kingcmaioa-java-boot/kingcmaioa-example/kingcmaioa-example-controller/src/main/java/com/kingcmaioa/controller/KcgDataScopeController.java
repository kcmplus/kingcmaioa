package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.entity.KcgDataScopeEntity;
import com.kingcmaioa.service.KcgDataScopeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 门店订单数据权限（按权限组配置）
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "门店数据权限", description = "KcgDataScope")
@RequestMapping("/api/example/KcgDataScope")
public class KcgDataScopeController {

    private final KcgDataScopeService dataScopeService;

    @Operation(summary = "获取权限组数据范围")
    @GetMapping("/config/{groupId}")
    public ActionResult<Map<String, Object>> config(@PathVariable("groupId") String groupId) {
        KcgDataScopeEntity entity = dataScopeService.getByGroupId(groupId);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("groupId", groupId);
        m.put("scopeType", entity != null && entity.getScopeType() != null ? entity.getScopeType() : "self");
        return ActionResult.success(m);
    }

    @Operation(summary = "保存权限组数据范围")
    @PostMapping("/save")
    public ActionResult<Map<String, Object>> save(@RequestBody Map<String, Object> body) {
        try {
            String groupId = body == null ? null : String.valueOf(body.get("groupId"));
            String scopeType = body == null ? null : String.valueOf(body.get("scopeType"));
            dataScopeService.save(groupId, scopeType);
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("groupId", groupId);
            m.put("scopeType", scopeType);
            m.put("msg", "保存成功");
            return ActionResult.success(m);
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "当前登录用户的数据范围与可切换销售人员")
    @GetMapping("/current")
    public ActionResult<Map<String, Object>> current() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("scopeType", dataScopeService.currentScopeType());
        m.put("ownerIds", dataScopeService.visibleOwnerIds());
        m.put("staff", dataScopeService.visibleStaff());
        return ActionResult.success(m);
    }
}
