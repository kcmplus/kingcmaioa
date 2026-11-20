package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgBaseDataEntity;
import com.kingcmaioa.entity.KcgBaseTypeEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.KcgBaseDataMapper;
import com.kingcmaioa.mapper.KcgBaseTypeMapper;
import com.kingcmaioa.service.KcgBaseTypeService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KcgBaseTypeServiceImpl extends SuperServiceImpl<KcgBaseTypeMapper, KcgBaseTypeEntity>
        implements KcgBaseTypeService {

    private final KcgBaseDataMapper baseDataMapper;

    @Override
    public List<KcgBaseTypeEntity> listTree() {
        QueryWrapper<KcgBaseTypeEntity> qw = new QueryWrapper<>();
        qw.orderByAsc("sortCode").orderByAsc("f_creator_time");
        List<KcgBaseTypeEntity> all = this.list(qw);
        return buildTypeTree(all, "0");
    }

    @Override
    public KcgBaseTypeEntity getByEnCode(String enCode) {
        if (StringUtil.isEmpty(enCode)) {
            return null;
        }
        QueryWrapper<KcgBaseTypeEntity> qw = new QueryWrapper<>();
        qw.eq("enCode", enCode).last("LIMIT 1");
        return this.getOne(qw, false);
    }

    @Override
    public void create(KcgBaseTypeEntity entity) {
        assertCodeUnique(entity.getEnCode(), null);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getParentId())) {
            entity.setParentId("0");
        }
        if (entity.getIsTree() == null) {
            entity.setIsTree(0);
        }
        if (entity.getEnabledMark() == null) {
            entity.setEnabledMark(1);
        }
        if (entity.getSortCode() == null) {
            entity.setSortCode(0L);
        }
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
    }

    @Override
    public void update(String id, KcgBaseTypeEntity entity) {
        KcgBaseTypeEntity db = this.getById(id);
        if (db == null) {
            throw new DataException("分类不存在");
        }
        assertCodeUnique(entity.getEnCode(), id);
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
    }

    @Override
    public void delete(String id) {
        QueryWrapper<KcgBaseTypeEntity> childQw = new QueryWrapper<>();
        childQw.eq("parentId", id);
        if (this.count(childQw) > 0) {
            throw new DataException("存在子分类，无法删除");
        }
        QueryWrapper<KcgBaseDataEntity> dataQw = new QueryWrapper<>();
        dataQw.eq("typeId", id);
        if (baseDataMapper.selectCount(dataQw) > 0) {
            throw new DataException("分类下存在字典项，无法删除");
        }
        this.removeById(id);
    }

    @Override
    public List<Map<String, Object>> selector() {
        List<KcgBaseTypeEntity> tree = listTree();
        return tree.stream().map(this::toTypeMap).collect(Collectors.toList());
    }

    private void assertCodeUnique(String enCode, String excludeId) {
        if (StringUtil.isEmpty(enCode)) {
            throw new DataException("分类编码不能为空");
        }
        QueryWrapper<KcgBaseTypeEntity> qw = new QueryWrapper<>();
        qw.eq("enCode", enCode);
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        if (this.count(qw) > 0) {
            throw new DataException("分类编码已存在");
        }
    }

    private List<KcgBaseTypeEntity> buildTypeTree(List<KcgBaseTypeEntity> all, String parentId) {
        List<KcgBaseTypeEntity> list = new ArrayList<>();
        for (KcgBaseTypeEntity item : all) {
            String pid = StringUtil.isEmpty(item.getParentId()) ? "0" : item.getParentId();
            if (parentId.equals(pid)) {
                item.setChildren(buildTypeTree(all, item.getId()));
                list.add(item);
            }
        }
        return list;
    }

    private Map<String, Object> toTypeMap(KcgBaseTypeEntity e) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", e.getId());
        m.put("fullName", e.getFullName());
        m.put("enCode", e.getEnCode());
        m.put("isTree", e.getIsTree());
        m.put("parentId", e.getParentId());
        if (e.getChildren() != null && !e.getChildren().isEmpty()) {
            m.put("children", e.getChildren().stream().map(this::toTypeMap).collect(Collectors.toList()));
        }
        return m;
    }
}
