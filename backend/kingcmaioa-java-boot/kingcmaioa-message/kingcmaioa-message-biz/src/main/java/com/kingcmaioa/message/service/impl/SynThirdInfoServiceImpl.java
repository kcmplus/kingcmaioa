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
package com.kingcmaioa.message.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dingtalk.api.response.OapiV2DepartmentGetResponse;
import com.github.yulichang.toolkit.JoinWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.model.synthird.PaginationSynThirdInfo;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.base.util.SynDingTalkUtil;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.mapper.SynThirdInfoMapper;
import com.kingcmaioa.message.model.SynThirdInfoVo;
import com.kingcmaioa.message.model.message.DingTalkDeptModel;
import com.kingcmaioa.message.model.message.OrganizeListVO;
import com.kingcmaioa.message.service.SynThirdDingTalkService;
import com.kingcmaioa.message.service.SynThirdInfoService;
import com.kingcmaioa.message.util.SynThirdConsts;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.organize.OrganizeModel;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.treeutil.SumTree;
import com.kingcmaioa.util.treeutil.newtreeutil.TreeDotUtils;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 第三方工具的公司-部门-用户同步表模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/23 17:33
 */
@Service
@RequiredArgsConstructor
public class SynThirdInfoServiceImpl extends SuperServiceImpl<SynThirdInfoMapper, SynThirdInfoEntity>
        implements SynThirdInfoService {
    
    public static final String SOCIALS_CONFIG = "SocialsConfig";
    
    public static final String QYH_DEPARTMENT = "qyhDepartment";
    
    public static final String DING_DEPARTMENT = "dingDepartment";
    
    public static final String LARK_DEPARTMENT = "fsDepartment";
    
    private final UserService userApi;
    
    private final SynThirdDingTalkService synThirdDingTalkService;
    
    private final SysconfigService sysconfigService;
    
    private final OrganizeService organizeService;
    
    private final RedisUtil redisUtil;
    
    @Override
    public List<SynThirdInfoEntity> getList(String thirdType, String dataType) {
        return this.baseMapper.getList(thirdType, dataType);
    }
    
    @Override
    public List<SynThirdInfoEntity> getList(String thirdType, String dataType, String enableMark) {
        return this.baseMapper.getList(thirdType, dataType, enableMark);
    }
    
    @Override
    public SynThirdInfoEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(SynThirdInfoEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    public boolean update(String id, SynThirdInfoEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(SynThirdInfoEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    @Override
    public SynThirdInfoEntity getInfoBySysObjId(String thirdType, String dataType, String id) {
        return this.baseMapper.getInfoBySysObjId(thirdType, dataType, id);
    }
    
    @Override
    public @NotNull List<OrganizeEntity> getOrganizeEntitiesBind(String dingDepartment) {
        // 获取同步表、部门表的信息
        Map<String, OrganizeEntity> organizeList = organizeService.getOrgMapsAll();
        
        // 部门进行树结构化,固化上下层级序列化
        List<OrganizeModel> organizeModelList = JsonUtil.getJsonToList(organizeList.values(), OrganizeModel.class);
        List<SumTree<OrganizeModel>> trees = TreeDotUtils.convertListToTreeDot(organizeModelList);
        List<SumTree<OrganizeModel>> collect = trees.stream()
                .filter(t -> t.getId().equals(dingDepartment))
                .collect(Collectors.toList());
        List<OrganizeListVO> listVO = JsonUtil.getJsonToList(collect, OrganizeListVO.class);
        
        // 转化成为按上下层级顺序排序的列表数据
        List<OrganizeEntity> listByOrder = new ArrayList<>();
        for (OrganizeListVO organizeVo : listVO) {
            OrganizeEntity entity = organizeList.get(organizeVo.getId());
            listByOrder.add(entity);
            SynDingTalkUtil.getOrganizeTreeToList(organizeVo, organizeList, listByOrder);
        }
        return listByOrder;
    }
    
    @Override
    public List<SynThirdInfoVo> getListJoin(PaginationSynThirdInfo paginationSynThirdInfo) {
        MPJLambdaWrapper<SynThirdInfoEntity> wrapper = JoinWrappers.lambda(SynThirdInfoEntity.class);
        wrapper.and(
                t -> t.eq(SynThirdInfoEntity::getThirdType, Integer.valueOf(paginationSynThirdInfo.getThirdType())));
        wrapper.and(t -> t.eq(SynThirdInfoEntity::getDataType, Integer.valueOf(paginationSynThirdInfo.getType())));
        wrapper.and(
                t -> t.eq(SynThirdInfoEntity::getEnabledMark, Integer.valueOf(paginationSynThirdInfo.getResultType())));
        if (StringUtil.isNotEmpty(paginationSynThirdInfo.getKeyword())) {
            String keyword = paginationSynThirdInfo.getKeyword();
            wrapper.and(t -> {
                t.like(SynThirdInfoEntity::getDescription, keyword);
                t.or().like(SynThirdInfoEntity::getThirdName, keyword);
                if (paginationSynThirdInfo.getType().equals(SynThirdConsts.DATA_TYPE_ORG)) {
                    t.or().like(OrganizeEntity::getFullName, keyword);
                }
            });
            
        }
        wrapper.selectAs(SynThirdInfoEntity::getId, SynThirdInfoVo::getId)
                .selectAs(SynThirdInfoEntity::getDataType, SynThirdInfoVo::getDataType)
                .selectAs(SynThirdInfoEntity::getEnabledMark, SynThirdInfoVo::getEnabledMark)
                .selectAs(SynThirdInfoEntity::getCreatorTime, SynThirdInfoVo::getCreatorTime)
                .selectAs(SynThirdInfoEntity::getLastModifyTime, SynThirdInfoVo::getLastModifyTime)
                .selectAs(SynThirdInfoEntity::getThirdType, SynThirdInfoVo::getThirdType)
                .selectAs(SynThirdInfoEntity::getThirdName, SynThirdInfoVo::getThirdName)
                .selectAs(SynThirdInfoEntity::getDescription, SynThirdInfoVo::getDescription)
                .selectAs(SynThirdInfoEntity::getSysObjId, SynThirdInfoVo::getSysObjId);
        
        if (paginationSynThirdInfo.getType().equals(SynThirdConsts.DATA_TYPE_ORG)) {
            wrapper.leftJoin(OrganizeEntity.class, OrganizeEntity::getId, SynThirdInfoEntity::getSysObjId);
            wrapper.selectAs(OrganizeEntity::getFullName, SynThirdInfoVo::getSystemObjectName);
        } else {
            wrapper.leftJoin(UserEntity.class, UserEntity::getId, SynThirdInfoEntity::getSysObjId);
            wrapper.selectAs(UserEntity::getRealName, SynThirdInfoVo::getSystemObjectName);
        }
        Page<SynThirdInfoVo> page = new Page<>(paginationSynThirdInfo.getCurrentPage(),
                paginationSynThirdInfo.getPageSize());
        Page<SynThirdInfoVo> synThirdInfoVoPage = this.selectJoinListPage(page, SynThirdInfoVo.class, wrapper);
        return paginationSynThirdInfo.setData(synThirdInfoVoPage.getRecords(), page.getTotal());
    }
    
    @Override
    public List<SynThirdInfoEntity> getListByDepartment(String thirdTypeDing, String dataTypeOrg,
            String dingDepartment) {
        List<OrganizeEntity> organizeEntitiesBind = getOrganizeEntitiesBind(dingDepartment);
        LambdaQueryWrapper<SynThirdInfoEntity> synThirdInfoEntityLambdaQueryWrapper = new LambdaQueryWrapper<>();
        synThirdInfoEntityLambdaQueryWrapper.eq(SynThirdInfoEntity::getThirdType, Integer.valueOf(thirdTypeDing));
        synThirdInfoEntityLambdaQueryWrapper.eq(SynThirdInfoEntity::getDataType, Integer.valueOf(dataTypeOrg));
        synThirdInfoEntityLambdaQueryWrapper.eq(SynThirdInfoEntity::getEnabledMark, 1);
        synThirdInfoEntityLambdaQueryWrapper.in(SynThirdInfoEntity::getSysObjId,
                organizeEntitiesBind.stream().map(OrganizeEntity::getId).collect(Collectors.toList()));
        return this.list(synThirdInfoEntityLambdaQueryWrapper);
    }
    
    @Override
    public SynThirdTotal getSynTotal(String thirdType, String dataType) {
        String synType = dataType.equals(SynThirdConsts.DATA_TYPE_ORG) ? "组织" : "用户";
        long synSuccessCount = 0L;
        long synFailCount = 0L;
        long unSynCount = 0L;
        Date synDate = null;
        
        // 获取列表数据
        List<SynThirdInfoEntity> synList = getList(thirdType, dataType).stream()
                .filter(t -> t.getLastModifyTime() != null)
                .collect(Collectors.toList());
        if (!synList.isEmpty()) {
            synSuccessCount = synList.stream()
                    .filter(t -> t.getEnabledMark().equals(SynThirdConsts.SYN_STATE_OK))
                    .count();
            synFailCount = synList.stream()
                    .filter(t -> t.getEnabledMark().equals(SynThirdConsts.SYN_STATE_FAIL))
                    .count();
            unSynCount = synList.stream().filter(t -> t.getEnabledMark().equals(SynThirdConsts.SYN_STATE_NO)).count();
            synDate = synList.stream()
                    .max(Comparator.comparing(SynThirdInfoEntity::getLastModifyTime))
                    .map(SynThirdInfoEntity::getLastModifyTime)
                    .orElse(null);
        }
        // 写入同步统计模型对象
        SynThirdTotal synThirdTotal = new SynThirdTotal();
        synThirdTotal.setSynType(synType);
        synThirdTotal.setRecordTotal(synList.size());
        synThirdTotal.setSynSuccessCount(synSuccessCount);
        synThirdTotal.setSynFailCount(synFailCount);
        synThirdTotal.setUnSynCount(unSynCount);
        synThirdTotal.setSynDate(synDate);
        
        return synThirdTotal;
    }
    
    @Override
    public List<SynThirdInfoEntity> syncThirdInfoByType(String thirdToSysType, String dataTypeOrg,
            String sysToThirdType) {
        return this.baseMapper.syncThirdInfoByType(thirdToSysType, dataTypeOrg, sysToThirdType);
    }
    
    @Override
    public void initBaseDept(Long dingRootDeptId, String accessToken, String thirdType) {
        final String sysByThird = this.getSysByThird("1", Integer.valueOf(thirdType));
        // 判断是否在中间表存在
        JSONObject retMsg;
        
        if (StringUtils.isBlank(sysByThird) && SynThirdConsts.THIRD_TYPE_DING.equals(thirdType)) {
            retMsg = SynDingTalkUtil.getDepartmentInfo(SynThirdConsts.DING_ROOT_DEPT_ID, accessToken);
            OapiV2DepartmentGetResponse.DeptGetResponse departmentInfo =
                    (OapiV2DepartmentGetResponse.DeptGetResponse) retMsg.get(
                    "departmentInfo");
            DingTalkDeptModel model = JsonUtil.getJsonToBean(departmentInfo, DingTalkDeptModel.class);
            SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
            SynThirdInfoEntity infoByThirdObjId = baseMapper.getInfoByThirdObjId(SynThirdConsts.THIRD_TYPE_DING,
                    SynThirdConsts.DATA_TYPE_ORG, String.valueOf(model.getDeptId()));
            if (infoByThirdObjId == null) {
                String dingDepartment = socialsConfig.getDingDepartment();
                SynThirdInfoEntity synThirdInfoEntity = new SynThirdInfoEntity();
                synThirdInfoEntity.setThirdType(Integer.valueOf(SynThirdConsts.THIRD_TYPE_DING));
                synThirdInfoEntity.setDataType(Integer.valueOf(SynThirdConsts.DATA_TYPE_ORG));
                synThirdInfoEntity.setThirdObjId(String.valueOf(model.getDeptId()));
                synThirdInfoEntity.setThirdName(model.getName());
                synThirdInfoEntity.setSysObjId(dingDepartment);
                synThirdInfoEntity.setLastModifyTime(new Date());
                baseMapper.insert(synThirdInfoEntity);
            }
            
        }
    }
    
    @Override
    public boolean getBySysObjId(String id, String thirdType) {
        return this.baseMapper.getBySysObjId(id, thirdType);
    }
    
    @Override
    public String getSysByThird(String valueOf) {
        return this.baseMapper.getSysByThird(valueOf);
    }
    
    @Override
    public String getSysByThird(String valueOf, Integer type) {
        return this.baseMapper.getSysByThird(valueOf, type);
    }
    
    @Override
    public SynThirdInfoEntity getInfoByThirdObjId(String thirdType, String dataType, String thirdObjId) {
        return this.baseMapper.getInfoByThirdObjId(thirdType, dataType, thirdObjId);
    }
    
    @Override
    public void clearAllSyn(Integer type) {
        QueryWrapper<SynThirdInfoEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SynThirdInfoEntity::getThirdType, type);
        this.baseMapper.deleteByIds(this.list(queryWrapper));
        LambdaQueryWrapper<SysConfigEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysConfigEntity::getCategory, SOCIALS_CONFIG);
        
        //把最高级组织删掉
        switch (type.toString()) {
            case SynThirdConsts.THIRD_TYPE_QY:
                wrapper.eq(SysConfigEntity::getFkey, QYH_DEPARTMENT);
                break;
            case SynThirdConsts.THIRD_TYPE_DING:
                wrapper.eq(SysConfigEntity::getFkey, DING_DEPARTMENT);
                break;
            case SynThirdConsts.THIRD_TYPE_LARK:
                wrapper.eq(SysConfigEntity::getFkey, LARK_DEPARTMENT);
                break;
            default:
                break;
        }
        List<SysConfigEntity> list = sysconfigService.list(wrapper);
        SysConfigEntity configEntity = list.get(0);
        configEntity.setValue("");
        sysconfigService.updateById(configEntity);
        String cacheKey = CacheKeyUtil.getSocialsConfig();
        redisUtil.del(cacheKey);
    }
}
