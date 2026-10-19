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
package com.kingcmaioa.onlinedev.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.onlinedev.entity.VisualPersonalEntity;
import com.kingcmaioa.onlinedev.model.DataInfoVO;
import com.kingcmaioa.onlinedev.model.personal.VisualPersConst;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalInfo;
import com.kingcmaioa.onlinedev.model.personal.VisualPersonalVo;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 列表个性视图：mapper
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/11/5 16:51:19
 */
@Mapper
public interface VisualPersonalMapper extends SuperMapper<VisualPersonalEntity> {
    
    default List<VisualPersonalEntity> getList(String menuId) {
        QueryWrapper<VisualPersonalEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualPersonalEntity::getMenuId, menuId);
        queryWrapper.lambda().eq(VisualPersonalEntity::getCreatorUserId, UserProvider.getUser().getUserId());
        return this.selectList(queryWrapper);
    }
    
    default List<VisualPersonalVo> getListVo(String menuId) {
        List<VisualPersonalVo> listVo = new ArrayList<>();
        //个人视图
        List<VisualPersonalEntity> list = this.getList(menuId);
        VisualPersonalEntity defaultEntity = list.stream()
                .filter(t -> Objects.equals(1, t.getStatus()))
                .findFirst()
                .orElse(null);
        //添加系统视图
        Integer status = ObjectUtil.isEmpty(defaultEntity) ? 1 : 0;
        VisualPersonalVo vo = new VisualPersonalVo();
        vo.setId(VisualPersConst.SYSTEM_ID);
        vo.setFullName(VisualPersConst.SYSTEM_NAME);
        vo.setStatus(status);
        vo.setType(0);
        listVo.add(vo);
        for (VisualPersonalEntity item : list) {
            VisualPersonalVo personalVo = JsonUtil.getJsonToBean(item, VisualPersonalVo.class);
            listVo.add(personalVo);
        }
        return listVo;
    }
    
    default VisualPersonalInfo getInfo(String id) {
        VisualPersonalInfo info = null;
        if (ObjectUtil.isNotEmpty(id) && !VisualPersConst.SYSTEM_ID.equals(id)) {
            VisualPersonalEntity entity = this.selectById(id);
            if (entity != null) {
                info = JsonUtil.getJsonToBean(entity, VisualPersonalInfo.class);
            }
        }
        return info;
    }
    
    default boolean isExistByFullName(String fullName, String id, String menuId) {
        if (VisualPersConst.SYSTEM_NAME.equals(fullName)) {
            return true;
        }
        QueryWrapper<VisualPersonalEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(VisualPersonalEntity::getFullName, fullName);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(VisualPersonalEntity::getId, id);
        }
        queryWrapper.lambda().eq(VisualPersonalEntity::getMenuId, menuId);
        return this.selectCount(queryWrapper) > 0;
    }
    
    default void setDataInfoVO(String menuId, DataInfoVO dataInfoVO) {
        List<VisualPersonalVo> listVo = StringUtil.isNotEmpty(menuId) ? this.getListVo(menuId) : new ArrayList<>();
        dataInfoVO.setPersonalList(listVo);
        VisualPersonalVo personalVo = listVo.stream()
                .filter(t -> Objects.equals(1, t.getStatus()))
                .findFirst()
                .orElse(null);
        String id = ObjectUtil.isEmpty(personalVo) ? null : personalVo.getId();
        VisualPersonalInfo info = this.getInfo(id);
        dataInfoVO.setDefaultView(info);
    }
}
