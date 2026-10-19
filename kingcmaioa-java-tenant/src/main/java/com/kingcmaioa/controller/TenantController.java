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

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.kingcmaioa.annotation.SaCheckSame;
import com.kingcmaioa.config.EnvironmentConfig;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.entity.TenantAuthorizeEntity;
import com.kingcmaioa.entity.TenantEntity;
import com.kingcmaioa.entity.TenantLinkEntity;
import com.kingcmaioa.entity.TenantSocialsEntity;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.model.Socials.SocialsForm;
import com.kingcmaioa.model.Socials.TenantSocialsVo;
import com.kingcmaioa.model.*;
import com.kingcmaioa.model.TenantLinkModel;
import com.kingcmaioa.model.TenantVO;
import com.kingcmaioa.model.authorize.AuthorizeModel;
import com.kingcmaioa.model.login.TenantInfo;
import com.kingcmaioa.model.tenant.*;
import com.kingcmaioa.service.*;
import com.kingcmaioa.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
@Slf4j
@RestController
@Tag(name = "租户", description = "tenant")
@RequestMapping("/api/tenant")
public class TenantController extends SuperController<TenantService, TenantEntity> {

    @Autowired
    private TenantService tenantService;
    @Autowired
    private TenantLogService tenantLogService;
    @Autowired
    private TenantLinkService tenantLinkService;
    @Autowired
    private DataSourceUtil dataSourceUtil;
    @Autowired
    private TenantSocialsService socialsService;
    @Autowired
    private EnvironmentConfig environmentConfig;
    @Autowired
    private TenantAuthorizeService tenantAuthorizeService;

    /**
     * 获取租户
     *
     * @param tenantPage 分页模型
     * @return ignore
     */
    @Operation(summary = "获取租户")
    @GetMapping
    public ActionResult<PageListVO<TenantListVO>> list(PaginationTenant tenantPage) {
        List<TenantEntity> tenantList = tenantService.getList(tenantPage);
        List<TenantListVO> list = JsonUtil.getJsonToList(tenantList, TenantListVO.class);
        PageListVO<TenantListVO> vo = new PageListVO<>();
        PaginationVO pageModel = JsonUtil.getJsonToBean(tenantPage, PaginationVO.class);
        list.forEach(t-> t.setDomainName(environmentConfig.getDomain(t.getEnCode())));
        vo.setList(list);
        vo.setPagination(pageModel);
        return ActionResult.success(vo);
    }

    /**
     * 获取租户数据库
     *
     * @param encode 租户号
     * @return ignore
     */
    @SaCheckSame
    @Operation(summary = "获取租户数据库")
    @GetMapping("/DbName/{encode}")
    @Parameters({
            @Parameter(name = "encode", description = "租户号",required = true),
    })
    public ActionResult<OfficialTenantVO> dbContent(@PathVariable("encode") String encode) {
        TenantEntity entity = tenantService.getInfoByEnCode(encode, null);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        Date nowData = new Date();
        if (nowData.getTime() > entity.getEndTime().getTime()) {
            return ActionResult.fail("当前租户已超过有效时间");
        }
        if (nowData.getTime() < entity.getStartTime().getTime()) {
            return ActionResult.fail("当前租户未到设置有效时间");
        }
        if (ObjectUtil.equal(entity.getEnabledMark(), 0)) {
            return ActionResult.fail("当前租户已被禁用");
        }
        tenantLogService.logAsync(entity.getId(), entity.getEnCode());
        TenantVO vo = new TenantVO();
        vo.setDbName(entity.getDbName());
        vo.setJava(vo.getDbName());
        vo.setType(entity.getType());
        vo.setAccountNum(entity.getAccountNum());
        // 得到数据源连接
        List<TenantLinkEntity> list = tenantLinkService.queryList(entity.getId());
        List<TenantLinkModel> jsonToList = JsonUtil.getJsonToList(list, TenantLinkModel.class);
        if (jsonToList != null && jsonToList.size() > 0) {
            jsonToList.forEach(t -> {
                t.setDbType(entity.getDbType());
            });
        }
        vo.setLinkList(jsonToList);
        OfficialTenantVO officialTenantVO = new OfficialTenantVO().setDb_names(vo);
        return ActionResult.success(officialTenantVO);
    }


    /**
     * 获取租户信息
     *
     * @param encode 租户号
     * @return ignore
     */
    @Operation(summary = "获取租户数据库")
    @GetMapping("/DbName/GetTenantInfo/{encode}")
    @Parameters({
            @Parameter(name = "encode", description = "租户号",required = true),
    })
    public TenantInfo getTenantInfo(@PathVariable("encode") String encode) {
        TenantEntity entity = tenantService.getInfoByEnCode(encode, null);
        if (entity == null) return null;
        String unitInfoJson = entity.getUnitInfoJson();
        String userInfoJson = entity.getUserInfoJson();
        UserInfoJsonModel userInfoJsonModel = JsonUtil.getJsonToBean(userInfoJson, UserInfoJsonModel.class);
        UnitInfoJsonModel unitInfoJsonModel = JsonUtil.getJsonToBean(unitInfoJson, UnitInfoJsonModel.class);
        TenantInfo vo = new TenantInfo();
        vo.setEnCode(entity.getEnCode());
        vo.setCompanyName(unitInfoJsonModel.getUnitShortName());
        vo.setUserName(userInfoJsonModel.getContacts());
        vo.setMobile(userInfoJsonModel.getContactPhone());
        vo.setValidTime(DateUtil.daFormatHHMMSS(entity.getStartTime().getTime()) + " 至 " + DateUtil.daFormatHHMMSS(entity.getEndTime().getTime()));
        vo.setEnabledMark(entity.getEnabledMark());
        vo.setDescription(unitInfoJsonModel.getUnitDescription());
        vo.setMemberNum(entity.getAccountNum().intValue());
//        TenantInfoModel vo = new TenantInfoModel()
//                .setTenantId(encode)
//                .setTenantName(entity.getFullName())
//                .setDomain(environmentConfig.getDomain(entity.getEnCode()))
//                .setValidTime(DateUtil.daFormatHHMMSS(entity.getStartTime().getTime()) + " 至 " + DateUtil.daFormatHHMMSS(entity.getEndTime().getTime()))
//                .setUnitInfoJson(unitInfoJsonModel)
//                .setUserInfoJson(userInfoJsonModel);
        return vo;
    }

    /**
     * 信息
     *
     * @param id 主键
     */
    @Operation(summary = "信息")
    @GetMapping("/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
    })
    public ActionResult<TenantInfoVO> info(@PathVariable("id") String id) {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) return ActionResult.fail("租户不存在");
        String unitInfoJson = entity.getUnitInfoJson();
        String userInfoJson = entity.getUserInfoJson();
        entity.setUserInfoJson(null);
        entity.setUnitInfoJson(null);
        TenantInfoVO vo = JsonUtil.getJsonToBean(entity, TenantInfoVO.class);
        UserInfoJsonModel userInfoJsonModel = JsonUtil.getJsonToBean(userInfoJson, UserInfoJsonModel.class);
        UnitInfoJsonModel unitInfoJsonModel = JsonUtil.getJsonToBean(unitInfoJson, UnitInfoJsonModel.class);
        vo.setUnitInfoJson(unitInfoJsonModel);
        vo.setUserInfoJson(userInfoJsonModel);
        vo.setDomainName(environmentConfig.getDomain(entity.getEnCode()));
        // 获取租户数据源连接
        List<TenantLinkEntity> list = tenantLinkService.queryList(id);
        List<TenantLinkModel> jsonToList = JsonUtil.getJsonToList(list, TenantLinkModel.class);
        vo.setLinkList(jsonToList);
        return ActionResult.success(vo);
    }

    /**
     * 获取dbType
     *
     * @param list
     * @return
     */
    private String getDbType(List<TenantLinkEntity> list) {
        if (list.size() > 0) {
            return list.get(0).getDbType();
        }
        return null;
    }

    /**
     * 删除
     *
     * @param id     主键
     * @param deForm 租户模型
     * @return ignore
     */
    @Operation(summary = "删除")
    @DeleteMapping("/{id}")
    @Parameters({
            @Parameter(name = "deForm", description = "租户模型", required = true),
            @Parameter(name = "id", description = "主键", required = true),
    })
    public ActionResult delete(@PathVariable("id") String id, @RequestBody TenantDeForm deForm) {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity != null) {
            // 删除租户数据源连接
            tenantLinkService.deleteByTenantId(id);
            tenantService.delete(entity);
            try (HttpResponse execute = HttpRequest.get(environmentConfig.getMainDomain() + "permission/Users/Tenant/RemoveOnlineByTenantId?tenantId=" + entity.getEnCode())
                    .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken())
                    .execute()) {
            } catch (Exception e) {
                log.error(environmentConfig.getMainDomain() + "permission/Users/Tenant/RemoveOnlineByTenantId?tenantId=" + entity.getEnCode() + "移除租户账号在线用户失败");
            }
//            // 删除相关数据
//            if (entity.getType() == 1) {
//                tenantService.deleteColumnData(entity, deForm);
//            } else {
//                tenantService.delete(entity, deForm);
//            }
        }
        return ActionResult.success("删除成功");
    }

    /**
     * 新增
     *
     * @param tenantCrForm 租户模型
     * @return ignore
     */
    @Operation(summary = "新增")
    @PostMapping
    @Parameters({
            @Parameter(name = "tenantCrForm", description = "租户模型", required = true),
    })
    public ActionResult create(@Validated @RequestBody TenantCrForm tenantCrForm) {
        //租户号强制转小写 多租户二级域名无法识别大写
        tenantCrForm.setEnCode(tenantCrForm.getEnCode());
        if (tenantService.getInfoByEnCode(tenantCrForm.getEnCode(), null) != null) {
            return ActionResult.fail("租户号不能重复");
        }
        if (tenantService.getInfoByFullName(tenantCrForm.getFullName(), null) != null) {
            return ActionResult.fail("租户名称不能重复");
        }
        TenantEntity entity = JsonUtil.getJsonToBean(tenantCrForm, TenantEntity.class);
        // 定义变量验证是否成功
        boolean flag = true;
        // 数据配置不为空，绑定数据连接即可
        if (tenantCrForm.getType() == 2) {
            long count = tenantCrForm.getLinkList().stream().filter(t -> "0".equals(String.valueOf(t.getConfigType()))).count();
            if (count < 1) {
                return ActionResult.fail("连接配置未配置【主数据库】");
            }
            for (TenantLinkModel model : tenantCrForm.getLinkList()) {
                // 验证是否能连接上
                boolean testConnection = GetDbStrategies.getDbStrategies(entity.getDbType()).testConnection(model);
                if (!testConnection) {
                    return ActionResult.fail("数据库连接失败");
                }
            }
        } else {
            // 如果需要创库
            String dbName = "kingcmaioa_tenant_" + CreateDataUtil.getStringRandom(12);
            if (DbBase.POSTGRE_SQL.equals(dataSourceUtil.getDbType())) {
                dbName = dbName.toLowerCase();
            }else if (DbBase.ORACLE.equals(dataSourceUtil.getDbType()) || DbBase.DM.equals(dataSourceUtil.getDbType())) {
                dbName = dbName.toUpperCase();
            }
            log.info("当前正在创建库：" + dbName);
            entity.setDbName(dbName);
            if (entity.getType() == 1) {
                flag = tenantService.createColumnDb(dbName, tenantCrForm.getEnCode());
            } else {
                flag = tenantService.createDb(dbName, tenantCrForm.getEnCode(), entity::setDbName);
            }
        }
        if (flag) {
            tenantService.create(entity, tenantCrForm.getLinkList());
            return ActionResult.success("新建成功");
        }
        return ActionResult.fail("新建失败");
    }

    /**
     * 更新
     *
     * @param id               主键
     * @param tenantUpForm 租户模型
     * @return ignore
     */
    @Operation(summary = "更新")
    @PutMapping("/{id}")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
            @Parameter(name = "tenantUpForm", description = "租户模型", required = true),
    })
    public ActionResult update(@PathVariable("id") String id, @Validated @RequestBody TenantUpForm tenantUpForm) {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null || entity.getType() == null || (!entity.getType().equals(tenantUpForm.getType()))) {
            return ActionResult.fail("数据模式不能更改");
        }
        if (tenantService.getInfoByEnCode(tenantUpForm.getEnCode(), id) != null) {
            return ActionResult.fail("租户号不能重复");
        }
        if (tenantService.getInfoByFullName(tenantUpForm.getFullName(), id) != null) {
            return ActionResult.fail("租户名称不能重复");
        }
        // 账号额度
        if (!ObjectUtil.equal(entity.getAccountNum(), tenantUpForm.getType())) {
            com.kingcmaioa.model.tenant.TenantVO cacheTenantInfo = TenantDataSourceUtil.getCacheTenantInfo(entity.getEnCode());
            if (cacheTenantInfo != null) {
                cacheTenantInfo.setAccountNum(tenantUpForm.getAccountNum());
                TenantDataSourceUtil.setCacheTenantInfo(entity.getEnCode(), cacheTenantInfo);
            }
        }
        entity = JsonUtil.getJsonToBean(tenantUpForm, TenantEntity.class);
        entity.setDbName(entity.getDbName());
        // 判断是否使用系统默认的多租户
        if (tenantUpForm.getType() == 2) {
            long count = tenantUpForm.getLinkList().stream().filter(t -> "0".equals(String.valueOf(t.getConfigType()))).count();
            if (count < 1) {
                return ActionResult.fail("连接配置未配置【主数据库】");
            }
            // 判断是否需要创建数据源连接
            List<TenantLinkModel> linkList = tenantUpForm.getLinkList();
            if (linkList != null && linkList.size() > 0) {
                for (TenantLinkModel model : linkList) {
                    // 验证是否能连接上
                    boolean testConnection = GetDbStrategies.getDbStrategies(entity.getDbType()).testConnection(model);
                    if (!testConnection) {
                        return ActionResult.fail("数据库连接失败");
                    }
                }
            }
        }
        tenantService.update(id, entity, tenantUpForm.getLinkList());
        return ActionResult.success("更新成功");
    }

    // -----------------用户管理-----------------
    /**
     * 修改管理员密码
     *
     * @param id id
     * @param reSetPasswordForm 重置密码模型
     * @return ignore
     */
    @Operation(summary = "修改管理员密码")
    @PostMapping("/{id}/ResetPassword")
    @Parameters({
            @Parameter(name = "reSetPasswordForm", description = "重置密码模型", required = true),
    })
    public ActionResult resetPassword(@PathVariable("id") String id, @Validated @RequestBody TenantReSetPasswordForm reSetPasswordForm) throws Exception {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        reSetPasswordForm.setTenantId(entity.getEnCode());
        try (HttpResponse execute = HttpRequest.put(environmentConfig.getMainDomain() + "permission/Users/Tenant/ResetPassword")
                .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken())
                .body(JsonUtil.getObjectToString(reSetPasswordForm)).execute()) {
            String body = execute.body();
            return JsonUtil.getJsonToBean(body, ActionResult.class);
        } catch (Exception e) {
            log.error(environmentConfig.getMainDomain() + "permission/Users/Tenant/ResetPassword" + "修改管理员密码失败");
            throw new Exception();
        }
    }

    /**
     * 获取用户详情
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "获取用户详情")
    @GetMapping("/{id}/AdminInfo")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true)
    })
    public ActionResult<AdminInfoVO> adminInfo(@PathVariable("id") String id) throws Exception {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        try (HttpResponse execute = HttpRequest.get(environmentConfig.getMainDomain() + "permission/Users/Tenant/AdminInfo?tenantId=" + entity.getEnCode())
                     .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken()).execute()) {
            String body = execute.body();
            if (StringUtil.isEmpty(body)) {
                return ActionResult.fail("操作失败,用户不存在");
            }
            return ActionResult.success(JsonUtil.getJsonToBean(body, AdminInfoVO.class));
        } catch (Exception e) {
            log.error(environmentConfig.getMainDomain() + "permission/Users/Tenant/AdminInfo?tenantId=" + entity.getEnCode() + "获取用户详情失败");
            throw new Exception();
        }
    }

    /**
     * 修改管理员信息
     *
     * @param id 主键
     * @param adminInfoVO 模型
     * @return ignore
     */
    @Operation(summary = "修改管理员信息")
    @PostMapping("/{id}/UpdateAdminInfo")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
            @Parameter(name = "adminInfoVO", description = "模型", required = true)
    })
    public ActionResult updateAdminInfo(@PathVariable("id") String id, @RequestBody AdminInfoVO adminInfoVO) throws Exception {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        adminInfoVO.setTenantId(entity.getEnCode());
        try (HttpResponse execute = HttpRequest.put(environmentConfig.getMainDomain() + "permission/Users/Tenant/UpdateAdminInfo")
                    .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken())
                    .body(JsonUtil.getObjectToString(adminInfoVO))
                    .execute()) {
            String body = execute.body();
            return JsonUtil.getJsonToBean(body, ActionResult.class);
        } catch (Exception e) {
            log.error(environmentConfig.getMainDomain() + "permission/Users/Tenant/UpdateAdminInfo" + "修改管理员信息失败");
            throw new Exception();
        }
    }

    // --------------菜单--------------
    /**
     * 获取菜单
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "获取菜单")
    @GetMapping("/{id}/Menu")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true)
    })
    public ActionResult menu(@PathVariable("id") String id) throws Exception {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        List<TenantAuthorizeEntity> list = tenantAuthorizeService.getList(entity.getEnCode());
        List<String> urlAddressList = list.stream().map(TenantAuthorizeEntity::getUrlAddress).collect(Collectors.toList());
        List<String> ids = list.stream().map(TenantAuthorizeEntity::getModuleId).collect(Collectors.toList());
        TenantMenuModel tenantMenuModel = new TenantMenuModel(entity.getEnCode(), ids, urlAddressList);
        try(HttpResponse execute = HttpRequest.post(environmentConfig.getMainDomain() + "system/Menu/Tenant/Menu")
                    .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken())
                    .body(JsonUtil.getObjectToString(tenantMenuModel)).execute()) {
            TenantMenuVO vo = JsonUtil.getJsonToBean(execute.body(), TenantMenuVO.class);
            return ActionResult.success(vo);
        } catch (Exception e) {
            log.error(environmentConfig.getMainDomain() + "system/Menu/Tenant/Menu?tenantId=" + entity.getEnCode() + "获取菜单失败");
            throw new Exception();
        }
    }

    /**
     * 保存菜单
     *
     * @param id 主键
     * @param authorizeModel 模型
     * @return ignore
     */
    @Operation(summary = "保存菜单")
    @PostMapping("/{id}/SaveMenu")
    @Parameters({
            @Parameter(name = "id", description = "主键", required = true),
            @Parameter(name = "authorizeModel", description = "模型", required = true),
    })
    public ActionResult saveMenu(@PathVariable("id") String id, @RequestBody AuthorizeModel authorizeModel) throws Exception {
        TenantEntity entity = tenantService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail("租户不存在");
        }
        List<String> ids = authorizeModel.getIds();
        List<String> all = authorizeModel.getAll();
        TenantMenuModel tenantMenuModel = new TenantMenuModel(entity.getEnCode(), null, new ArrayList<>());
        try(HttpResponse execute = HttpRequest.post(environmentConfig.getMainDomain() + "system/Menu/Tenant/MenuByIds")
                .header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken())
                .body(JsonUtil.getObjectToString(tenantMenuModel)).execute()) {
            Map<String, Object> moduleIdsAndUrlAddress = JsonUtil.stringToMap(execute.body());
            List<String> urlAddress = new ArrayList<>();
            ids.forEach(t -> {
                if (moduleIdsAndUrlAddress.get(t) != null) {
                    urlAddress.add(moduleIdsAndUrlAddress.get(t).toString());
                }
            });
            // 里面有此地址
            List<String> containsUrlAddress = tenantAuthorizeService.getList(entity.getId(), urlAddress);
            List<String> collect = all.stream().filter(t -> !ids.contains(t)).collect(Collectors.toList());
            tenantAuthorizeService.save(id, collect, moduleIdsAndUrlAddress, containsUrlAddress);
            List<String> blackUrls = moduleIdsAndUrlAddress.entrySet().stream().filter(e -> e.getValue() != null && collect.contains(e.getKey()) && !containsUrlAddress.contains(e.getValue())).map(e -> e.getValue().toString()).distinct().collect(Collectors.toList());
            TenantDataSourceUtil.setCacheModuleAuthorize(entity.getEnCode(), new TenantAuthorizeModel(collect, blackUrls));
            return ActionResult.success(MsgCode.SU004.get());
        } catch (Exception e) {
            log.error(environmentConfig.getMainDomain() + "system/Menu/Tenant/MenuByIds获取菜单失败");
            throw new Exception();
        }
    }


    //以下第三方登录相关接口

    /**
     * 用户添加租户第三方绑定
     *
     * @param socialsForm 租户模型
     * @return ignore
     */
    @Operation(summary = "用户添加租户第三方绑定")
    @PostMapping("/DbName/socials")
    @Parameters({
            @Parameter(name = "socialsForm", description = "租户模型", required = true),
    })
    public ActionResult socials(@Validated @RequestBody SocialsForm socialsForm) {
        TenantSocialsEntity entity = new TenantSocialsEntity();
        BeanUtils.copyProperties(socialsForm, entity);
        entity.setCreatorTime(new Date());
        boolean save = socialsService.save(entity);
        if (save) {
            return ActionResult.success("绑定成功！");
        }
        return ActionResult.fail("绑定失败！");
    }

    /**
     * 解除用户租户第三方绑定
     *
     * @param userId      用户
     * @param tenantId    租户
     * @param socialsType 类型
     * @return ignore
     */
    @Operation(summary = "解除用户租户第三方绑定")
    @DeleteMapping("/DbName/socials")
    public ActionResult socialsDelete(@RequestParam("userId") String userId, @RequestParam("tenantId") String tenantId, @RequestParam("socialsType") String socialsType) {
        List<TenantSocialsEntity> list = socialsService.getByUserIdAndTenantIdAndType(userId, tenantId, socialsType);
        if (CollectionUtils.isNotEmpty(list)) {
            list.stream().forEach(item -> {
                socialsService.removeById(item.getId());
            });
        }
        return ActionResult.success("解绑成功！");
    }

    /**
     * 第三方账号查询绑定租户账号
     *
     * @param socialsId 编码
     * @return ignore
     */
    @Operation(summary = "第三方账号查询绑定租户账号")
    @GetMapping("/DbName/socials/list")
    public ActionResult<List<TenantSocialsVo>> socialsGetList(@RequestParam("socialsId") String socialsId) {
        List<TenantSocialsEntity> list = socialsService.getBySocialsId(socialsId);
        List<TenantSocialsVo> jsonToList = JsonUtil.getJsonToList(list, TenantSocialsVo.class);
        jsonToList.stream().forEach(item -> {
            TenantEntity info = tenantService.getInfoByEnCode(item.getTenantId(), null);
            //租户信息不存在删除绑定信息
            if (info == null) {
                socialsService.removeById(item.getId());
                return;
            }
            //租户存在绑定租户名称
            item.setTenantName(info.getFullName());
        });
        return ActionResult.success(jsonToList);
    }

    /**
     * 测试连接
     *
     * @return
     */
    @PostMapping("/Actions/Test")
    public ActionResult test(@RequestBody TenantLinkTestModel tenantLinkTestModel) {
        if (GetDbStrategies.getDbStrategies(tenantLinkTestModel.getDbType()).testConnection(tenantLinkTestModel)) {
            return ActionResult.success("数据库连接成功");
        }
        return ActionResult.fail("数据库连接失败");
    }

}
