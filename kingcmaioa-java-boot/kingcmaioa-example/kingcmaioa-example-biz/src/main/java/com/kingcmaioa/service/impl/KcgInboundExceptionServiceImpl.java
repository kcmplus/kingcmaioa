package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.mapper.KcgInboundExceptionLineMapper;
import com.kingcmaioa.mapper.KcgInboundExceptionMapper;
import com.kingcmaioa.model.kcginboundexception.KcgInboundExceptionPagination;
import com.kingcmaioa.service.KcgInboundExceptionService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 入库异常单
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgInboundExceptionServiceImpl
        extends SuperServiceImpl<KcgInboundExceptionMapper, KcgInboundExceptionEntity>
        implements KcgInboundExceptionService {

    private static final Set<String> RESP = new HashSet<>(Arrays.asList(
            "supplier", "carrier", "warehouse", "unknown"));
    private static final Set<String> STATUSES = new HashSet<>(Arrays.asList(
            "open", "processing", "closed", "cancelled"));

    private final KcgInboundExceptionLineMapper lineMapper;

    @Override
    public List<KcgInboundExceptionEntity> getList(KcgInboundExceptionPagination pagination) {
        QueryWrapper<KcgInboundExceptionEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("exceptionNo", kw).or().like("bizNo", kw).or().like("inboundNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getBizType())) {
            qw.eq("bizType", pagination.getBizType().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            qw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getResponsibility())) {
            String resp = pagination.getResponsibility().trim();
            if (RESP.contains(resp)) {
                qw.apply("EXISTS (SELECT 1 FROM mt_kcg_inbound_exception_line l WHERE l.exceptionId = mt_kcg_inbound_exception.f_id AND l.responsibility = {0})",
                        resp);
            }
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgInboundExceptionEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgInboundExceptionEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> kpi() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("all", this.count());
        m.put("open", countByStatus("open"));
        m.put("processing", countByStatus("processing"));
        m.put("closed", countByStatus("closed"));
        return m;
    }

    private long countByStatus(String status) {
        QueryWrapper<KcgInboundExceptionEntity> qw = new QueryWrapper<>();
        qw.eq("status", status);
        return this.count(qw);
    }

    @Override
    public Map<String, Object> getDetail(String id) {
        KcgInboundExceptionEntity entity = require(id);
        List<KcgInboundExceptionLineEntity> lines = lineMapper.listByExceptionId(id);
        entity.setLines(lines);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("exception", entity);
        result.put("lines", lines);
        return result;
    }

    @Override
    public KcgInboundExceptionEntity findByBiz(String bizType, String bizId) {
        if (StringUtil.isEmpty(bizType) || StringUtil.isEmpty(bizId)) {
            return null;
        }
        QueryWrapper<KcgInboundExceptionEntity> qw = new QueryWrapper<>();
        qw.eq("bizType", bizType.trim());
        qw.eq("bizId", bizId.trim());
        qw.last("LIMIT 1");
        KcgInboundExceptionEntity entity = this.getOne(qw);
        if (entity != null) {
            entity.setLines(lineMapper.listByExceptionId(entity.getId()));
        }
        return entity;
    }

    @Override
    @DSTransactional
    public KcgInboundExceptionEntity createFromInbound(String bizType, String bizId, String bizNo,
                                                       String inboundId, String inboundNo,
                                                       String warehouseCode, String warehouseName,
                                                       List<KcgInboundExceptionLineEntity> lines,
                                                       String remark) {
        if (StringUtil.isEmpty(bizType) || StringUtil.isEmpty(bizId)) {
            throw new IllegalArgumentException("业务类型与业务ID不能为空");
        }
        List<KcgInboundExceptionLineEntity> abnormal = filterAbnormal(lines);
        if (abnormal.isEmpty()) {
            return null;
        }

        KcgInboundExceptionEntity existed = findByBiz(bizType, bizId);
        if (existed != null) {
            log.info("入库异常单已存在，跳过：bizType={}, bizId={}, no={}", bizType, bizId, existed.getExceptionNo());
            return existed;
        }

        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        BigDecimal totalDamage = BigDecimal.ZERO;
        BigDecimal totalLost = BigDecimal.ZERO;
        for (KcgInboundExceptionLineEntity line : abnormal) {
            totalDamage = totalDamage.add(nz(line.getDamageQty()));
            totalLost = totalLost.add(nz(line.getLostQty()));
        }

        KcgInboundExceptionEntity entity = new KcgInboundExceptionEntity();
        entity.setId(RandomUtil.uuId());
        entity.setExceptionNo(nextExceptionNo());
        entity.setBizType(bizType.trim());
        entity.setBizId(bizId.trim());
        entity.setBizNo(bizNo);
        entity.setInboundId(inboundId);
        entity.setInboundNo(inboundNo);
        entity.setWarehouseCode(warehouseCode);
        entity.setWarehouseName(warehouseName);
        entity.setStatus("open");
        entity.setTotalDamageQty(totalDamage);
        entity.setTotalLostQty(totalLost);
        entity.setRemark(remark);
        entity.setCreatorTime(now);
        entity.setCreatorUserId(userId);
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(userId);
        this.save(entity);

        long sort = 1;
        for (KcgInboundExceptionLineEntity src : abnormal) {
            KcgInboundExceptionLineEntity line = new KcgInboundExceptionLineEntity();
            line.setId(RandomUtil.uuId());
            line.setExceptionId(entity.getId());
            line.setProductId(src.getProductId());
            line.setSkuCode(src.getSkuCode());
            line.setProductName(src.getProductName());
            line.setExpectQty(nz(src.getExpectQty()));
            line.setIntactQty(nz(src.getIntactQty()));
            line.setDamageQty(nz(src.getDamageQty()));
            line.setLostQty(nz(src.getLostQty()));
            String resp = StringUtil.isNotEmpty(src.getResponsibility()) ? src.getResponsibility().trim() : "unknown";
            if (!RESP.contains(resp)) {
                resp = "unknown";
            }
            line.setResponsibility(resp);
            line.setReasonCode(src.getReasonCode());
            line.setReasonRemark(src.getReasonRemark());
            line.setEvidenceUrls(src.getEvidenceUrls());
            line.setCreatorTime(now);
            line.setSortCode(sort++);
            lineMapper.insert(line);
        }
        entity.setLines(lineMapper.listByExceptionId(entity.getId()));
        return entity;
    }

    @Override
    @DSTransactional
    public void updateLines(String id, List<Map<String, Object>> patches) {
        KcgInboundExceptionEntity entity = require(id);
        if ("closed".equals(entity.getStatus()) || "cancelled".equals(entity.getStatus())) {
            throw new IllegalArgumentException("已关闭/已作废的异常单不可修改明细");
        }
        if (patches == null || patches.isEmpty()) {
            return;
        }
        List<KcgInboundExceptionLineEntity> lines = lineMapper.listByExceptionId(id);
        Map<String, KcgInboundExceptionLineEntity> byId = new LinkedHashMap<>();
        for (KcgInboundExceptionLineEntity line : lines) {
            byId.put(line.getId(), line);
        }
        for (Map<String, Object> patch : patches) {
            if (patch == null || patch.get("id") == null) {
                continue;
            }
            KcgInboundExceptionLineEntity line = byId.get(String.valueOf(patch.get("id")));
            if (line == null) {
                continue;
            }
            if (patch.containsKey("responsibility")) {
                String resp = str(patch.get("responsibility"));
                if (!RESP.contains(resp)) {
                    throw new IllegalArgumentException("责任方无效：" + resp);
                }
                line.setResponsibility(resp);
            }
            if (patch.containsKey("reasonCode")) {
                line.setReasonCode(str(patch.get("reasonCode")));
            }
            if (patch.containsKey("reasonRemark")) {
                line.setReasonRemark(str(patch.get("reasonRemark")));
            }
            if (patch.containsKey("evidenceUrls")) {
                line.setEvidenceUrls(str(patch.get("evidenceUrls")));
            }
            lineMapper.updateById(line);
        }
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void updateStatus(String id, String status, String handleResult) {
        KcgInboundExceptionEntity entity = require(id);
        if (StringUtil.isEmpty(status) || !STATUSES.contains(status.trim())) {
            throw new IllegalArgumentException("状态无效：" + status);
        }
        String next = status.trim();
        String cur = entity.getStatus();
        if ("closed".equals(cur) || "cancelled".equals(cur)) {
            throw new IllegalArgumentException("当前状态不可再变更：" + cur);
        }
        if ("closed".equals(next)) {
            List<KcgInboundExceptionLineEntity> lines = lineMapper.listByExceptionId(id);
            for (KcgInboundExceptionLineEntity line : lines) {
                if (line == null) {
                    continue;
                }
                if (StringUtil.isEmpty(line.getResponsibility()) || "unknown".equals(line.getResponsibility())) {
                    throw new IllegalArgumentException("关闭前请为所有明细指定责任方（不可为未知）："
                            + nzStr(line.getProductName(), line.getSkuCode()));
                }
            }
        }
        if ("processing".equals(next) && !"open".equals(cur) && !"processing".equals(cur)) {
            throw new IllegalArgumentException("仅待处理可进入处理中");
        }
        entity.setStatus(next);
        if (handleResult != null) {
            entity.setHandleResult(handleResult);
        }
        touch(entity);
        this.updateById(entity);
    }

    private List<KcgInboundExceptionLineEntity> filterAbnormal(List<KcgInboundExceptionLineEntity> lines) {
        List<KcgInboundExceptionLineEntity> result = new ArrayList<>();
        if (lines == null) {
            return result;
        }
        for (KcgInboundExceptionLineEntity line : lines) {
            if (line == null) {
                continue;
            }
            if (nz(line.getDamageQty()).compareTo(BigDecimal.ZERO) > 0
                    || nz(line.getLostQty()).compareTo(BigDecimal.ZERO) > 0) {
                result.add(line);
            }
        }
        return result;
    }

    private String nextExceptionNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = "EXC-" + ym + "-";
        String max = this.baseMapper.findMaxExceptionNoByPrefix(prefix);
        int seq = 1;
        if (StringUtil.isNotEmpty(max) && max.length() > prefix.length()) {
            try {
                seq = Integer.parseInt(max.substring(prefix.length())) + 1;
            } catch (NumberFormatException ignored) {
                seq = 1;
            }
        }
        return prefix + String.format("%04d", seq);
    }

    private KcgInboundExceptionEntity require(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("异常单ID不能为空");
        }
        KcgInboundExceptionEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("异常单不存在");
        }
        return entity;
    }

    private void touch(KcgInboundExceptionEntity entity) {
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private static String str(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private static String nzStr(String a, String b) {
        return StringUtil.isNotEmpty(a) ? a : (b == null ? "" : b);
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        lineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<KcgInboundExceptionLineEntity>()
                .eq(KcgInboundExceptionLineEntity::getExceptionId, id));
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            delete(id);
        }
    }

}
