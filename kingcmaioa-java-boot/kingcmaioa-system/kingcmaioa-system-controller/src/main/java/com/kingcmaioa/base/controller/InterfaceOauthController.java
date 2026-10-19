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
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataInterfaceEntity;
import com.kingcmaioa.base.entity.DataInterfaceLogEntity;
import com.kingcmaioa.base.entity.DataInterfaceUserEntity;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.InterfaceOauthEntity;
import com.kingcmaioa.base.model.datainterface.DataInterfaceVo;
import com.kingcmaioa.base.model.dataset.DataSetTree;
import com.kingcmaioa.base.model.dataset.DataSetTreeVo;
import com.kingcmaioa.base.model.interfaceoauth.IdentDataInterfaceLogVO;
import com.kingcmaioa.base.model.interfaceoauth.IdentItfPram;
import com.kingcmaioa.base.model.interfaceoauth.InterfaceIdentListVo;
import com.kingcmaioa.base.model.interfaceoauth.InterfaceIdentVo;
import com.kingcmaioa.base.model.interfaceoauth.InterfaceUserForm;
import com.kingcmaioa.base.model.interfaceoauth.OauthCodeModel;
import com.kingcmaioa.base.model.interfaceoauth.PaginationIntrfaceLog;
import com.kingcmaioa.base.model.interfaceoauth.PaginationOauth;
import com.kingcmaioa.base.service.DataInterfaceLogService;
import com.kingcmaioa.base.service.DataInterfaceService;
import com.kingcmaioa.base.service.DataInterfaceUserService;
import com.kingcmaioa.base.service.DataSetService;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.InterfaceOauthService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.enums.DictionaryDataEnum;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.TreeDotUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * openApi 控制器
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/8
 */
@Tag(name = "接口认证", description = "interfaceoauth")
@RestController
@RequestMapping(value = "/api/system/InterfaceOauth")
@RequiredArgsConstructor
public class InterfaceOauthController extends SuperController<InterfaceOauthService, InterfaceOauthEntity> {
    
    private final DataSetService dataSetService;
    
    private final DataInterfaceService dataInterfaceService;
    
    private final DataInterfaceLogService dataInterfaceLogService;
    
    private final InterfaceOauthService interfaceOauthService;
    
    private final UserService userService;
    
    private final DataInterfaceUserService dataInterfaceUserService;
    
    private final DictionaryDataService dictionaryDataService;
    
    //#region +++++普通增删改查+++++
    @Operation(summary = "获取接口认证列表(分页)")
    @SaCheckPermission("integrationCenter.openApi")
    @GetMapping
    public ActionResult<PageListVO<InterfaceIdentListVo>> getList(PaginationOauth pagination) {
        List<InterfaceOauthEntity> data = interfaceOauthService.getList(pagination);
        
        Map<String, String> userMap = userService.getUserName(
                        data.stream().map(InterfaceOauthEntity::getCreatorUserId).collect(Collectors.toList()))
                .stream()
                .collect(Collectors.toMap(UserEntity::getId, user -> user.getRealName() + "/" + user.getAccount()));
        List<InterfaceIdentListVo> jsonToList = JsonUtil.getJsonToList(data, InterfaceIdentListVo.class);
        jsonToList.forEach(item -> {
            if (StringUtil.isNotEmpty(UserProvider.getUser().getTenantId())) {
                item.setTenantId(UserProvider.getUser().getTenantId());
            }
            item.setCreatorUser(userMap.get(item.getCreatorUserId()));
        });
        PaginationVO paginationVO = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(jsonToList, paginationVO);
    }
    
    @Operation(summary = "创建接口认证")
    @Parameter(name = "interfaceIdentForm", description = "添加接口认证模型", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid InterfaceIdentVo form) {
        InterfaceOauthEntity entity = JsonUtil.getJsonToBean(form, InterfaceOauthEntity.class);
        if (interfaceOauthService.isExistByAppName(entity.getAppName(), entity.getId())) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        interfaceOauthService.create(entity);
        List<String> userList = form.getUserList();
        dataInterfaceUserService.saveUserList(new InterfaceUserForm(entity.getId(), userList));
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    @Operation(summary = "修改接口认证")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @PutMapping("/{id}")
    public ActionResult<InterfaceIdentVo> update(@PathVariable("id") String id, @RequestBody InterfaceIdentVo form) {
        InterfaceOauthEntity entity = JsonUtil.getJsonToBean(form, InterfaceOauthEntity.class);
        if (interfaceOauthService.isExistByAppName(entity.getAppName(), entity.getId())) {
            return ActionResult.fail(MsgCode.EXIST001.get());
        }
        boolean flag = interfaceOauthService.update(entity, id);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        List<String> userList = form.getUserList();
        dataInterfaceUserService.saveUserList(new InterfaceUserForm(entity.getId(), userList));
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    @Operation(summary = "删除接口")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable String id) {
        InterfaceOauthEntity entity = interfaceOauthService.getInfo(id);
        if (entity != null) {
            interfaceOauthService.delete(entity);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
    @Operation(summary = "设计详情")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @GetMapping("/{id}")
    public ActionResult<InterfaceIdentVo> getInfo(@PathVariable("id") String id) {
        InterfaceOauthEntity entity = interfaceOauthService.getInfo(id);
        InterfaceIdentVo vo = JsonUtil.getJsonToBean(entity, InterfaceIdentVo.class);
        // 获取接口列表
        vo.setList(getItfList(vo.getAppId(), vo.getDataInterfaceIds()));
        
        // 添加授权用户信息
        List<DataInterfaceUserEntity> select = dataInterfaceUserService.select(id);
        vo.setUserList(select.stream().map(DataInterfaceUserEntity::getUserId).collect(Collectors.toList()));
        
        // 创建用户名
        UserEntity info = userService.getInfo(vo.getCreatorUserId());
        if (info != null) {
            vo.setCreatorUser(info.getRealName() + "/" + info.getAccount());
        }
        return ActionResult.success(MsgCode.SU019.get(), vo);
    }
    
    // 获取接口信息列表
    private List<DataInterfaceVo> getItfList(String appId, String dataInterfaceIds) {
        List<DataInterfaceVo> listDataInterfaceVo = new ArrayList<>();
        if (StringUtils.isNotEmpty(dataInterfaceIds)) {
            List<String> itfIds = Arrays.asList(dataInterfaceIds.split(","));
            List<DataSetEntity> setList = dataSetService.getList(itfIds);
            List<String> setIds = setList.stream().map(DataSetEntity::getId).collect(Collectors.toList());
            List<DataInterfaceEntity> itfList = dataInterfaceService.getList(itfIds);
            List<String> iftIds = itfList.stream().map(DataInterfaceEntity::getId).collect(Collectors.toList());
            for (String itfId : itfIds) {
                DataInterfaceVo dataInterfaceVo = null;
                OauthCodeModel oauthCodeModel = new OauthCodeModel();
                oauthCodeModel.setId(itfId);
                oauthCodeModel.setTenantId(UserProvider.getUser().getTenantId());
                if (setIds.contains(itfId)) {
                    DataSetEntity entity1 = setList.stream()
                            .filter(t -> itfId.equals(t.getId()))
                            .findFirst()
                            .orElse(null);
                    if (entity1 != null) {
                        dataInterfaceVo = JsonUtil.getJsonToBean(entity1, DataInterfaceVo.class);
                        dataInterfaceVo.setInterfaceType(0);
                    }
                }
                if (iftIds.contains(itfId)) {
                    DataInterfaceEntity entity1 = itfList.stream()
                            .filter(t -> itfId.equals(t.getId()))
                            .findFirst()
                            .orElse(null);
                    if (entity1 != null) {
                        dataInterfaceVo = JsonUtil.getJsonToBean(entity1, DataInterfaceVo.class);
                        dataInterfaceVo.setInterfaceType(1);
                    }
                }
                
                if (dataInterfaceVo != null) {
                    oauthCodeModel.setType(dataInterfaceVo.getInterfaceType());
                    String encryption = DesUtil.aesOrDecode(JsonUtil.getObjectToString(oauthCodeModel), true, true);
                    dataInterfaceVo.setInterfaceUrl("/api/system/openapi/" + appId + "/" + encryption);
                    listDataInterfaceVo.add(dataInterfaceVo);
                }
            }
        }
        return listDataInterfaceVo;
    }
    //#endregion
    
    @Operation(summary = "获取开放路径(appId)")
    @SaCheckPermission("integrationCenter.openApi")
    @GetMapping("/getAppId")
    public ActionResult<String> getAppId() {
        return ActionResult.success(MsgCode.SU019.get(), UUID.randomUUID().toString());
    }
    
    @Operation(summary = "已选接口回显")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @PostMapping("/getInterfaceList")
    public ActionResult<List<DataInterfaceVo>> getInterfaceList(@RequestBody IdentItfPram form) {
        return ActionResult.success(getItfList(form.getAppId(), form.getDataInterfaceIds()));
    }
    
    @Operation(summary = "获取日志列表")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("integrationCenter.openApi")
    @GetMapping("/dataInterfaceLog/{id}")
    public ActionResult<PageListVO<IdentDataInterfaceLogVO>> dataInterfaceLog(@PathVariable("id") String id,
            PaginationIntrfaceLog paginationIntrfaceLog) {
        InterfaceOauthEntity entity = interfaceOauthService.getInfo(id);
        if (entity == null) {
            return ActionResult.fail(MsgCode.FA001.get());
        }
        List<DataInterfaceLogEntity> list = dataInterfaceLogService.getList(entity.getAppId(), paginationIntrfaceLog);
        List<IdentDataInterfaceLogVO> voList = JsonUtil.getJsonToList(list, IdentDataInterfaceLogVO.class);
        PaginationVO vo = JsonUtil.getJsonToBean(paginationIntrfaceLog, PaginationVO.class);
        return ActionResult.page(voList, vo);
    }
    
    @Operation(summary = "接口弹窗选择（含数据集和数据服务）")
    @SaCheckPermission("integrationCenter.openApi")
    @GetMapping("/interfaceSelector")
    public ActionResult<ListVO<DataSetTreeVo>> interfaceSelector() {
        
        List<DictionaryDataEntity> byTypeCodeEnable = dictionaryDataService.getByTypeCodeEnable(
                DictionaryDataEnum.SYSTEM_DATAINTERFACE.getDictionaryTypeId());
        List<DataSetTree> jsonToList = JsonUtil.getJsonToList(byTypeCodeEnable, DataSetTree.class);
        String setId = "set";
        String setItf = "itf";
        List<DataSetTree> list = new ArrayList<>();
        list.add(new DataSetTree(setId, "数据集", 0, "-1", 0));
        list.add(new DataSetTree(setItf, "数据服务", 0, "-1", 1));
        list.addAll(jsonToList.stream()
                .map(t -> new DataSetTree(setId + t.getId(), t.getFullName(), 0,
                        "0".equals(t.getParentId()) ? setId : setId + t.getParentId(), 0))
                .collect(Collectors.toList()));
        list.addAll(jsonToList.stream()
                .map(t -> new DataSetTree(setItf + t.getId(), t.getFullName(), 0,
                        "0".equals(t.getParentId()) ? setItf : setItf + t.getParentId(), 1))
                .collect(Collectors.toList()));
        
        dataSetService.getList(true)
                .forEach(t -> list.add(new DataSetTree(t.getId(), t.getFullName(), 1, setId + t.getCategory(), 0)));
        dataInterfaceService.getList(true)
                .forEach(t -> list.add(new DataSetTree(t.getId(), t.getFullName(), 1, setItf + t.getCategory(), 1)));
        
        List<SumTree<DataSetTree>> sumTrees = TreeDotUtils.convertListToTreeDot(list);
        List<DataSetTreeVo> data = JsonUtil.getJsonToList(sumTrees, DataSetTreeVo.class);
        
        ListVO<DataSetTreeVo> vo = new ListVO<>();
        vo.setList(delNoChild(data));
        return ActionResult.success(vo);
    }
    
    // 移除没有子集的分类
    private List<DataSetTreeVo> delNoChild(List<DataSetTreeVo> list) {
        List<DataSetTreeVo> res = new ArrayList<>();
        for (DataSetTreeVo item : list) {
            if (Objects.equals(item.getType(), 0) && Boolean.TRUE.equals(item.getHasChildren())) {
                List<DataSetTreeVo> childList = delNoChild(item.getChildren());
                if (!childList.isEmpty()) {
                    item.setChildren(childList);
                    res.add(item);
                }
            }
            if (Objects.equals(item.getType(), 1)) {
                res.add(item);
            }
        }
        return res;
    }
}
