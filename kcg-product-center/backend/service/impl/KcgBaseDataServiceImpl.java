package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgBaseDataEntity;
import com.kingcmaioa.entity.KcgBaseTypeEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.KcgBaseDataMapper;
import com.kingcmaioa.service.KcgBaseDataService;
import com.kingcmaioa.service.KcgBaseTypeService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KcgBaseDataServiceImpl extends SuperServiceImpl<KcgBaseDataMapper, KcgBaseDataEntity>
        implements KcgBaseDataService {

    @Lazy
    private final KcgBaseTypeService baseTypeService;

    @Override
    public List<KcgBaseDataEntity> listByTypeId(String typeId, String keyword) {
        QueryWrapper<KcgBaseDataEntity> qw = new QueryWrapper<>();
        qw.eq("typeId", typeId);
        if (StringUtil.isNotEmpty(keyword)) {
            qw.and(w -> w.like("fullName", keyword).or().like("enCode", keyword));
        }
        qw.orderByAsc("sortCode").orderByAsc("f_creator_time");
        List<KcgBaseDataEntity> all = this.list(qw);
        return buildDataTree(all, "0");
    }

    @Override
    public List<Map<String, Object>> selectorByTypeCode(String typeCode) {
        KcgBaseTypeEntity type = baseTypeService.getByEnCode(typeCode);
        if (type == null) {
            return new ArrayList<>();
        }
        return selectorByTypeId(type.getId());
    }

    @Override
    public List<Map<String, Object>> selectorByTypeId(String typeId) {
        QueryWrapper<KcgBaseDataEntity> qw = new QueryWrapper<>();
        qw.eq("typeId", typeId).eq("enabledMark", 1);
        qw.orderByAsc("sortCode").orderByAsc("f_creator_time");
        List<KcgBaseDataEntity> all = this.list(qw);
        List<KcgBaseDataEntity> tree = buildDataTree(all, "0");
        return tree.stream().map(this::toOption).collect(Collectors.toList());
    }

    @Override
    public void create(KcgBaseDataEntity entity) {
        if (StringUtil.isEmpty(entity.getTypeId())) {
            throw new DataException("请选择分类");
        }
        assertCodeUnique(entity.getTypeId(), entity.getEnCode(), null);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getParentId())) {
            entity.setParentId("0");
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
    public void update(String id, KcgBaseDataEntity entity) {
        KcgBaseDataEntity db = this.getById(id);
        if (db == null) {
            throw new DataException("字典项不存在");
        }
        assertCodeUnique(entity.getTypeId() != null ? entity.getTypeId() : db.getTypeId(), entity.getEnCode(), id);
        if (id.equals(entity.getParentId())) {
            throw new DataException("上级不能是自己");
        }
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
    }

    @Override
    public void delete(String id) {
        QueryWrapper<KcgBaseDataEntity> childQw = new QueryWrapper<>();
        childQw.eq("parentId", id);
        if (this.count(childQw) > 0) {
            throw new DataException("存在子项，无法删除");
        }
        this.removeById(id);
    }

    private void assertCodeUnique(String typeId, String enCode, String excludeId) {
        if (StringUtil.isEmpty(enCode)) {
            throw new DataException("编码不能为空");
        }
        QueryWrapper<KcgBaseDataEntity> qw = new QueryWrapper<>();
        qw.eq("typeId", typeId).eq("enCode", enCode);
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        if (this.count(qw) > 0) {
            throw new DataException("同分类下编码已存在");
        }
    }

    private List<KcgBaseDataEntity> buildDataTree(List<KcgBaseDataEntity> all, String parentId) {
        List<KcgBaseDataEntity> list = new ArrayList<>();
        for (KcgBaseDataEntity item : all) {
            String pid = StringUtil.isEmpty(item.getParentId()) ? "0" : item.getParentId();
            if (parentId.equals(pid)) {
                item.setChildren(buildDataTree(all, item.getId()));
                list.add(item);
            }
        }
        return list;
    }

    private Map<String, Object> toOption(KcgBaseDataEntity e) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", e.getId());
        m.put("label", e.getFullName());
        m.put("value", e.getEnCode());
        m.put("fullName", e.getFullName());
        m.put("enCode", e.getEnCode());
        m.put("bgColor", e.getBgColor());
        m.put("textColor", e.getTextColor());
        m.put("color", e.getTextColor());
        m.put("parentId", e.getParentId());
        if (e.getChildren() != null && !e.getChildren().isEmpty()) {
            m.put("children", e.getChildren().stream().map(this::toOption).collect(Collectors.toList()));
        }
        return m;
    }
}
