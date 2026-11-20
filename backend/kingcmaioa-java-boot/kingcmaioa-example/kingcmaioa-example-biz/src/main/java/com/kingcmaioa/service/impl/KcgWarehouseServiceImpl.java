package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehouseForm;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehousePagination;
import com.kingcmaioa.service.KcgWarehouseService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 仓库档案
 */
@Service
public class KcgWarehouseServiceImpl extends SuperServiceImpl<KcgWarehouseMapper, KcgWarehouseEntity>
        implements KcgWarehouseService {

    @Override
    public List<KcgWarehouseEntity> getList(KcgWarehousePagination pagination) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("whName", kw)
                    .or().like("whCode", kw)
                    .or().like("city", kw)
                    .or().like("address", kw)
                    .or().like("managerName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getRegionType())) {
            qw.eq("regionType", pagination.getRegionType());
        }
        if (StringUtil.isNotEmpty(pagination.getCountry())) {
            qw.eq("country", pagination.getCountry());
        }
        if (pagination.getEnabledMark() != null) {
            qw.eq("enabledMark", pagination.getEnabledMark());
        }
        qw.orderByAsc("sortCode");
        qw.orderByDesc("f_creator_time");
        Page<KcgWarehouseEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgWarehouseEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgWarehouseEntity getInfo(String id) {
        return this.getById(id);
    }

    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd");
    }

    private void assertUniqueCode(String whCode, String excludeId) {
        if (StringUtil.isEmpty(whCode)) {
            return;
        }
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", whCode.trim());
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        if (this.count(qw) > 0) {
            throw new IllegalArgumentException("仓库编码已存在：" + whCode);
        }
    }

    @Override
    @DSTransactional
    public void create(KcgWarehouseForm form) {
        if (StringUtil.isEmpty(form.getWhName())) {
            throw new IllegalArgumentException("仓库名称不能为空");
        }
        if (StringUtil.isEmpty(form.getWhCode())) {
            throw new IllegalArgumentException("仓库编码不能为空");
        }
        if (StringUtil.isEmpty(form.getRegionType())) {
            throw new IllegalArgumentException("请指定国内/国外类型");
        }
        assertUniqueCode(form.getWhCode(), null);
        KcgWarehouseEntity entity = copyBean(form, KcgWarehouseEntity.class);
        entity.setId(RandomUtil.uuId());
        if (entity.getEnabledMark() == null) {
            entity.setEnabledMark(1);
        }
        if (entity.getSortCode() == null) {
            entity.setSortCode(0L);
        }
        if ("domestic".equals(entity.getRegionType()) && StringUtil.isEmpty(entity.getCountry())) {
            entity.setCountry("中国");
        }
        if ("overseas".equals(entity.getRegionType()) && StringUtil.isEmpty(entity.getCountry())) {
            entity.setCountry("美国");
        }
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
    }

    @Override
    @DSTransactional
    public void update(String id, KcgWarehouseForm form) {
        KcgWarehouseEntity old = this.getById(id);
        if (old == null) {
            throw new IllegalArgumentException("仓库不存在");
        }
        if (StringUtil.isEmpty(form.getWhName())) {
            throw new IllegalArgumentException("仓库名称不能为空");
        }
        if (StringUtil.isEmpty(form.getWhCode())) {
            throw new IllegalArgumentException("仓库编码不能为空");
        }
        assertUniqueCode(form.getWhCode(), id);
        KcgWarehouseEntity entity = copyBean(form, KcgWarehouseEntity.class);
        entity.setId(id);
        if (StringUtil.isEmpty(entity.getRegionType())) {
            entity.setRegionType(old.getRegionType());
        }
        if (entity.getEnabledMark() == null) {
            entity.setEnabledMark(old.getEnabledMark());
        }
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        this.removeByIds(ids);
    }

    @Override
    public List<Map<String, Object>> options(String regionType) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("enabledMark", 1);
        if (StringUtil.isNotEmpty(regionType)) {
            qw.eq("regionType", regionType);
        }
        qw.orderByAsc("sortCode");
        qw.orderByAsc("whCode");
        List<KcgWarehouseEntity> rows = this.list(qw);
        List<Map<String, Object>> result = new ArrayList<>();
        for (KcgWarehouseEntity row : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("value", row.getWhName());
            m.put("label", row.getWhName());
            m.put("id", row.getId());
            m.put("whCode", row.getWhCode());
            m.put("whName", row.getWhName());
            m.put("regionType", row.getRegionType());
            result.add(m);
        }
        return result;
    }
}
