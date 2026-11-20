/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.entity.TenantAccountEntity;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.model.user.*;
import com.kingcmaioa.service.TenantAccountService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.Md5Util;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;


/**
 * base_account
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021-09-18
 */
@Slf4j
@RestController
@Tag(name = "base_account", description = "example")
@RequestMapping("/api/tenant/account")
public class TenantAccountController extends SuperController<TenantAccountService, TenantAccountEntity> {

    @Autowired
    private TenantAccountService tenantAccountService;

    /**
     * 列表
     *
     * @param pagination 分页模型
     * @return
     */
    @Operation(summary = "列表")
    @GetMapping("/getList")
    public ActionResult<PageListVO<TenantAccountListVO>> list(PaginationTenantAccount pagination) {
        List<TenantAccountEntity> list = tenantAccountService.getList(pagination);
        List<TenantAccountListVO> listVO = JsonUtil.getJsonToList(list, TenantAccountListVO.class);
        PageListVO vo = new PageListVO();
        vo.setList(listVO);
        PaginationVO page = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        vo.setPagination(page);
        return ActionResult.success(vo);
    }


    /**
     * 创建
     *
     * @param accountForm 租户模型
     * @return
     */
    @Operation(summary = "创建")
    @PostMapping
    @Parameters({
            @Parameter(name = "accountForm", description = "租户模型",required = true),
    })
    public ActionResult create(@RequestBody TenantAccountCrForm accountForm) {
        TenantAccountEntity entity = JsonUtil.getJsonToBean(accountForm, TenantAccountEntity.class);
        TenantAccountEntity tenantAccountEntity = tenantAccountService.getInfoByAccount(entity.getAccount());
        if (tenantAccountEntity != null) {
            return ActionResult.fail("账户名称不能重复");
        }
        tenantAccountService.create(entity);
        return ActionResult.success("新建成功");
    }


    /**
     * 信息
     *
     * @param id 主键
     * @return
     */
    @Operation(summary = "信息")
    @GetMapping("/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
    })
    public ActionResult<TenantAccountInfoVO> info(@PathVariable("id") String id) {
        TenantAccountEntity entity = tenantAccountService.getInfo(id);
        TenantAccountInfoVO vo = JsonUtil.getJsonToBean(entity, TenantAccountInfoVO.class);
        return ActionResult.success(vo);
    }

    /**
     * 更新
     *
     * @param id 主键
     * @param tenantAccountUpForm 租户模型
     * @return
     */
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
            @Parameter(name = "tenantAccountUpForm", description = "租户模型",required = true),
    })
    public ActionResult update(@PathVariable("id") String id, @RequestBody TenantAccountUpForm tenantAccountUpForm) {
        TenantAccountEntity entity = tenantAccountService.getInfo(id);
        if (entity != null) {
            TenantAccountEntity tenantAccountEntity = JsonUtil.getJsonToBean(tenantAccountUpForm, TenantAccountEntity.class);
            if (!tenantAccountEntity.getAccount().equals(entity.getAccount())) {
                return ActionResult.fail("更新失败，账号名称不允许修改");
            }
            if (entity.getEnabledMark() == 1 && tenantAccountEntity.getEnabledMark() == 0) {
                UserProvider.logoutByUserId(id);
            }
            tenantAccountEntity.setPassword(entity.getPassword());
            tenantAccountService.update(id, tenantAccountEntity);
            return ActionResult.success("更新成功");
        } else {
            return ActionResult.fail("更新失败，数据不存在");
        }
    }

    /**
     * 修改密码
     *
     * @param id 主键
     * @param tenantAccountPasswordForm 租户模型
     * @return
     */
    @Operation(summary = "修改密码")
    @PutMapping("/ModifyPassword/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
            @Parameter(name = "tenantAccountPasswordForm", description = "租户模型",required = true),
    })
    public ActionResult modifyPassword(@PathVariable("id") String id, @RequestBody TenantAccountPasswordForm tenantAccountPasswordForm) {
        TenantAccountEntity entity;
        // 是否为修改密码
        if("0".equals(id)) {
            id = UserProvider.getLoginUserId();
            entity = tenantAccountService.getInfo(id);
            if (StringUtil.isEmpty(tenantAccountPasswordForm.getOdlUserPassword())) {
                return ActionResult.fail("旧密码不能为空");
            }
            if (Md5Util.getStringMd5(tenantAccountPasswordForm.getUserPassword()).equals(entity.getPassword())) {
                return ActionResult.fail("新密码不能与旧密码相同");
            }
        } else {
            entity = tenantAccountService.getInfo(id);
        }
        if (entity != null) {
            if (StringUtil.isNotEmpty(tenantAccountPasswordForm.getOdlUserPassword()) && !Md5Util.getStringMd5(tenantAccountPasswordForm.getOdlUserPassword()).equals(entity.getPassword())) {
                return ActionResult.fail("旧密码错误");
            }
            entity.setPassword(Md5Util.getStringMd5(tenantAccountPasswordForm.getUserPassword()));
            UserProvider.logoutByUserId(entity.getId());
            tenantAccountService.update(id, entity);
            return ActionResult.success("更新成功");
        } else {
            return ActionResult.fail("更新失败，数据不存在");
        }
    }

    /**
     * 删除
     *
     * @param id 主键
     * @return
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
    })
    public ActionResult delete(@PathVariable("id") String id) {
        TenantAccountEntity entity = tenantAccountService.getInfo(id);
        if (Objects.equals(1, entity.getIsAdministrator())) {
            return ActionResult.fail("无法删除管理员账户");
        }
        if (entity != null) {
            tenantAccountService.delete(entity);
            UserProvider.logoutByUserId(id);
        }
        return ActionResult.success("删除成功");
    }


}
