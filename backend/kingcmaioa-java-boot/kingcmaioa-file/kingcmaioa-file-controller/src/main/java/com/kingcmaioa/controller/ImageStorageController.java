package com.kingcmaioa.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.service.images.ImageMigration;
import com.kingcmaioa.service.images.ImageStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/file/image-storage")
@RequiredArgsConstructor
public class ImageStorageController {
    private final ImageStorageService images;
    private final ImageMigration migration;

    @GetMapping
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> settings() { return ActionResult.success(images.describe()); }

    @PutMapping
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> save(@RequestBody ImageStorageService.Settings settings) {
        images.save(settings);
        return ActionResult.success(images.describe());
    }

    @GetMapping("/migration")
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> migration() { return ActionResult.success(migration.progress()); }

    @PostMapping("/migration/{action}")
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> command(@PathVariable("action") String action) {
        migration.command(action);
        return ActionResult.success(migration.progress());
    }

    @PostMapping("/test")
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> testCos() {
        images.testCos();
        return ActionResult.success();
    }

    @PostMapping("/preview")
    @SaCheckPermission("sysConfig.parameter")
    public ActionResult<?> preview(@RequestBody Map<String, String> request) {
        return ActionResult.success(Collections.singletonMap("url", images.previewCdn(request.get("fileName"), request.get("origin"))));
    }

    @PostMapping("/resolve")
    @SaCheckLogin
    public ActionResult<?> resolve(@RequestBody List<String> paths) {
        return ActionResult.success(images.resolve(paths));
    }
}
