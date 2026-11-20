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
package com.kingcmaioa.base.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.strategy.SynThirdStrategy;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.model.synthird.PaginationSynThirdInfo;
import com.kingcmaioa.base.model.synthird.SynModel;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.model.SynThirdInfoVo;
import com.kingcmaioa.message.model.message.SynThirdInfoUpForm;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 第三方工具的公司-部门-用户同步表模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/4/25 9:30
 */
@Tag(name = "第三方信息同步", description = "SynThirdInfo")
@RestController
@RequestMapping("/api/system/SynThirdInfo")
@Slf4j
@RequiredArgsConstructor
public class SynThirdInfoController extends SuperController<SynThirdInfoService, SynThirdInfoEntity> {
    
    public static final String SOCIALS_CONFIG = "SocialsConfig";
    
    private final List<SynThirdStrategy> synThirdStrategyList;
    
    private final SynThirdInfoService synThirdInfoService;
    
    private final RedisUtil redisUtil;
    
    private final SysconfigService sysconfigService;
    
    /**
     * 获取同步表信息
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "获取同步表信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("sysConfig.parameter")
    @GetMapping("/{id}")
    public SynThirdInfoEntity getInfo(@PathVariable("id") String id) {
        return synThirdInfoService.getInfo(id);
    }
    
    /**
     * 获取指定类型的同步对象
     *
     * @param thirdType 1:企业微信 2:钉钉
     * @param dataType  1:公司 2:部门 3：用户
     * @param id        dataType对应的对象ID
     * @return ignore
     */
    @Operation(summary = "获取指定类型的同步对象")
    @GetMapping("/getInfoBySysObjId/{thirdType}/{dataType}/{id}")
    public SynThirdInfoEntity getInfoBySysObjId(@PathVariable("thirdType") String thirdType,
            @PathVariable("dataType") String dataType, @PathVariable("id") String id) {
        return synThirdInfoService.getInfoBySysObjId(thirdType, dataType, id);
    }
    
    /**
     * 更新同步表信息
     *
     * @param id                 主键
     * @param synThirdInfoUpForm 修改对象
     * @return ignore
     * @throws DataException ignore
     */
    @Operation(summary = "更新同步表信息")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "synThirdInfoUpForm", description = "同步模型", required = true)
    @SaCheckPermission("sysConfig.parameter")
    @PutMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid SynThirdInfoUpForm synThirdInfoUpForm) throws DataException {
        SynThirdInfoEntity entity = synThirdInfoService.getInfo(id);
        UserInfo userInfo = UserProvider.getUser();
        if (entity != null) {
            SynThirdInfoEntity entityUpd = JsonUtil.getJsonToBean(synThirdInfoUpForm, SynThirdInfoEntity.class);
            entityUpd.setCreatorUserId(entity.getCreatorUserId());
            entityUpd.setCreatorTime(entity.getCreatorTime());
            entityUpd.setLastModifyUserId(userInfo.getUserId());
            entityUpd.setLastModifyTime(DateUtil.getNowDate());
            synThirdInfoService.update(id, entityUpd);
            
            return ActionResult.success(MsgCode.SU004.get());
        } else {
            return ActionResult.fail(MsgCode.FA002.get());
        }
    }
    
    /**
     * 删除同步表信息
     *
     * @param id 主键
     * @return ignore
     */
    @Operation(summary = "删除同步表信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("sysConfig.parameter")
    @DeleteMapping("/{id}")
    @DSTransactional
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        SynThirdInfoEntity entity = synThirdInfoService.getInfo(id);
        if (entity != null) {
            synThirdInfoService.delete(entity);
        }
        return ActionResult.success(MsgCode.SU003.get());
    }
    
    /**
     * 获取第三方(如：企业微信、钉钉)的组织与用户同步统计信息
     *
     * @param thirdType 第三方类型(1:企业微信;2:钉钉)
     * @return ignore
     */
    @Operation(summary = "获取第三方(如：企业微信、钉钉)的组织与用户同步统计信息")
    @Parameter(name = "thirdType", description = "第三方类型(1:企业微信;2:钉钉)", required = true)
    @SaCheckPermission("sysConfig.parameter")
    @GetMapping("/getSynThirdTotal/{thirdType}")
    public ActionResult<List<SynThirdTotal>> getSynThirdTotal(@PathVariable("thirdType") String thirdType) {
        List<SynThirdTotal> synTotalList = new ArrayList<>();
        synTotalList.add(synThirdInfoService.getSynTotal(thirdType, SynThirdConsts.DATA_TYPE_ORG));
        synTotalList.add(synThirdInfoService.getSynTotal(thirdType, SynThirdConsts.DATA_TYPE_USER));
        return ActionResult.success(synTotalList);
    }
    
    /**
     * 获取第三方(如：企业微信、钉钉)的组织或用户同步统计信息
     *
     * @param thirdType 第三方类型(1:企业微信;2:钉钉)
     * @param dataType  数据类型(1:组织(公司与部门);2:用户)
     * @return ignore
     */
    @Operation(summary = "获取第三方(如：企业微信、钉钉)的组织或用户同步统计信息")
    @Parameter(name = "thirdType", description = "第三方类型(1:企业微信;2:钉钉)", required = true)
    @Parameter(name = "dataType", description = "数据类型(1:组织(公司与部门);2:用户)", required = true)
    @SaCheckPermission("sysConfig.parameter")
    @GetMapping("/getSynThirdTotal/{thirdType}/{dataType}")
    public SynThirdTotal getSynThirdTotal(@PathVariable("thirdType") String thirdType,
            @PathVariable("dataType") String dataType) {
        return synThirdInfoService.getSynTotal(thirdType, dataType);
    }
    
    @Operation(summary = "同步成功或失败数")
    @SaCheckPermission("sysConfig.parameter")
    @GetMapping("/getHandleNum")
    public ActionResult<PageListVO<SynThirdInfoVo>> getHandleNum(PaginationSynThirdInfo pagination) {
        List<SynThirdInfoVo> synThirdInfoList = synThirdInfoService.getListJoin(pagination);
        synThirdInfoList = synThirdInfoList.stream()
                .filter(t -> t.getLastModifyTime() != null)
                .collect(Collectors.toList());
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(synThirdInfoList, paginationVO);
    }
    
    private boolean saveConfig(String departmentId, String department, String departmentKey) {
        if (StringUtil.isNotEmpty(departmentId) && !departmentId.equals(department)) {
            LambdaQueryWrapper<SysConfigEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(SysConfigEntity::getCategory, SOCIALS_CONFIG);
            wrapper.eq(SysConfigEntity::getFkey, departmentKey);
            List<SysConfigEntity> list = sysconfigService.list(wrapper);
            if (CollUtil.isEmpty(list)) {
                SysConfigEntity sysConfigEntity = new SysConfigEntity();
                sysConfigEntity.setCategory(SOCIALS_CONFIG);
                sysConfigEntity.setFkey(departmentKey);
                sysConfigEntity.setValue(departmentId);
                sysconfigService.save(sysConfigEntity);
                
            } else {
                SysConfigEntity configEntity = list.get(0);
                configEntity.setValue(departmentId);
                sysconfigService.updateById(configEntity);
            }
            
            String cacheKey = CacheKeyUtil.getSocialsConfig();
            redisUtil.del(cacheKey);
            return true;
        }
        return false;
    }
    
    @Operation(summary = "解除同步")
    @SaCheckPermission(value = {"sysConfig.parameter", "integrationCenter.dingTalk"}, mode = SaMode.OR)
    @GetMapping("/clearAllSyn")
    @DSTransactional
    public ActionResult<Object> clearAllSyn(String type) {
        synThirdInfoService.clearAllSyn(Integer.valueOf(type));
        return ActionResult.success(MsgCode.SU005.get());
    }
    
    /**
     * 本地所有组织信息(包含公司和部门)同步到飞书
     *
     * @return ignore
     */
    @Operation(summary = "同步总接口")
    @PostMapping
    public ActionResult<Object> thirdToNationOrg(@RequestBody SynModel model) {
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        return synThirdStrategyList.stream()
                .filter(t -> t.verificate(model.getDataType(), model.getThirdType(), model.getType()))
                .collect(Collectors.toList())
                .get(0)
                .execute(socialsConfig, model);
        
    }
    
}
