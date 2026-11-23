package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgSalesLeadEntity;
import com.kingcmaioa.mapper.KcgDocNoSeqMapper;
import com.kingcmaioa.mapper.KcgSalesLeadMapper;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadForm;
import com.kingcmaioa.model.kcgsaleslead.KcgSalesLeadPagination;
import com.kingcmaioa.service.KcgSalesLeadService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 销售线索表单
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgSalesLeadServiceImpl extends SuperServiceImpl<KcgSalesLeadMapper, KcgSalesLeadEntity>
        implements KcgSalesLeadService {

    private final KcgDocNoSeqMapper docNoSeqMapper;

    @Override
    public List<KcgSalesLeadEntity> getList(KcgSalesLeadPagination pagination) {
        QueryWrapper<KcgSalesLeadEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("leadNo", kw)
                    .or().like("productName", kw)
                    .or().like("spec", kw)
                    .or().like("remark", kw));
        }
        qw.orderByDesc("f_creator_time").orderByDesc("f_id");
        Page<KcgSalesLeadEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSalesLeadEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgSalesLeadEntity getInfo(String id) {
        if (StringUtil.isEmpty(id)) {
            return null;
        }
        return this.getById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> create(KcgSalesLeadForm form) {
        String productName = form == null ? null : trim(form.getProductName());
        if (StringUtil.isEmpty(productName)) {
            throw new IllegalArgumentException("请填写商品名称");
        }
        KcgSalesLeadEntity entity = new KcgSalesLeadEntity();
        entity.setId(RandomUtil.uuId());
        entity.setLeadNo(nextLeadNo());
        entity.setProductName(productName);
        entity.setSpec(trim(form.getSpec()));
        entity.setPrice(normalizePrice(form.getPrice()));
        entity.setPhotoFiles(normalizePhotoFiles(form.getPhotoFiles()));
        entity.setRemark(trim(form.getRemark()));
        entity.setUsedInPo(0);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        entity.setCreatorTime(new Date());
        entity.setLastModifyUserId(entity.getCreatorUserId());
        entity.setLastModifyTime(entity.getCreatorTime());
        this.save(entity);

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("id", entity.getId());
        out.put("leadNo", entity.getLeadNo());
        return out;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(String id, KcgSalesLeadForm form) {
        KcgSalesLeadEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("销售线索不存在");
        }
        String productName = form == null ? null : trim(form.getProductName());
        if (StringUtil.isEmpty(productName)) {
            throw new IllegalArgumentException("请填写商品名称");
        }
        entity.setProductName(productName);
        entity.setSpec(trim(form.getSpec()));
        entity.setPrice(normalizePrice(form.getPrice()));
        entity.setPhotoFiles(normalizePhotoFiles(form.getPhotoFiles()));
        entity.setRemark(trim(form.getRemark()));
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        entity.setLastModifyTime(new Date());
        this.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        this.removeById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        this.removeByIds(ids);
    }

    /**
     * SL-yyyyMM-xxxx：优先序列表原子递增，失败回退业务表 MAX。
     */
    private String nextLeadNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = "SL-" + ym + "-";
        try {
            docNoSeqMapper.ensurePrefix(prefix);
            String maxHint = baseMapper.findMaxLeadNoByPrefix(prefix);
            int hintSeq = parseSeq(maxHint, prefix);
            if (hintSeq > 0) {
                docNoSeqMapper.raiseTo(prefix, hintSeq);
            }
            int bumped = docNoSeqMapper.bump(prefix);
            if (bumped > 0) {
                long seq = docNoSeqMapper.lastInsertId();
                if (seq > 0) {
                    return prefix + String.format("%04d", seq);
                }
            }
        } catch (Exception ex) {
            log.warn("[KcgSalesLead] 序列表不可用，回退同步分配 prefix={}: {}", prefix, ex.getMessage());
        }
        synchronized (("KCG-DOCNO-" + prefix).intern()) {
            String max = baseMapper.findMaxLeadNoByPrefix(prefix);
            int seq = parseSeq(max, prefix) + 1;
            return prefix + String.format("%04d", Math.max(seq, 1));
        }
    }

    private static int parseSeq(String leadNo, String prefix) {
        if (leadNo == null || !leadNo.startsWith(prefix)) {
            return 0;
        }
        String tail = leadNo.substring(prefix.length()).trim();
        try {
            return Integer.parseInt(tail);
        } catch (Exception e) {
            return 0;
        }
    }

    private static BigDecimal normalizePrice(BigDecimal price) {
        if (price == null) {
            return null;
        }
        return price;
    }

    private static String normalizePhotoFiles(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s) || "[]".equals(s)) {
            return null;
        }
        // 已是 JSON 数组则原样保存；否则尝试包装
        if (s.startsWith("[")) {
            try {
                Object parsed = JSON.parse(s);
                return JSON.toJSONString(parsed);
            } catch (Exception e) {
                return s;
            }
        }
        return JSON.toJSONString(Collections.singletonList(s));
    }

    private static String trim(String v) {
        if (v == null) {
            return null;
        }
        String s = v.trim();
        return s.isEmpty() ? null : s;
    }
}
