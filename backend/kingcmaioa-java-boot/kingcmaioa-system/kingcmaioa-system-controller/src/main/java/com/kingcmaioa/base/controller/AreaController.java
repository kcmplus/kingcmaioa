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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.ProvinceEntity;
import com.kingcmaioa.base.model.province.AreaModel;
import com.kingcmaioa.base.model.province.PaginationProvince;
import com.kingcmaioa.base.model.province.ProvinceCrForm;
import com.kingcmaioa.base.model.province.ProvinceInfoVO;
import com.kingcmaioa.base.model.province.ProvinceListVO;
import com.kingcmaioa.base.model.province.ProvinceSelectListVO;
import com.kingcmaioa.base.model.province.ProvinceUpForm;
import com.kingcmaioa.base.service.ProvinceService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.treeutil.ListToTreeUtil;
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
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 行政区划
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Tag(name = "行政区划", description = "Area")
@RestController
@RequestMapping("/api/system/Area")
@RequiredArgsConstructor
public class AreaController extends SuperController<ProvinceService, ProvinceEntity> {
    
    private final ProvinceService provinceService;
    
    /**
     * 列表（异步加载）
     *
     * @param nodeId 节点主键
     * @param page   关键字
     */
    @Operation(summary = "列表（异步加载）")
    @Parameter(name = "nodeId", description = "节点主键", required = true)
    @SaCheckPermission("sysData.area")
    @GetMapping("/{nodeId}")
    public ActionResult<ListVO<ProvinceListVO>> list(@PathVariable("nodeId") String nodeId, PaginationProvince page) {
        List<ProvinceEntity> data = provinceService.getList(nodeId, page);
        List<ProvinceEntity> result = JsonUtil.getJsonToList(ListToTreeUtil.treeWhere(data, data),
                ProvinceEntity.class);
        List<ProvinceListVO> treeList = JsonUtil.getJsonToList(result, ProvinceListVO.class);
        int i = 0;
        for (ProvinceListVO entity : treeList) {
            boolean childNode = provinceService.getList(entity.getId()).isEmpty();
            ProvinceListVO provinceListVO = JsonUtil.getJsonToBean(entity, ProvinceListVO.class);
            provinceListVO.setIsLeaf(childNode);
            provinceListVO.setHasChildren(!childNode);
            treeList.set(i, provinceListVO);
            i++;
        }
        ListVO<ProvinceListVO> vo = new ListVO<>();
        vo.setList(treeList);
        return ActionResult.success(vo);
    }
    
    /**
     * 获取行政区划下拉框数据
     *
     * @param id  主键
     * @param ids 主键集合
     */
    @Operation(summary = "获取行政区划下拉框数据")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "ids", description = "主键集合", required = true)
    @GetMapping("/{id}/Selector/{ids}")
    public ActionResult<ListVO<ProvinceSelectListVO>> selectList(@PathVariable("id") String id,
            @PathVariable("ids") String ids) {
        List<ProvinceEntity> data = provinceService.getList(id);
        data = data.stream().filter(t -> t.getEnabledMark() == 1).collect(Collectors.toList());
        if (!"0".equals(ids)) {
            //排除子集
            filterData(data, new ArrayList<>(Collections.singletonList(ids)));
        }
        List<ProvinceSelectListVO> treeList = JsonUtil.getJsonToList(data, ProvinceSelectListVO.class);
        int i = 0;
        for (ProvinceSelectListVO entity : treeList) {
            ProvinceSelectListVO provinceListVO = JsonUtil.getJsonToBean(entity, ProvinceSelectListVO.class);
            provinceListVO.setIsLeaf(false);
            treeList.set(i, provinceListVO);
            i++;
        }
        ListVO<ProvinceSelectListVO> vo = new ListVO<>();
        vo.setList(treeList);
        return ActionResult.success(vo);
    }
    
    /**
     * 递归排除子集
     *
     * @param data 普通列表
     * @param id   ignore
     */
    private void filterData(List<ProvinceEntity> data, List<String> id) {
        List<ProvinceEntity> collect = null;
        //获取子集信息
        for (String ids : id) {
            collect = data.stream().filter(t -> ids.equals(t.getParentId())).collect(Collectors.toList());
            data.removeAll(collect);
        }
        //递归移除子集的子集
        if (collect != null && !collect.isEmpty()) {
            filterData(data, collect.stream().map(ProvinceEntity::getId).collect(Collectors.toList()));
        }
        
    }
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    @Operation(summary = "获取行政区划信息")
    @Parameter(name = "id", description = "主键", required = true)
    @SaCheckPermission("sysData.area")
    @GetMapping("/{id}/Info")
    public ActionResult<ProvinceInfoVO> info(@PathVariable("id") String id) throws DataException {
        ProvinceEntity entity = provinceService.getInfo(id);
        ProvinceInfoVO vo = JsonUtil.getJsonToBeanEx(entity, ProvinceInfoVO.class);
        if (!"-1".equals(entity.getParentId())) {
            ProvinceEntity parent = provinceService.getInfo(entity.getParentId());
            vo.setParentName(parent.getFullName());
        }
        return ActionResult.success(vo);
    }
    
    /**
     * 新建
     *
     * @param provinceCrForm 实体对象
     * @return ignore
     */
    @Operation(summary = "添加行政区划")
    @Parameter(name = "provinceCrForm", description = "实体对象", required = true)
    @SaCheckPermission("sysData.area")
    @PostMapping
    public ActionResult<Object> create(@RequestBody @Valid ProvinceCrForm provinceCrForm) {
        ProvinceEntity entity = JsonUtil.getJsonToBean(provinceCrForm, ProvinceEntity.class);
        if (provinceService.isExistByEnCode(provinceCrForm.getEnCode(), entity.getId())) {
            return ActionResult.fail(MsgCode.SYS001.get());
        }
        if (StringUtil.isEmpty(provinceCrForm.getParentId())) {
            entity.setParentId("-1");
        }
        if ("-1".equals(entity.getParentId())) {
            entity.setType("1");
        } else {
            ProvinceEntity info = provinceService.getInfo(entity.getParentId());
            int type = info != null ? Integer.parseInt(info.getType()) + 1 : 1;
            entity.setType(String.valueOf(type));
        }
        provinceService.create(entity);
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新
     *
     * @param id             主键值
     * @param provinceUpForm ignore
     * @return ignore
     */
    @Operation(summary = "修改行政区划")
    @Parameter(name = "id", description = "主键值", required = true)
    @Parameter(name = "provinceUpForm", description = "实体对象", required = true)
    @SaCheckPermission("sysData.area")
    @PutMapping("/{id}")
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid ProvinceUpForm provinceUpForm) {
        ProvinceEntity entity = JsonUtil.getJsonToBean(provinceUpForm, ProvinceEntity.class);
        if (provinceService.isExistByEnCode(provinceUpForm.getEnCode(), id)) {
            return ActionResult.fail(MsgCode.SYS001.get());
        }
        boolean flag = provinceService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id 主键值
     * @return ignore
     */
    @Operation(summary = "删除")
    @Parameter(name = "id", description = "主键值", required = true)
    @SaCheckPermission("sysData.area")
    @DeleteMapping("/{id}")
    public ActionResult<Object> delete(@PathVariable("id") String id) {
        if (provinceService.getList(id).isEmpty()) {
            ProvinceEntity entity = provinceService.getInfo(id);
            if (entity != null) {
                provinceService.delete(entity);
                return ActionResult.success(MsgCode.SU003.get());
            }
            return ActionResult.fail(MsgCode.FA003.get());
        } else {
            return ActionResult.fail(MsgCode.SYS002.get());
        }
    }
    
    /**
     * 更新行政区划状态
     *
     * @param id 主键值
     * @return ignore
     */
    @Operation(summary = "更新行政区划状态")
    @Parameter(name = "id", description = "主键值", required = true)
    @SaCheckPermission("sysData.area")
    @PutMapping("/{id}/Actions/State")
    public ActionResult<Object> upState(@PathVariable("id") String id) {
        ProvinceEntity entity = provinceService.getInfo(id);
        if (entity.getEnabledMark() == null || "1".equals(String.valueOf(entity.getEnabledMark()))) {
            entity.setEnabledMark(0);
        } else {
            entity.setEnabledMark(1);
        }
        boolean flag = provinceService.update(id, entity);
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 行政区划id转名称
     *
     * @param model 二维数组
     * @return ignore
     */
    @Operation(summary = "行政区划id转名称")
    @Parameter(name = "model", description = "二维数组", required = true)
    @PostMapping("/GetAreaByIds")
    public ActionResult<Object> getAreaByIds(@RequestBody AreaModel model) {
        // 返回给前端的list
        List<List<String>> list = new LinkedList<>();
        for (List<String> idList : model.getIdsList()) {
            List<ProvinceEntity> proList = provinceService.getProList(idList);
            List<String> collect = proList.stream().map(ProvinceEntity::getFullName).collect(Collectors.toList());
            list.add(collect);
        }
        return ActionResult.success(list);
    }
    
}
