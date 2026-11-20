package com.kingcmaioa.base.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.BizTodoNotifyLogEntity;
import com.kingcmaioa.base.entity.BizTodoPopupAckEntity;
import com.kingcmaioa.base.entity.BizTodoRuleEntity;
import com.kingcmaioa.base.entity.SystemEntity;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.mapper.BizTodoNotifyLogMapper;
import com.kingcmaioa.base.mapper.BizTodoPopupAckMapper;
import com.kingcmaioa.base.mapper.BizTodoRuleMapper;
import com.kingcmaioa.base.model.ColumnDataModel;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.bizTodo.BizTodoConditionGroup;
import com.kingcmaioa.base.model.bizTodo.BizTodoConditionItem;
import com.kingcmaioa.base.model.bizTodo.BizTodoConditionModel;
import com.kingcmaioa.base.model.bizTodo.BizTodoConsoleVO;
import com.kingcmaioa.base.model.bizTodo.BizTodoDisplayField;
import com.kingcmaioa.base.model.bizTodo.BizTodoNotifyTargetModel;
import com.kingcmaioa.base.model.bizTodo.BizTodoNotifyTimingModel;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalQuery;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalVO;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleForm;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleListVO;
import com.kingcmaioa.base.model.bizTodo.PaginationBizTodo;
import com.kingcmaioa.base.service.BizTodoRuleService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SystemService;
import com.kingcmaioa.constant.MsgSysParam;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.enums.MsgConfigCodeEnum;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.message.service.SendMsgService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.model.authorize.AuthorizeVO;
import com.kingcmaioa.permission.service.AuthorizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.FormDataModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.visual.service.VisualdevApi;
import com.kingcmaioa.exception.DataException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizTodoRuleServiceImpl extends SuperServiceImpl<BizTodoRuleMapper, BizTodoRuleEntity>
        implements BizTodoRuleService {

    private final VisualdevApi visualdevApi;
    private final SendMsgService sendMsgService;
    private final NoticeService noticeService;
    private final BizTodoNotifyLogMapper notifyLogMapper;
    private final BizTodoPopupAckMapper popupAckMapper;
    private final UserService userService;
    private final SystemService systemService;
    private final AuthorizeService authorizeService;

    /** 规则匹配共用线程池，避免每次请求创建/销毁线程 */
    private static final ExecutorService MATCH_POOL = Executors.newFixedThreadPool(
            Math.min(8, Math.max(4, Runtime.getRuntime().availableProcessors())),
            r -> {
                Thread t = new Thread(r, "biz-todo-match");
                t.setDaemon(true);
                return t;
            });

    @Override
    public List<BizTodoRuleListVO> getList(PaginationBizTodo pagination) {
        LambdaQueryWrapper<BizTodoRuleEntity> qw = new LambdaQueryWrapper<>();
        qw.isNull(BizTodoRuleEntity::getDeleteMark);
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            qw.and(w -> w.like(BizTodoRuleEntity::getFullName, pagination.getKeyword())
                    .or()
                    .like(BizTodoRuleEntity::getTag, pagination.getKeyword())
                    .or()
                    .like(BizTodoRuleEntity::getFormName, pagination.getKeyword()));
        }
        if (pagination.getEnabledMark() != null) {
            qw.eq(BizTodoRuleEntity::getEnabledMark, pagination.getEnabledMark());
        }
        if (StringUtil.isNotEmpty(pagination.getSystemId())) {
            qw.eq(BizTodoRuleEntity::getSystemId, pagination.getSystemId());
        }
        qw.orderByAsc(BizTodoRuleEntity::getSortCode).orderByDesc(BizTodoRuleEntity::getCreatorTime);
        List<BizTodoRuleEntity> list = this.list(qw);
        return list.stream().map(this::toListVO).collect(Collectors.toList());
    }

    @Override
    public BizTodoRuleForm getInfo(String id) {
        BizTodoRuleEntity entity = this.getById(id);
        if (entity == null || entity.getDeleteMark() != null) {
            return null;
        }
        return toForm(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void create(BizTodoRuleForm form) {
        validateScopeConfig(form);
        BizTodoRuleEntity entity = fromForm(form);
        fillSystemInfo(entity);
        entity.setId(RandomUtil.uuId());
        if (entity.getEnabledMark() == null) {
            entity.setEnabledMark(1);
        }
        if (entity.getSortCode() == null) {
            entity.setSortCode(0L);
        }
        if (entity.getRiskHigh() == null) {
            entity.setRiskHigh(3);
        }
        if (entity.getRiskMid() == null) {
            entity.setRiskMid(7);
        }
        if (entity.getRiskLow() == null) {
            entity.setRiskLow(15);
        }
        if (entity.getPopupEnabled() == null) {
            entity.setPopupEnabled(1);
        }
        if (StringUtil.isEmpty(entity.getDataScope())) {
            entity.setDataScope("user");
        }
        this.save(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(String id, BizTodoRuleForm form) {
        validateScopeConfig(form);
        BizTodoRuleEntity entity = fromForm(form);
        entity.setId(id);
        fillSystemInfo(entity);
        this.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(String id) {
        this.removeById(id);
    }

    @Override
    public void updateEnabled(String id, Integer enabledMark) {
        BizTodoRuleEntity entity = this.getById(id);
        if (entity == null) {
            return;
        }
        entity.setEnabledMark(enabledMark);
        this.updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copy(String id) {
        BizTodoRuleForm form = getInfo(id);
        if (form == null) {
            return;
        }
        form.setId(null);
        form.setFullName(form.getFullName() + "_副本");
        form.setEnabledMark(0);
        create(form);
    }

    @Override
    public List<Map<String, Object>> preview(String id) {
        BizTodoRuleEntity rule = this.getById(id);
        if (rule == null) {
            return Collections.emptyList();
        }
        return matchItems(rule, UserProvider.getUser()).stream().map(item -> {
            Map<String, Object> m = new HashMap<>(item.getRow() == null ? Collections.emptyMap() : item.getRow());
            m.put("_level", item.getLevel());
            m.put("_remainDays", item.getRemainDays());
            m.put("_dataId", item.getDataId());
            return m;
        }).collect(Collectors.toList());
    }

    @Override
    public BizTodoConsoleVO console() {
        UserInfo userInfo = UserProvider.getUser();
        BizTodoConsoleVO vo = new BizTodoConsoleVO();
        List<BizTodoRuleEntity> rules = listEnabled();
        Map<String, VisualdevEntity> formCache = new ConcurrentHashMap<>();
        Map<String, List<Map<String, Object>>> rowsCache = new ConcurrentHashMap<>();
        List<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>> matched =
                matchRulesParallel(rules, userInfo, userInfo, formCache, rowsCache, null, null);
        for (AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>> entry : matched) {
            BizTodoRuleEntity rule = entry.getKey();
            List<BizTodoConsoleVO.BizTodoItemVO> items = entry.getValue();
            List<BizTodoDisplayField> columns = enrichDisplayFields(
                    rule.getFormId(), parseDisplayFields(rule.getDisplayFields()), formCache);
            for (BizTodoConsoleVO.BizTodoItemVO item : items) {
                slimPortalItemRow(item, columns, rule.getExpireField());
            }
            BizTodoConsoleVO.BizTodoTabVO tab = buildTab(rule, items);
            tab.setColumns(columns);
            vo.getTabs().add(tab);
            vo.setTotal(vo.getTotal() + tab.getTotal());
            vo.setHigh(vo.getHigh() + tab.getHigh());
            vo.setMid(vo.getMid() + tab.getMid());
            vo.setLow(vo.getLow() + tab.getLow());
            if (Objects.equals(rule.getPopupEnabled(), 1)) {
                for (BizTodoConsoleVO.BizTodoItemVO item : items) {
                    if ("high".equals(item.getLevel())) {
                        vo.getPopupItems().add(item);
                    }
                }
            }
        }
        String bizDate = LocalDate.now().toString();
        long ackCount = popupAckMapper.selectCount(new LambdaQueryWrapper<BizTodoPopupAckEntity>()
                .eq(BizTodoPopupAckEntity::getUserId, userInfo.getUserId())
                .eq(BizTodoPopupAckEntity::getBizDate, bizDate));
        vo.setPopupAcked(ackCount > 0);
        return vo;
    }

    @Override
    public BizTodoPortalVO portal(BizTodoPortalQuery query) {
        UserInfo userInfo = UserProvider.getUser();
        AuthorizeVO authorize = loadAuthorizeSafe();
        boolean adminView = isBizTodoAdmin(userInfo, authorize);
        UserInfo scopeUser = adminView ? null : userInfo;
        UserInfo loadUser = userInfo != null && StringUtil.isNotEmpty(userInfo.getUserId())
                ? userInfo : resolveSendUserInfo();
        BizTodoPortalVO vo = new BizTodoPortalVO();
        vo.setViewMode(adminView ? "admin" : "scoped");
        String filterSystemId = query != null ? query.getSystemId() : null;
        String filterLevel = query != null ? query.getLevel() : null;
        String keyword = query != null ? StrUtil.trim(query.getKeyword()) : null;
        if ("all".equalsIgnoreCase(filterLevel)) {
            filterLevel = null;
        }

        Map<String, BizTodoPortalVO.PortalAppGroupVO> groupMap = new LinkedHashMap<>();
        Map<String, Integer> levelCounts = new LinkedHashMap<>();
        levelCounts.put("high", 0);
        levelCounts.put("mid", 0);
        levelCounts.put("low", 0);
        List<BizTodoPortalVO.RuleCountVO> ruleCounts = new ArrayList<>();
        int overdueTotal = 0;
        int dueTodayTotal = 0;

        List<BizTodoRuleEntity> rules = listEnabled();
        // 普通用户：仅展示其有权限进入的应用；管理员/查看全部：不过滤应用
        Set<String> authSystemIds = resolvePortalAuthSystemIds(userInfo, adminView, authorize);
        if (authSystemIds != null) {
            rules = rules.stream()
                    .filter(r -> StringUtil.isNotEmpty(r.getSystemId()) && authSystemIds.contains(r.getSystemId()))
                    .collect(Collectors.toList());
        }
        if (StringUtil.isNotEmpty(filterSystemId)) {
            if (authSystemIds != null && !authSystemIds.contains(filterSystemId)) {
                rules = Collections.emptyList();
            } else {
                rules = rules.stream()
                        .filter(r -> Objects.equals(filterSystemId, r.getSystemId()))
                        .collect(Collectors.toList());
            }
        }
        vo.getSummary().setRuleCount(rules.size());

        // 并行匹配各规则，显著降低门户首屏耗时；同请求内缓存表单配置与表单行数据
        Map<String, VisualdevEntity> formCache = new ConcurrentHashMap<>();
        Map<String, List<Map<String, Object>>> rowsCache = new ConcurrentHashMap<>();
        List<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>> matched =
                matchRulesParallel(rules, scopeUser, loadUser, formCache, rowsCache, filterLevel, keyword);

        for (AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>> entry : matched) {
            BizTodoRuleEntity rule = entry.getKey();
            List<BizTodoConsoleVO.BizTodoItemVO> items = entry.getValue();
            if (items.isEmpty()) {
                continue;
            }
            List<BizTodoDisplayField> columns = enrichDisplayFields(
                    rule.getFormId(), parseDisplayFields(rule.getDisplayFields()), formCache);
            for (BizTodoConsoleVO.BizTodoItemVO item : items) {
                slimPortalItemRow(item, columns, rule.getExpireField());
            }
            BizTodoConsoleVO.BizTodoTabVO tab = buildTab(rule, items);
            tab.setColumns(columns);
            String groupKey = StrUtil.blankToDefault(rule.getSystemId(), "_default");
            BizTodoPortalVO.PortalAppGroupVO group = groupMap.computeIfAbsent(groupKey, k -> {
                BizTodoPortalVO.PortalAppGroupVO g = new BizTodoPortalVO.PortalAppGroupVO();
                g.setSystemId(rule.getSystemId());
                g.setSystemCode(rule.getSystemCode());
                g.setSystemName(StrUtil.blankToDefault(rule.getSystemName(), "未分类应用"));
                return g;
            });
            group.getTabs().add(tab);
            group.setTotal(group.getTotal() + tab.getTotal());
            group.setHigh(group.getHigh() + tab.getHigh());
            group.setMid(group.getMid() + tab.getMid());
            group.setLow(group.getLow() + tab.getLow());

            BizTodoPortalVO.RuleCountVO ruleCount = new BizTodoPortalVO.RuleCountVO();
            ruleCount.setRuleId(rule.getId());
            ruleCount.setRuleName(rule.getFullName());
            ruleCount.setTag(rule.getTag());
            ruleCount.setTotal(tab.getTotal());
            ruleCounts.add(ruleCount);

            for (BizTodoConsoleVO.BizTodoItemVO item : items) {
                levelCounts.merge(item.getLevel(), 1, Integer::sum);
                if (item.getOverdueDays() > 0) {
                    overdueTotal++;
                }
                if (item.getRemainDays() == 0) {
                    dueTodayTotal++;
                }
            }
        }

        vo.setGroups(new ArrayList<>(groupMap.values()));
        vo.getSummary().setAppCount(groupMap.size());
        vo.getSummary().setTotal(levelCounts.values().stream().mapToInt(Integer::intValue).sum());
        vo.getSummary().setHigh(levelCounts.getOrDefault("high", 0));
        vo.getSummary().setMid(levelCounts.getOrDefault("mid", 0));
        vo.getSummary().setLow(levelCounts.getOrDefault("low", 0));
        vo.getSummary().setOverdue(overdueTotal);
        vo.getSummary().setDueToday(dueTodayTotal);

        for (Map.Entry<String, Integer> e : levelCounts.entrySet()) {
            if (e.getValue() <= 0) {
                continue;
            }
            BizTodoPortalVO.LevelCountVO lc = new BizTodoPortalVO.LevelCountVO();
            lc.setLevel(e.getKey());
            lc.setLabel(levelText(e.getKey()));
            lc.setCount(e.getValue());
            vo.getCharts().getByLevel().add(lc);
        }
        for (BizTodoPortalVO.PortalAppGroupVO g : vo.getGroups()) {
            BizTodoPortalVO.AppCountVO ac = new BizTodoPortalVO.AppCountVO();
            ac.setSystemId(g.getSystemId());
            ac.setSystemCode(g.getSystemCode());
            ac.setSystemName(g.getSystemName());
            ac.setTotal(g.getTotal());
            ac.setHigh(g.getHigh());
            ac.setMid(g.getMid());
            ac.setLow(g.getLow());
            vo.getCharts().getByApp().add(ac);
        }
        ruleCounts.sort((a, b) -> Integer.compare(b.getTotal(), a.getTotal()));
        vo.getCharts().setByRule(ruleCounts.stream().limit(10).collect(Collectors.toList()));
        return vo;
    }

    /**
     * 并行匹配规则待办；保持规则原始顺序输出。
     */
    private List<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>> matchRulesParallel(
            List<BizTodoRuleEntity> rules,
            UserInfo scopeUser,
            UserInfo loadUser,
            Map<String, VisualdevEntity> formCache,
            Map<String, List<Map<String, Object>>> rowsCache,
            String filterLevel,
            String keyword) {
        if (CollUtil.isEmpty(rules)) {
            return Collections.emptyList();
        }
        List<CompletableFuture<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>>> futures =
                new ArrayList<>(rules.size());
        for (BizTodoRuleEntity rule : rules) {
            futures.add(CompletableFuture.supplyAsync(() -> {
                List<BizTodoConsoleVO.BizTodoItemVO> items =
                        matchItems(rule, scopeUser, loadUser, formCache, rowsCache);
                items = filterPortalItems(items, filterLevel, keyword);
                return new AbstractMap.SimpleEntry<>(rule, items);
            }, MATCH_POOL));
        }
        List<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>> result =
                new ArrayList<>(rules.size());
        for (CompletableFuture<AbstractMap.SimpleEntry<BizTodoRuleEntity, List<BizTodoConsoleVO.BizTodoItemVO>>> future : futures) {
            try {
                result.add(future.join());
            } catch (Exception e) {
                log.warn("业务待办门户规则匹配失败: {}", e.getMessage());
            }
        }
        return result;
    }

    /** 门户响应保留展示字段及列表富展示附属键（_kingcmaioaId/_name） */
    private void slimPortalItemRow(BizTodoConsoleVO.BizTodoItemVO item, List<BizTodoDisplayField> columns, String expireField) {
        if (item == null || item.getRow() == null || item.getRow().isEmpty()) {
            return;
        }
        Set<String> keep = new LinkedHashSet<>();
        keep.add("id");
        keep.add("f_id");
        if (StringUtil.isNotEmpty(expireField)) {
            keep.add(expireField);
            keep.add(expireField + "_name");
            keep.add(expireField + "_kingcmaioaId");
        }
        if (CollUtil.isNotEmpty(columns)) {
            for (BizTodoDisplayField col : columns) {
                if (col != null && StringUtil.isNotEmpty(col.getVModel())) {
                    String vm = col.getVModel();
                    keep.add(vm);
                    keep.add(vm + "_name");
                    keep.add(vm + "_kingcmaioaId");
                }
            }
        }
        Map<String, Object> slim = new LinkedHashMap<>();
        Map<String, Object> src = item.getRow();
        for (String key : keep) {
            Object val = getField(src, key);
            if (val != null) {
                slim.put(key, val);
            }
        }
        // 兼容大小写不一致的附属键
        if (CollUtil.isNotEmpty(columns)) {
            for (Map.Entry<String, Object> e : src.entrySet()) {
                if (e.getKey() == null || e.getValue() == null) {
                    continue;
                }
                String k = e.getKey();
                for (BizTodoDisplayField col : columns) {
                    if (col == null || StringUtil.isEmpty(col.getVModel())) {
                        continue;
                    }
                    String vm = col.getVModel();
                    if (k.equalsIgnoreCase(vm + "_name") || k.equalsIgnoreCase(vm + "_kingcmaioaId") || k.equalsIgnoreCase(vm)) {
                        slim.putIfAbsent(k, e.getValue());
                    }
                }
            }
        }
        item.setRow(slim);
    }

    private BizTodoConsoleVO.BizTodoTabVO buildTab(BizTodoRuleEntity rule, List<BizTodoConsoleVO.BizTodoItemVO> items) {
        BizTodoConsoleVO.BizTodoTabVO tab = new BizTodoConsoleVO.BizTodoTabVO();
        tab.setRuleId(rule.getId());
        tab.setTag(StringUtil.isNotEmpty(rule.getTag()) ? rule.getTag() : rule.getFullName());
        tab.setFullName(rule.getFullName());
        tab.setFormId(rule.getFormId());
        applyRuleSystem(rule, tab);
        tab.setColumns(parseDisplayFields(rule.getDisplayFields()));
        tab.setItems(items);
        tab.setTotal(items.size());
        tab.setHigh((int) items.stream().filter(i -> "high".equals(i.getLevel())).count());
        tab.setMid((int) items.stream().filter(i -> "mid".equals(i.getLevel())).count());
        tab.setLow((int) items.stream().filter(i -> "low".equals(i.getLevel())).count());
        return tab;
    }

    private List<BizTodoConsoleVO.BizTodoItemVO> filterPortalItems(
            List<BizTodoConsoleVO.BizTodoItemVO> items, String level, String keyword) {
        if (items == null || items.isEmpty()) {
            return Collections.emptyList();
        }
        return items.stream().filter(item -> {
            if (StringUtil.isNotEmpty(level) && !level.equals(item.getLevel())) {
                return false;
            }
            if (StringUtil.isEmpty(keyword)) {
                return true;
            }
            String kw = keyword.toLowerCase();
            if (StrUtil.containsIgnoreCase(item.getTag(), keyword)) {
                return true;
            }
            if (item.getRow() != null) {
                for (Object val : item.getRow().values()) {
                    if (val != null && String.valueOf(val).toLowerCase().contains(kw)) {
                        return true;
                    }
                }
            }
            return false;
        }).collect(Collectors.toList());
    }

    private AuthorizeVO loadAuthorizeSafe() {
        try {
            return authorizeService.getAuthorizeByUser(false);
        } catch (Exception e) {
            log.debug("load authorize for biz todo failed: {}", e.getMessage());
            return null;
        }
    }

    private boolean isBizTodoAdmin(UserInfo userInfo, AuthorizeVO authorize) {
        if (userInfo == null) {
            return false;
        }
        if (Boolean.TRUE.equals(userInfo.getIsAdministrator())) {
            return true;
        }
        try {
            AuthorizeVO auth = authorize != null ? authorize : authorizeService.getAuthorizeByUser(false);
            if (auth != null && CollUtil.isNotEmpty(auth.getButtonList())) {
                return auth.getButtonList().stream()
                        .anyMatch(btn -> "btn_view_all".equals(btn.getEnCode()));
            }
        } catch (Exception e) {
            log.debug("check biz todo portal view-all permission failed: {}", e.getMessage());
        }
        return false;
    }

    /**
     * 门户应用权限：管理员返回 null（不过滤）；普通用户返回有权限的应用 ID 集合。
     */
    private Set<String> resolvePortalAuthSystemIds(UserInfo userInfo, boolean adminView, AuthorizeVO authorize) {
        if (adminView) {
            return null;
        }
        Set<String> ids = new HashSet<>();
        try {
            AuthorizeVO auth = authorize != null ? authorize : authorizeService.getAuthorizeByUser(false);
            if (auth != null && CollUtil.isNotEmpty(auth.getSystemList())) {
                auth.getSystemList().forEach(sys -> {
                    if (sys != null && StringUtil.isNotEmpty(sys.getId())) {
                        // 与 userAuthList 一致：排除主系统
                        if (!Objects.equals(sys.getIsMain(), 1)) {
                            ids.add(sys.getId());
                        }
                    }
                });
            }
        } catch (Exception e) {
            log.warn("resolve portal auth systems failed: {}", e.getMessage());
        }
        return ids;
    }

    private void applyRuleSystem(BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoTabVO tab) {
        tab.setSystemId(rule.getSystemId());
        tab.setSystemCode(rule.getSystemCode());
        tab.setSystemName(rule.getSystemName());
    }

    private void applyRuleSystem(BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoItemVO item) {
        item.setSystemId(rule.getSystemId());
        item.setSystemCode(rule.getSystemCode());
        item.setSystemName(rule.getSystemName());
    }

    private void validateScopeConfig(BizTodoRuleForm form) {
        if (form == null) {
            return;
        }
        String scope = form.getDataScope();
        if (("user".equals(scope) || "organize".equals(scope)) && StringUtil.isEmpty(form.getScopeField())) {
            throw new DataException("数据可见范围为个人或部门时，请选择权限判断字段");
        }
        if (StringUtil.isEmpty(form.getScopeField()) || StringUtil.isEmpty(form.getFormId())) {
            return;
        }
        Set<String> systemFields = new HashSet<>(Arrays.asList(
                "f_creator_user_id", "f_organize_id", "creatorUserId", "organizeId"));
        if (systemFields.contains(form.getScopeField())) {
            return;
        }
        try {
            VisualdevEntity formEntity = visualdevApi.getReleaseInfo(form.getFormId());
            if (formEntity == null) {
                formEntity = visualdevApi.getFormConfig(form.getFormId());
            }
            if (formEntity == null || StringUtil.isEmpty(formEntity.getFormData())) {
                return;
            }
            FormDataModel formDataModel = JsonUtil.getJsonToBean(formEntity.getFormData(), FormDataModel.class);
            if (formDataModel == null || formDataModel.getFields() == null) {
                return;
            }
            List<FieLdsModel> fields = JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class);
            boolean exists = fields.stream().anyMatch(f -> form.getScopeField().equals(f.getVModel())
                    || form.getScopeField().equals(f.getId()));
            if (!exists) {
                throw new DataException("权限判断字段不存在于所选表单");
            }
        } catch (DataException e) {
            throw e;
        } catch (Exception e) {
            log.debug("validate scope field skipped: {}", e.getMessage());
        }
    }

    private void fillSystemInfo(BizTodoRuleEntity entity) {
        if (StringUtil.isEmpty(entity.getSystemId()) && StringUtil.isNotEmpty(entity.getFormId())) {
            resolveSystemFromForm(entity);
        }
        if (StringUtil.isNotEmpty(entity.getSystemId())) {
            SystemEntity sys = systemService.getInfo(entity.getSystemId());
            if (sys != null) {
                entity.setSystemCode(sys.getEnCode());
                if (StringUtil.isEmpty(entity.getSystemName())) {
                    entity.setSystemName(sys.getFullName());
                }
            }
        }
    }

    private void resolveSystemFromForm(BizTodoRuleEntity entity) {
        try {
            VisualdevEntity form = visualdevApi.getReleaseInfo(entity.getFormId());
            if (form == null) {
                form = visualdevApi.getFormConfig(entity.getFormId());
            }
            if (form != null && StringUtil.isNotEmpty(form.getSystemId())) {
                entity.setSystemId(form.getSystemId());
            }
        } catch (Exception e) {
            log.warn("解析表单所属应用失败 formId={}: {}", entity.getFormId(), e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void popupAck() {
        UserInfo userInfo = UserProvider.getUser();
        String bizDate = LocalDate.now().toString();
        long count = popupAckMapper.selectCount(new LambdaQueryWrapper<BizTodoPopupAckEntity>()
                .eq(BizTodoPopupAckEntity::getUserId, userInfo.getUserId())
                .eq(BizTodoPopupAckEntity::getBizDate, bizDate));
        if (count > 0) {
            return;
        }
        BizTodoPopupAckEntity ack = new BizTodoPopupAckEntity();
        ack.setId(RandomUtil.uuId());
        ack.setUserId(userInfo.getUserId());
        ack.setBizDate(bizDate);
        ack.setCreatorTime(new Date());
        ack.setTenantId(userInfo.getTenantId());
        popupAckMapper.insert(ack);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void popupReset() {
        UserInfo userInfo = UserProvider.getUser();
        String bizDate = LocalDate.now().toString();
        popupAckMapper.delete(new LambdaQueryWrapper<BizTodoPopupAckEntity>()
                .eq(BizTodoPopupAckEntity::getUserId, userInfo.getUserId())
                .eq(BizTodoPopupAckEntity::getBizDate, bizDate));
    }

    @Override
    public int scanNotify() {
        List<BizTodoRuleEntity> rules = listEnabled();
        int sent = 0;
        String nowHm = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        for (BizTodoRuleEntity rule : rules) {
            BizTodoNotifyTimingModel timing = parseTiming(rule.getNotifyTimingJson());
            if (timing == null || Boolean.FALSE.equals(timing.getNotifyEnabled())) {
                continue;
            }
            Set<Integer> modes = resolveNotifyModes(rule, timing);
            if (modes.contains(2) && StringUtil.isEmpty(rule.getNotifySendId()) && !modes.contains(1)) {
                continue;
            }
            String sendTime = StrUtil.blankToDefault(timing.getSendTime(), "09:00");
            if (!nowHm.equals(sendTime)) {
                continue;
            }
            int ruleSent = pushMatched(rule, timing, false);
            rule.setLastScanTime(new Date());
            rule.setLastScanCount(ruleSent);
            this.updateById(rule);
            sent += ruleSent;
        }
        return sent;
    }

    @Override
    public int testSend(String id) {
        BizTodoRuleEntity rule = this.getById(id);
        if (rule == null || rule.getDeleteMark() != null) {
            return 0;
        }
        BizTodoNotifyTimingModel timing = parseTiming(rule.getNotifyTimingJson());
        if (timing == null) {
            timing = new BizTodoNotifyTimingModel();
        }
        int ruleSent = pushMatched(rule, timing, true);
        rule.setLastScanTime(new Date());
        rule.setLastScanCount(ruleSent);
        this.updateById(rule);
        return ruleSent;
    }

    /**
     * @param force 测试发送时忽略触发条件/去重，对当前命中项直接推送
     */
    private int pushMatched(BizTodoRuleEntity rule, BizTodoNotifyTimingModel timing, boolean force) {
        List<BizTodoConsoleVO.BizTodoItemVO> items = matchItems(rule, null);
        int ruleSent = 0;
        for (BizTodoConsoleVO.BizTodoItemVO item : items) {
            List<String> triggers;
            if (force) {
                triggers = Collections.singletonList("testSend|" + item.getDataId());
            } else {
                triggers = resolveTriggers(item, timing, rule);
            }
            for (String trigger : triggers) {
                String[] parts = trigger.split("\\|", 2);
                String type = parts[0];
                String key = parts.length > 1 ? parts[1] : "";
                List<String> toUsers = resolveNotifyUsers(rule, timing, item);
                for (String toUser : toUsers) {
                    if (StringUtil.isEmpty(toUser)) {
                        continue;
                    }
                    boolean canSend = force || tryWriteLog(rule.getId(), item.getDataId(), toUser, type, key);
                    if (canSend) {
                        if (force) {
                            // 测试发送也记一笔日志，避免同秒重复刷屏；失败不阻断
                            tryWriteLog(rule.getId(), item.getDataId(), toUser, type, key + "_" + System.currentTimeMillis());
                        }
                        doSend(rule, timing, item, toUser);
                        ruleSent++;
                    }
                }
            }
        }
        return ruleSent;
    }

    private List<BizTodoRuleEntity> listEnabled() {
        return this.list(new LambdaQueryWrapper<BizTodoRuleEntity>()
                .isNull(BizTodoRuleEntity::getDeleteMark)
                .eq(BizTodoRuleEntity::getEnabledMark, 1)
                .orderByAsc(BizTodoRuleEntity::getSortCode));
    }

    private List<BizTodoConsoleVO.BizTodoItemVO> matchItems(BizTodoRuleEntity rule, UserInfo scopeUser) {
        return matchItems(rule, scopeUser, null, null, null);
    }

    private List<BizTodoConsoleVO.BizTodoItemVO> matchItems(
            BizTodoRuleEntity rule,
            UserInfo scopeUser,
            UserInfo loadUser,
            Map<String, VisualdevEntity> formCache) {
        return matchItems(rule, scopeUser, loadUser, formCache, null);
    }

    private List<BizTodoConsoleVO.BizTodoItemVO> matchItems(
            BizTodoRuleEntity rule,
            UserInfo scopeUser,
            UserInfo loadUser,
            Map<String, VisualdevEntity> formCache,
            Map<String, List<Map<String, Object>>> rowsCache) {
        List<Map<String, Object>> rows = loadFormRows(rule, loadUser, formCache, rowsCache);
        BizTodoConditionModel condition = parseCondition(rule.getConditionJson());
        String expireField = StringUtil.isNotEmpty(rule.getExpireField())
                ? rule.getExpireField()
                : (condition != null ? condition.getExpireField() : null);
        List<BizTodoConsoleVO.BizTodoItemVO> result = new ArrayList<>();
        LocalDate today = LocalDate.now();
        int riskLow = rule.getRiskLow() == null ? 15 : rule.getRiskLow();
        for (Map<String, Object> row : rows) {
            if (!matchScope(row, rule, scopeUser)) {
                continue;
            }
            if (!matchCondition(row, condition)) {
                continue;
            }
            Object expireVal = getField(row, expireField);
            LocalDate expireDate = parseDate(expireVal);
            if (expireDate == null) {
                continue;
            }
            int remain = (int) ChronoUnit.DAYS.between(today, expireDate);
            // 超出低风险窗口的不进入待办
            if (remain > riskLow) {
                continue;
            }
            String level = calcLevel(remain, rule);
            if (level == null) {
                continue;
            }
            BizTodoConsoleVO.BizTodoItemVO item = new BizTodoConsoleVO.BizTodoItemVO();
            item.setRuleId(rule.getId());
            item.setTag(StringUtil.isNotEmpty(rule.getTag()) ? rule.getTag() : rule.getFullName());
            item.setFormId(rule.getFormId());
            Object dataIdVal = getField(row, "id");
            if (dataIdVal == null) {
                dataIdVal = getField(row, "f_id");
            }
            item.setDataId(dataIdVal == null ? null : String.valueOf(dataIdVal));
            item.setLevel(level);
            item.setRemainDays(remain);
            item.setOverdueDays(remain < 0 ? -remain : 0);
            item.setExpireDate(expireDate.toString());
            item.setRow(row);
            applyRuleSystem(rule, item);
            result.add(item);
        }
        result.sort((a, b) -> {
            int la = levelWeight(a.getLevel());
            int lb = levelWeight(b.getLevel());
            if (la != lb) {
                return Integer.compare(la, lb);
            }
            return Integer.compare(a.getRemainDays(), b.getRemainDays());
        });
        return result;
    }

    private int levelWeight(String level) {
        if ("high".equals(level)) {
            return 0;
        }
        if ("mid".equals(level)) {
            return 1;
        }
        return 2;
    }

    private String calcLevel(int remain, BizTodoRuleEntity rule) {
        int high = rule.getRiskHigh() == null ? 3 : rule.getRiskHigh();
        int mid = rule.getRiskMid() == null ? 7 : rule.getRiskMid();
        int low = rule.getRiskLow() == null ? 15 : rule.getRiskLow();
        if (remain <= high) {
            return "high";
        }
        if (remain <= mid) {
            return "mid";
        }
        if (remain <= low) {
            return "low";
        }
        return null;
    }

    private List<Map<String, Object>> loadFormRows(BizTodoRuleEntity rule) {
        return loadFormRows(rule, null, null, null);
    }

    private List<Map<String, Object>> loadFormRows(
            BizTodoRuleEntity rule, UserInfo loadUser, Map<String, VisualdevEntity> formCache) {
        return loadFormRows(rule, loadUser, formCache, null);
    }

    private List<Map<String, Object>> loadFormRows(
            BizTodoRuleEntity rule,
            UserInfo loadUser,
            Map<String, VisualdevEntity> formCache,
            Map<String, List<Map<String, Object>>> rowsCache) {
        if (StringUtil.isEmpty(rule.getFormId())) {
            return Collections.emptyList();
        }
        if (rowsCache != null) {
            // 同 formId 只查一次，多规则复用（computeIfAbsent 按 key 串行）
            return rowsCache.computeIfAbsent(rule.getFormId(), id -> fetchFormRows(rule, loadUser, formCache));
        }
        return fetchFormRows(rule, loadUser, formCache);
    }

    private List<Map<String, Object>> fetchFormRows(
            BizTodoRuleEntity rule, UserInfo loadUser, Map<String, VisualdevEntity> formCache) {
        try {
            VisualdevEntity entity;
            if (formCache != null) {
                VisualdevEntity cached = formCache.get(rule.getFormId());
                if (cached != null) {
                    entity = cached;
                } else {
                    entity = loadVisualdevEntity(rule.getFormId());
                    if (entity != null) {
                        formCache.put(rule.getFormId(), entity);
                    }
                }
            } else {
                entity = loadVisualdevEntity(rule.getFormId());
            }
            if (entity == null) {
                return Collections.emptyList();
            }
            VisualDevJsonModel jsonModel = buildVisualJsonModel(entity);
            PaginationModel pagination = new PaginationModel();
            pagination.setCurrentPage(1L);
            // 临期窗口内命中通常远小于全量；过大 pageSize 会拖慢换算与传输
            pagination.setPageSize(400L);
            pagination.setDataType("1");
            UserInfo userInfo = loadUser != null && StringUtil.isNotEmpty(loadUser.getUserId())
                    ? loadUser
                    : resolveSendUserInfo();
            List<Map<String, Object>> list = visualdevApi.getListWithTableList(jsonModel, pagination, userInfo);
            return list == null ? Collections.emptyList() : list;
        } catch (Exception e) {
            log.warn("业务待办加载表单数据失败 formId={}: {}", rule.getFormId(), e.getMessage());
            return Collections.emptyList();
        }
    }

    private VisualdevEntity loadVisualdevEntity(String formId) {
        VisualdevEntity entity = visualdevApi.getReleaseInfo(formId);
        if (entity == null) {
            entity = visualdevApi.getFormConfig(formId);
        }
        return entity;
    }

    private VisualDevJsonModel buildVisualJsonModel(VisualdevEntity entity) {
        VisualDevJsonModel jsonModel = new VisualDevJsonModel();
        if (entity.getColumnData() != null) {
            jsonModel.setColumnData(JsonUtil.getJsonToBean(entity.getColumnData(), ColumnDataModel.class));
        }
        if (entity.getAppColumnData() != null) {
            jsonModel.setAppColumnData(JsonUtil.getJsonToBean(entity.getAppColumnData(), ColumnDataModel.class));
        }
        FormDataModel formDataModel = JsonUtil.getJsonToBean(entity.getFormData(), FormDataModel.class);
        jsonModel.setFormData(formDataModel);
        if (formDataModel != null && formDataModel.getFields() != null) {
            jsonModel.setFormListModels(JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class));
        }
        jsonModel.setVisualTables(JsonUtil.getJsonToList(entity.getVisualTables(), TableModel.class));
        jsonModel.setId(entity.getId());
        jsonModel.setDbLinkId(entity.getDbLinkId());
        jsonModel.setFullName(entity.getFullName());
        jsonModel.setType(entity.getType());
        jsonModel.setWebType(entity.getWebType());
        return jsonModel;
    }

    private boolean matchScope(Map<String, Object> row, BizTodoRuleEntity rule, UserInfo userInfo) {
        if (userInfo == null) {
            return true;
        }
        String dataScope = rule.getDataScope();
        if (StringUtil.isEmpty(dataScope) || "all".equals(dataScope)) {
            return true;
        }
        String scopeField = rule.getScopeField();
        if ("user".equals(dataScope)) {
            if (StringUtil.isNotEmpty(scopeField)) {
                String val = normalizeScopeValue(getField(row, scopeField));
                return StringUtil.isEmpty(val) || Objects.equals(val, userInfo.getUserId());
            }
            String creator = str(getField(row, "f_creator_user_id"));
            if (StringUtil.isEmpty(creator)) {
                creator = str(getField(row, "creatorUserId"));
            }
            if (StringUtil.isEmpty(creator)) {
                creator = str(getField(row, "f_creatoruserid"));
            }
            return StringUtil.isEmpty(creator) || Objects.equals(creator, userInfo.getUserId());
        }
        if ("organize".equals(dataScope)) {
            if (StringUtil.isNotEmpty(scopeField)) {
                String org = normalizeScopeValue(getField(row, scopeField));
                if (StringUtil.isEmpty(org)) {
                    return true;
                }
                if (Objects.equals(org, userInfo.getOrganizeId())) {
                    return true;
                }
                return CollUtil.isNotEmpty(userInfo.getOrganizeIds()) && userInfo.getOrganizeIds().contains(org);
            }
            String org = str(getField(row, "organizeId"));
            if (StringUtil.isEmpty(org)) {
                org = str(getField(row, "f_organize_id"));
            }
            if (StringUtil.isEmpty(org)) {
                return true;
            }
            if (Objects.equals(org, userInfo.getOrganizeId())) {
                return true;
            }
            return CollUtil.isNotEmpty(userInfo.getOrganizeIds()) && userInfo.getOrganizeIds().contains(org);
        }
        return true;
    }

    private String normalizeScopeValue(Object val) {
        if (val == null) {
            return "";
        }
        if (val instanceof Map) {
            Object id = ((Map<?, ?>) val).get("id");
            if (id == null) {
                id = ((Map<?, ?>) val).get("value");
            }
            return id == null ? "" : String.valueOf(id);
        }
        if (val instanceof List) {
            List<?> list = (List<?>) val;
            if (list.isEmpty()) {
                return "";
            }
            return normalizeScopeValue(list.get(0));
        }
        return String.valueOf(val);
    }

    private boolean matchCondition(Map<String, Object> row, BizTodoConditionModel condition) {
        if (condition == null) {
            return true;
        }
        // 新结构：条件组
        if (CollUtil.isNotEmpty(condition.getConditionList())) {
            boolean matchLogicAnd = !"or".equalsIgnoreCase(StrUtil.blankToDefault(condition.getMatchLogic(), "and"));
            boolean groupResult = matchLogicAnd;
            for (BizTodoConditionGroup group : condition.getConditionList()) {
                boolean one = matchConditionGroup(row, group);
                if (matchLogicAnd) {
                    groupResult = groupResult && one;
                    if (!groupResult) {
                        return false;
                    }
                } else {
                    groupResult = groupResult || one;
                    if (groupResult) {
                        return true;
                    }
                }
            }
            return groupResult;
        }
        // 旧扁平结构兼容
        if (StringUtil.isEmpty(condition.getField())) {
            return true;
        }
        return matchLegacyItem(row, condition.getField(), condition.getOp(), condition.getValue());
    }

    private boolean matchConditionGroup(Map<String, Object> row, BizTodoConditionGroup group) {
        if (group == null || CollUtil.isEmpty(group.getGroups())) {
            return true;
        }
        boolean logicAnd = !"or".equalsIgnoreCase(StrUtil.blankToDefault(group.getLogic(), "and"));
        boolean result = logicAnd;
        for (BizTodoConditionItem item : group.getGroups()) {
            boolean one = matchConditionItem(row, item);
            if (logicAnd) {
                result = result && one;
                if (!result) {
                    return false;
                }
            } else {
                result = result || one;
                if (result) {
                    return true;
                }
            }
        }
        return result;
    }

    private boolean matchConditionItem(Map<String, Object> row, BizTodoConditionItem item) {
        if (item == null || StringUtil.isEmpty(item.getField())) {
            return true;
        }
        String symbol = StrUtil.blankToDefault(item.getSymbol(), "==");
        Object raw = getField(row, item.getField());
        String actual = raw == null ? "" : String.valueOf(raw);
        String expect = item.getFieldValue() == null ? "" : String.valueOf(item.getFieldValue());
        switch (symbol) {
            case "<>":
            case "!=":
                return !Objects.equals(actual, expect);
            case "like":
                return actual.contains(expect);
            case "notLike":
                return !actual.contains(expect);
            case ">":
                return compareNumberOrDate(actual, expect) > 0;
            case ">=":
                return compareNumberOrDate(actual, expect) >= 0;
            case "<":
                return compareNumberOrDate(actual, expect) < 0;
            case "<=":
                return compareNumberOrDate(actual, expect) <= 0;
            case "null":
                return raw == null || StringUtil.isEmpty(actual);
            case "notNull":
                return raw != null && StringUtil.isNotEmpty(actual);
            case "==":
            case "=":
            default:
                return Objects.equals(actual, expect);
        }
    }

    private boolean matchLegacyItem(Map<String, Object> row, String field, String op, String value) {
        Object raw = getField(row, field);
        String actual = raw == null ? "" : String.valueOf(raw);
        String expect = value == null ? "" : value;
        String symbol = StrUtil.blankToDefault(op, "eq");
        switch (symbol) {
            case "ne":
                return !Objects.equals(actual, expect);
            case "contains":
                return actual.contains(expect);
            case "gt":
                return compareNumberOrDate(actual, expect) > 0;
            case "gte":
                return compareNumberOrDate(actual, expect) >= 0;
            case "lt":
                return compareNumberOrDate(actual, expect) < 0;
            case "lte":
                return compareNumberOrDate(actual, expect) <= 0;
            case "eq":
            default:
                return Objects.equals(actual, expect);
        }
    }

    private int compareNumberOrDate(String a, String b) {
        try {
            return Double.compare(Double.parseDouble(a), Double.parseDouble(b));
        } catch (Exception ignore) {
            LocalDate da = parseDate(a);
            LocalDate db = parseDate(b);
            if (da != null && db != null) {
                return da.compareTo(db);
            }
            return a.compareTo(b);
        }
    }

    private LocalDate parseDate(Object val) {
        if (val == null) {
            return null;
        }
        if (val instanceof Date) {
            return DateUtil.toLocalDateTime((Date) val).toLocalDate();
        }
        String s = String.valueOf(val).trim();
        if (s.length() >= 10) {
            s = s.substring(0, 10);
        }
        try {
            return LocalDate.parse(s);
        } catch (Exception e) {
            try {
                return DateUtil.parse(s).toLocalDateTime().toLocalDate();
            } catch (Exception ex) {
                return null;
            }
        }
    }

    private Object getField(Map<String, Object> row, String key) {
        if (row == null || StringUtil.isEmpty(key)) {
            return null;
        }
        if (row.containsKey(key)) {
            return row.get(key);
        }
        for (Map.Entry<String, Object> e : row.entrySet()) {
            if (e.getKey() != null && e.getKey().equalsIgnoreCase(key)) {
                return e.getValue();
            }
        }
        return null;
    }

    private String str(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private List<String> resolveTriggers(BizTodoConsoleVO.BizTodoItemVO item, BizTodoNotifyTimingModel timing,
            BizTodoRuleEntity rule) {
        List<String> list = new ArrayList<>();
        List<Integer> daysBefore = timing.getDaysBefore();
        if (CollUtil.isNotEmpty(daysBefore) && daysBefore.contains(item.getRemainDays())) {
            list.add("daysBefore|" + item.getRemainDays());
        }
        if (Boolean.TRUE.equals(timing.getEnterHighPush()) && "high".equals(item.getLevel())) {
            int high = rule.getRiskHigh() == null ? 3 : rule.getRiskHigh();
            if (item.getRemainDays() == high) {
                list.add("enterHigh|" + high);
            }
        }
        return list;
    }

    private List<String> resolveNotifyUsers(BizTodoRuleEntity rule, BizTodoNotifyTimingModel timing,
            BizTodoConsoleVO.BizTodoItemVO item) {
        BizTodoNotifyTargetModel target = timing != null ? timing.getTarget() : null;
        int assigneeType = target != null && target.getAssigneeType() != null ? target.getAssigneeType() : 3;
        LinkedHashSet<String> users = new LinkedHashSet<>();
        switch (assigneeType) {
            case 6: // 指定成员
                users.addAll(splitIds(target != null ? target.getApprovers() : null));
                break;
            case 4: // 表单变量
                if (target != null && StringUtil.isNotEmpty(target.getFormField())) {
                    users.addAll(extractUserIds(getField(item.getRow(), target.getFormField())));
                }
                break;
            case 1: // 上级责任人
                String creator = resolveCreatorUserId(item);
                if (StringUtil.isNotEmpty(creator)) {
                    try {
                        UserEntity user = userService.getInfo(creator);
                        if (user != null && StringUtil.isNotEmpty(user.getManagerId())) {
                            users.add(user.getManagerId());
                        }
                    } catch (Exception e) {
                        log.warn("解析上级责任人失败: {}", e.getMessage());
                    }
                }
                break;
            case 5: // 流程环节 / 数据接口 / 逐级：暂回退创建人，避免漏发
            case 9:
            case 10:
                log.debug("业务待办接收人类型 {} 暂按创建人处理, ruleId={}", assigneeType, rule.getId());
                // fall through
            case 3: // 发起者本人
            default:
                String c = resolveCreatorUserId(item);
                if (StringUtil.isNotEmpty(c)) {
                    users.add(c);
                }
                break;
        }
        if (users.isEmpty()) {
            UserInfo current = UserProvider.getUser();
            if (current != null && StringUtil.isNotEmpty(current.getUserId())) {
                users.add(current.getUserId());
            }
        }
        return new ArrayList<>(users);
    }

    private String resolveCreatorUserId(BizTodoConsoleVO.BizTodoItemVO item) {
        Object u = getField(item.getRow(), "f_creator_user_id");
        if (u == null) {
            u = getField(item.getRow(), "creatorUserId");
        }
        return u == null ? null : String.valueOf(u);
    }

    private List<String> splitIds(String raw) {
        if (StringUtil.isEmpty(raw)) {
            return Collections.emptyList();
        }
        return Arrays.stream(raw.split("[,;]"))
                .map(String::trim)
                .filter(StringUtil::isNotEmpty)
                .collect(Collectors.toList());
    }

    private List<String> extractUserIds(Object val) {
        if (val == null) {
            return Collections.emptyList();
        }
        if (val instanceof List) {
            List<String> list = new ArrayList<>();
            for (Object o : (List<?>) val) {
                list.addAll(extractUserIds(o));
            }
            return list;
        }
        String s = String.valueOf(val).trim();
        if (s.startsWith("[") && s.endsWith("]")) {
            try {
                List<String> arr = JsonUtil.getJsonToList(s, String.class);
                if (arr != null) {
                    return arr.stream().filter(StringUtil::isNotEmpty).collect(Collectors.toList());
                }
            } catch (Exception ignore) {
                // fall through
            }
        }
        // 用户组件可能是 {id,fullName} JSON
        if (s.startsWith("{") && s.contains("id")) {
            try {
                Map<String, Object> map = JsonUtil.stringToMap(s);
                Object id = map.get("id");
                if (id != null) {
                    return Collections.singletonList(String.valueOf(id));
                }
            } catch (Exception ignore) {
                // fall through
            }
        }
        return splitIds(s);
    }

    private Set<Integer> resolveNotifyModes(BizTodoRuleEntity rule, BizTodoNotifyTimingModel timing) {
        Set<Integer> modes = new HashSet<>();
        if (timing != null && CollUtil.isNotEmpty(timing.getNotifyModes())) {
            for (Integer m : timing.getNotifyModes()) {
                if (m != null && (m == 1 || m == 2)) {
                    modes.add(m);
                }
            }
        }
        if (modes.isEmpty()) {
            Integer notifyMode = rule.getNotifyMode() == null ? 1 : rule.getNotifyMode();
            if (notifyMode == 3) {
                modes.add(1);
                modes.add(2);
            } else if (notifyMode == 2) {
                modes.add(2);
            } else {
                modes.add(1);
            }
        }
        return modes;
    }

    private boolean tryWriteLog(String ruleId, String dataId, String userId, String type, String key) {
        String bizDate = LocalDate.now().toString();
        Long exists = notifyLogMapper.selectCount(new LambdaQueryWrapper<BizTodoNotifyLogEntity>()
                .eq(BizTodoNotifyLogEntity::getRuleId, ruleId)
                .eq(BizTodoNotifyLogEntity::getDataId, dataId)
                .eq(BizTodoNotifyLogEntity::getUserId, userId)
                .eq(BizTodoNotifyLogEntity::getTriggerType, type)
                .eq(BizTodoNotifyLogEntity::getTriggerKey, key)
                .eq(BizTodoNotifyLogEntity::getBizDate, bizDate));
        if (exists != null && exists > 0) {
            return false;
        }
        BizTodoNotifyLogEntity logEntity = new BizTodoNotifyLogEntity();
        logEntity.setId(RandomUtil.uuId());
        logEntity.setRuleId(ruleId);
        logEntity.setDataId(dataId);
        logEntity.setUserId(userId);
        logEntity.setTriggerType(type);
        logEntity.setTriggerKey(key);
        logEntity.setBizDate(bizDate);
        logEntity.setCreatorTime(new Date());
        try {
            notifyLogMapper.insert(logEntity);
            return true;
        } catch (Exception e) {
            log.debug("notify log duplicate: {}", e.getMessage());
            return false;
        }
    }

    private void doSend(BizTodoRuleEntity rule, BizTodoNotifyTimingModel timing, BizTodoConsoleVO.BizTodoItemVO item,
            String toUser) {
        Set<Integer> modes = resolveNotifyModes(rule, timing);
        String fullTitle = "【业务待办】" + StrUtil.blankToDefault(rule.getTag(), "") + " 剩余" + item.getRemainDays() + "天";
        // 公众号 thing* 字段上限约 20 字，模板映射常用 @Title
        String wxTitle = truncateWxThing(fullTitle, 20);
        UserInfo userInfo = resolveSendUserInfo();
        String sendTime = DateUtil.format(new Date(), "yyyy年MM月dd日 HH:mm");
        String expireWx = formatWxDateTime(item.getExpireDate());
        Map<String, Object> params = new HashMap<>();
        params.put(MsgSysParam.TITLE, wxTitle);
        params.put(MsgSysParam.CONTENT, fullTitle);
        params.put(MsgSysParam.REMARK, fullTitle);
        params.put(MsgSysParam.SEND_TIME, sendTime);
        params.put("@Title", wxTitle);
        params.put("@Tag", truncateWxThing(StrUtil.blankToDefault(rule.getTag(), "待办"), 20));
        params.put("@RemainDays", String.valueOf(item.getRemainDays()));
        params.put("@ExpireDate", expireWx);
        params.put("@Level", levelText(item.getLevel()));
        params.put(MsgSysParam.CREATOR_USER_NAME,
                StringUtil.isNotEmpty(userInfo.getUserName()) ? userInfo.getUserName() : "系统");
        // 按规则里配置的「参数设置」覆盖/补充（同流程站外）
        applyTemplateParamMapping(timing, params, rule, item, userInfo, fullTitle, wxTitle, sendTime, expireWx);
        if (modes.contains(1)) {
            sendInSite(rule, item, toUser, userInfo);
        }
        if (modes.contains(2) && StringUtil.isNotEmpty(rule.getNotifySendId())) {
            sendOne(rule.getNotifySendId(), toUser, fullTitle, params, userInfo);
        }
    }

    /**
     * 应用业务待办规则中保存的 templateJson 参数映射（结构同流程 NoticeConfig）。
     * field=@Title 等模板逻辑参数；relationField=待办系统变量或表单字段 vModel。
     */
    private void applyTemplateParamMapping(BizTodoNotifyTimingModel timing, Map<String, Object> params,
            BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoItemVO item, UserInfo userInfo, String fullTitle,
            String wxTitle, String sendTime, String expireWx) {
        if (timing == null || timing.getTemplateJson() == null) {
            return;
        }
        List<Map<String, Object>> templates;
        try {
            templates = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(timing.getTemplateJson()));
        } catch (Exception e) {
            log.warn("业务待办参数映射解析失败: {}", e.getMessage());
            return;
        }
        if (CollUtil.isEmpty(templates)) {
            return;
        }
        Map<String, Object> context = buildParamContext(rule, item, userInfo, fullTitle, wxTitle, sendTime, expireWx);
        for (Map<String, Object> tpl : templates) {
            if (tpl == null || tpl.get("paramJson") == null) {
                continue;
            }
            List<Map<String, Object>> paramJson;
            try {
                paramJson = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(tpl.get("paramJson")));
            } catch (Exception e) {
                continue;
            }
            if (CollUtil.isEmpty(paramJson)) {
                continue;
            }
            for (Map<String, Object> p : paramJson) {
                if (p == null) {
                    continue;
                }
                String field = str(p.get("field"));
                String relation = str(p.get("relationField"));
                String msgTplId = str(p.get("msgTemplateId"));
                if (StringUtil.isEmpty(field) || StringUtil.isEmpty(relation)) {
                    continue;
                }
                Object val = resolveParamValue(relation, context);
                if (val == null) {
                    continue;
                }
                // 微信 thing* 长度保护
                if (MsgSysParam.TITLE.equals(field) || "@Title".equals(field) || "@Tag".equals(field)) {
                    val = truncateWxThing(String.valueOf(val), 20);
                }
                params.put(field, val);
                if (StringUtil.isNotEmpty(msgTplId)) {
                    params.put(msgTplId + field, val);
                }
            }
        }
    }

    private Map<String, Object> buildParamContext(BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoItemVO item,
            UserInfo userInfo, String fullTitle, String wxTitle, String sendTime, String expireWx) {
        Map<String, Object> ctx = new HashMap<>();
        ctx.put(MsgSysParam.TITLE, wxTitle);
        ctx.put("@Title", wxTitle);
        ctx.put(MsgSysParam.CONTENT, fullTitle);
        ctx.put("@Content", fullTitle);
        ctx.put(MsgSysParam.REMARK, fullTitle);
        ctx.put("@Remark", fullTitle);
        ctx.put(MsgSysParam.SEND_TIME, sendTime);
        ctx.put("@SendTime", sendTime);
        ctx.put("@Tag", StrUtil.blankToDefault(rule.getTag(), "待办"));
        ctx.put("@RemainDays", String.valueOf(item.getRemainDays()));
        ctx.put("@ExpireDate", expireWx);
        ctx.put("@Level", levelText(item.getLevel()));
        ctx.put(MsgSysParam.CREATOR_USER_NAME,
                userInfo != null && StringUtil.isNotEmpty(userInfo.getUserName()) ? userInfo.getUserName() : "系统");
        ctx.put("@CreatorUserName", ctx.get(MsgSysParam.CREATOR_USER_NAME));
        if (item.getRow() != null) {
            for (Map.Entry<String, Object> e : item.getRow().entrySet()) {
                if (e.getKey() != null) {
                    ctx.put(e.getKey(), e.getValue());
                }
            }
        }
        return ctx;
    }

    private Object resolveParamValue(String relationField, Map<String, Object> context) {
        if (StringUtil.isEmpty(relationField) || context == null) {
            return null;
        }
        if (context.containsKey(relationField)) {
            Object v = context.get(relationField);
            if (v != null && !(v instanceof Map) && !(v instanceof List)) {
                return v;
            }
            String formatted = formatDisplayValue(v);
            return StringUtil.isEmpty(formatted) ? v : formatted;
        }
        // 表单字段可能大小写/前缀不一致
        Object fromRow = getField(context, relationField);
        if (fromRow != null) {
            String formatted = formatDisplayValue(fromRow);
            return StringUtil.isEmpty(formatted) ? fromRow : formatted;
        }
        return null;
    }

    /**
     * 站内信：按「表单消息」(type=5) 发送，body 携带 formTemplateId/formDataId，前端点击可直接打开对应数据。
     */
    private void sendInSite(BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoItemVO item, String toUser,
            UserInfo userInfo) {
        String title = buildInSiteTitle(rule, item);
        if (StringUtil.isEmpty(item.getFormId()) || StringUtil.isEmpty(item.getDataId())
                || "null".equals(item.getDataId())) {
            // 无数据标识时退回系统公告模板（仅通知，不可跳转）
            Map<String, Object> params = new HashMap<>();
            params.put(MsgSysParam.TITLE, title);
            params.put(MsgSysParam.CONTENT, title);
            sendOne(MsgConfigCodeEnum.NOTICE.get(), toUser, title, params, userInfo);
            return;
        }
        try {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("formTemplateId", item.getFormId());
            body.put("formDataId", item.getDataId());
            body.put("formId", item.getFormId());
            body.put("dataId", item.getDataId());
            body.put("bizTodo", 1);
            body.put("ruleId", rule.getId());
            body.put("tag", rule.getTag());
            body.put("level", item.getLevel());
            body.put("remainDays", item.getRemainDays());
            body.put("overdueDays", item.getOverdueDays());
            body.put("expireDate", item.getExpireDate());
            body.put("systemId", rule.getSystemId());
            body.put("systemCode", rule.getSystemCode());
            body.put("systemName", rule.getSystemName());
            noticeService.sentMessage(Collections.singletonList(toUser), title, JsonUtil.getObjectToString(body),
                    userInfo, MessageTypeEnum.SYS_MESSAGE.getCode(), BusinessCategoryEnum.FORM.getType(),
                    BusinessCategoryEnum.PREFIX_FORM);
        } catch (Exception e) {
            log.warn("业务待办站内信推送失败 toUser={}: {}", toUser, e.getMessage(), e);
        }
    }

    /** 标题带上标签、剩余天数、紧急度及展示字段摘要，便于一眼识别是哪条数据 */
    private String buildInSiteTitle(BizTodoRuleEntity rule, BizTodoConsoleVO.BizTodoItemVO item) {
        StringBuilder sb = new StringBuilder();
        sb.append("【业务待办】");
        sb.append(StrUtil.blankToDefault(rule.getTag(),
                StrUtil.blankToDefault(rule.getFullName(), rule.getFormName())));
        if (item.getOverdueDays() > 0) {
            sb.append(" · 逾期").append(item.getOverdueDays()).append("天");
        } else {
            sb.append(" · 剩余").append(item.getRemainDays()).append("天");
        }
        sb.append(" · ").append(levelText(item.getLevel()));
        List<BizTodoDisplayField> fields = parseDisplayFields(rule.getDisplayFields());
        int appended = 0;
        if (CollUtil.isNotEmpty(fields) && item.getRow() != null) {
            for (BizTodoDisplayField field : fields) {
                if (field == null || StringUtil.isEmpty(field.getVModel())) {
                    continue;
                }
                Object val = getField(item.getRow(), field.getVModel());
                String text = formatDisplayValue(val);
                if (StringUtil.isEmpty(text)) {
                    continue;
                }
                String label = StrUtil.blankToDefault(field.getLabel(), field.getVModel());
                sb.append(" · ").append(label).append('：').append(truncateWxThing(text, 24));
                if (++appended >= 2) {
                    break;
                }
            }
        }
        return truncateWxThing(sb.toString(), 120);
    }

    private static String formatDisplayValue(Object val) {
        if (val == null) {
            return "";
        }
        if (val instanceof Map) {
            Object name = ((Map<?, ?>) val).get("fullName");
            if (name == null) {
                name = ((Map<?, ?>) val).get("name");
            }
            if (name != null) {
                return String.valueOf(name);
            }
        }
        if (val instanceof List) {
            List<?> list = (List<?>) val;
            if (list.isEmpty()) {
                return "";
            }
            Object first = list.get(0);
            if (first instanceof Map) {
                Object name = ((Map<?, ?>) first).get("fullName");
                if (name == null) {
                    name = ((Map<?, ?>) first).get("name");
                }
                if (name != null) {
                    return String.valueOf(name);
                }
            }
            return String.valueOf(first);
        }
        String s = String.valueOf(val).trim();
        return "null".equalsIgnoreCase(s) ? "" : s;
    }

    private void sendOne(String templateId, String toUser, String title, Map<String, Object> params, UserInfo userInfo) {
        try {
            SentMessageForm form = new SentMessageForm();
            form.setTemplateId(templateId);
            form.setToUserIds(Collections.singletonList(toUser));
            form.setTitle(title);
            form.setContent(title);
            form.setUserInfo(userInfo != null ? userInfo : resolveSendUserInfo());
            form.setParameterMap(new HashMap<>(params));
            List<String> errs = sendMsgService.sendMessage(form);
            if (CollUtil.isNotEmpty(errs)) {
                log.warn("业务待办推送失败 templateId={}, toUser={}, errs={}", templateId, toUser, errs);
            }
        } catch (Exception e) {
            log.warn("业务待办推送异常 templateId={}, toUser={}: {}", templateId, toUser, e.getMessage(), e);
        }
    }

    /**
     * 定时任务无登录态时补齐系统用户，保证站外公众号链路（模板参数、短链 token）可用。
     */
    private UserInfo resolveSendUserInfo() {
        UserInfo current = UserProvider.getUser();
        if (current != null && StringUtil.isNotEmpty(current.getUserId())) {
            return current;
        }
        try {
            UserEntity admin = userService.getUserByAccount(Constants.ADMIN_KEY);
            if (admin != null) {
                try {
                    AuthUtil.loginTempUser(admin.getId(), null, true);
                    UserInfo logged = UserProvider.getUser();
                    if (logged != null && StringUtil.isNotEmpty(logged.getUserId())) {
                        return logged;
                    }
                } catch (Exception e) {
                    log.debug("业务待办临时登录系统用户失败，回退本地用户: {}", e.getMessage());
                }
                UserInfo ui = new UserInfo();
                ui.setUserId(admin.getId());
                ui.setId(admin.getId());
                ui.setUserName(StringUtil.isNotEmpty(admin.getRealName()) ? admin.getRealName() : "系统");
                ui.setUserAccount(admin.getAccount());
                ui.setOrganizeId(admin.getOrganizeId());
                UserProvider.setLocalLoginUser(ui);
                return ui;
            }
        } catch (Exception e) {
            log.warn("业务待办解析系统用户失败: {}", e.getMessage());
        }
        UserInfo fallback = new UserInfo();
        fallback.setUserId(Constants.ADMIN_KEY);
        fallback.setId(Constants.ADMIN_KEY);
        fallback.setUserName("系统");
        return fallback;
    }

    private static String truncateWxThing(String text, int max) {
        if (text == null) {
            return "";
        }
        String t = text.trim();
        if (t.length() <= max) {
            return t;
        }
        return t.substring(0, Math.max(0, max - 1)) + "…";
    }

    private static String formatWxDateTime(String expireDate) {
        if (StringUtil.isEmpty(expireDate)) {
            return DateUtil.format(new Date(), "yyyy年MM月dd日 HH:mm");
        }
        try {
            LocalDate d = LocalDate.parse(expireDate.length() >= 10 ? expireDate.substring(0, 10) : expireDate);
            return d.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日")) + " 00:00";
        } catch (Exception e) {
            return expireDate;
        }
    }

    private static String levelText(String level) {
        if ("high".equals(level)) {
            return "高危";
        }
        if ("mid".equals(level)) {
            return "中";
        }
        if ("low".equals(level)) {
            return "低";
        }
        return StrUtil.blankToDefault(level, "-");
    }

    private BizTodoRuleListVO toListVO(BizTodoRuleEntity entity) {
        // displayFields 在实体为 JSON 字符串、在 VO 为 List，不能用 JsonUtil 整对象转换（fastjson2 会抛 not support input）
        BizTodoRuleListVO vo = BeanUtil.copyProperties(entity, BizTodoRuleListVO.class, "displayFields");
        vo.setDisplayFields(parseDisplayFields(entity.getDisplayFields()));
        return vo;
    }

    private BizTodoRuleForm toForm(BizTodoRuleEntity entity) {
        BizTodoRuleForm form = BeanUtil.copyProperties(entity, BizTodoRuleForm.class, "displayFields", "condition", "notifyTiming");
        form.setDisplayFields(parseDisplayFields(entity.getDisplayFields()));
        form.setCondition(normalizeCondition(parseCondition(entity.getConditionJson())));
        BizTodoNotifyTimingModel timing = parseTiming(entity.getNotifyTimingJson());
        form.setNotifyTiming(timing);
        if (form.getNotifyMode() == null) {
            form.setNotifyMode(StringUtil.isNotEmpty(entity.getNotifySendId()) ? 2 : 1);
        }
        // 回填多选消息类型
        if (timing != null && CollUtil.isNotEmpty(timing.getNotifyModes())) {
            form.setNotifyModes(timing.getNotifyModes());
            form.setNotifyMode(encodeNotifyMode(timing.getNotifyModes()));
        } else {
            form.setNotifyModes(decodeNotifyModes(form.getNotifyMode()));
        }
        if (timing != null && timing.getTarget() == null) {
            BizTodoNotifyTargetModel target = new BizTodoNotifyTargetModel();
            target.setAssigneeType(3);
            timing.setTarget(target);
        }
        return form;
    }

    private BizTodoRuleEntity fromForm(BizTodoRuleForm form) {
        BizTodoRuleEntity entity = BeanUtil.copyProperties(form, BizTodoRuleEntity.class, "displayFields", "condition", "notifyTiming", "notifyModes");
        List<Integer> modes = form.getNotifyModes();
        if (CollUtil.isEmpty(modes) && form.getNotifyTiming() != null) {
            modes = form.getNotifyTiming().getNotifyModes();
        }
        if (CollUtil.isEmpty(modes)) {
            modes = decodeNotifyModes(form.getNotifyMode() == null ? 1 : form.getNotifyMode());
        }
        entity.setNotifyMode(encodeNotifyMode(modes));
        if (!modes.contains(2)) {
            entity.setNotifySendId(null);
            entity.setNotifySendName(null);
        }
        if (form.getDisplayFields() != null) {
            List<BizTodoDisplayField> fields = new ArrayList<>();
            int i = 0;
            for (BizTodoDisplayField f : form.getDisplayFields()) {
                if (f == null) {
                    continue;
                }
                BizTodoDisplayField nf = new BizTodoDisplayField();
                nf.setVModel(StrUtil.blankToDefault(f.getVModel(), null));
                nf.setLabel(f.getLabel());
                nf.setSort(f.getSort() != null ? f.getSort() : i);
                nf.setKingcmaioaKey(f.getKingcmaioaKey());
                nf.setOptions(f.getOptions());
                nf.setProps(f.getProps());
                if (StringUtil.isNotEmpty(nf.getVModel())) {
                    fields.add(nf);
                    i++;
                }
            }
            entity.setDisplayFields(JsonUtil.getObjectToString(fields));
        }
        if (form.getCondition() != null) {
            BizTodoConditionModel normalized = normalizeCondition(form.getCondition());
            BizTodoConditionModel toSave = new BizTodoConditionModel();
            toSave.setMatchLogic(StrUtil.blankToDefault(normalized.getMatchLogic(), "and"));
            toSave.setConditionList(normalized.getConditionList() == null ? new ArrayList<>() : normalized.getConditionList());
            entity.setConditionJson(JsonUtil.getObjectToString(toSave));
            if (StringUtil.isEmpty(entity.getExpireField()) && StringUtil.isNotEmpty(normalized.getExpireField())) {
                entity.setExpireField(normalized.getExpireField());
            }
        }
        if (form.getNotifyTiming() != null) {
            BizTodoNotifyTimingModel timing = form.getNotifyTiming();
            timing.setNotifyModes(modes);
            if (timing.getTarget() == null) {
                BizTodoNotifyTargetModel target = new BizTodoNotifyTargetModel();
                target.setAssigneeType(3);
                timing.setTarget(target);
            }
            entity.setNotifyTimingJson(JsonUtil.getObjectToString(timing));
        }
        return entity;
    }

    private List<Integer> decodeNotifyModes(Integer notifyMode) {
        List<Integer> modes = new ArrayList<>();
        int m = notifyMode == null ? 1 : notifyMode;
        if (m == 3) {
            modes.add(1);
            modes.add(2);
        } else if (m == 2) {
            modes.add(2);
        } else {
            modes.add(1);
        }
        return modes;
    }

    private Integer encodeNotifyMode(List<Integer> modes) {
        boolean in = modes != null && modes.contains(1);
        boolean out = modes != null && modes.contains(2);
        if (in && out) {
            return 3;
        }
        if (out) {
            return 2;
        }
        return 1;
    }

    private BizTodoConditionModel normalizeCondition(BizTodoConditionModel condition) {
        if (condition == null) {
            BizTodoConditionModel empty = new BizTodoConditionModel();
            empty.setMatchLogic("and");
            empty.setConditionList(new ArrayList<>());
            return empty;
        }
        if (CollUtil.isNotEmpty(condition.getConditionList())) {
            if (StringUtil.isEmpty(condition.getMatchLogic())) {
                condition.setMatchLogic("and");
            }
            return condition;
        }
        // 旧扁平 → 单组
        if (StringUtil.isNotEmpty(condition.getField())) {
            BizTodoConditionItem item = new BizTodoConditionItem();
            item.setField(condition.getField());
            item.setSymbol(mapLegacyOp(condition.getOp()));
            item.setFieldValueType(1);
            item.setFieldValue(condition.getValue());
            BizTodoConditionGroup group = new BizTodoConditionGroup();
            group.setLogic("and");
            group.setGroups(Collections.singletonList(item));
            condition.setMatchLogic("and");
            condition.setConditionList(Collections.singletonList(group));
        } else if (condition.getConditionList() == null) {
            condition.setConditionList(new ArrayList<>());
            condition.setMatchLogic("and");
        }
        return condition;
    }

    private String mapLegacyOp(String op) {
        if (StringUtil.isEmpty(op)) {
            return "==";
        }
        switch (op) {
            case "ne":
                return "<>";
            case "contains":
                return "like";
            case "gt":
                return ">";
            case "gte":
                return ">=";
            case "lt":
                return "<";
            case "lte":
                return "<=";
            case "eq":
            default:
                return "==";
        }
    }

    private List<BizTodoDisplayField> parseDisplayFields(String json) {
        if (StringUtil.isEmpty(json)) {
            return new ArrayList<>();
        }
        return JsonUtil.getJsonToList(json, BizTodoDisplayField.class);
    }

    /**
     * 按表单设计补齐展示列的控件类型/选项，使待办列表与在线表单列表渲染一致。
     * 普通用户无表单设计权限时，也依赖本方法返回 kingcmaioaKey/options。
     */
    private List<BizTodoDisplayField> enrichDisplayFields(
            String formId, List<BizTodoDisplayField> columns, Map<String, VisualdevEntity> formCache) {
        if (CollUtil.isEmpty(columns)) {
            return columns == null ? new ArrayList<>() : columns;
        }
        Map<String, FieLdsModel> fieldMap = loadFormFieldMap(formId, formCache);
        for (BizTodoDisplayField col : columns) {
            if (col == null || StringUtil.isEmpty(col.getVModel())) {
                continue;
            }
            // 系统字段兜底（与表单列表系统列一致）
            if (StringUtil.isEmpty(col.getKingcmaioaKey())) {
                String vm = col.getVModel();
                if ("f_creator_user_id".equals(vm) || "creatorUserId".equals(vm) || "creatorUser".equals(vm)) {
                    col.setKingcmaioaKey("createUser");
                } else if ("f_last_modify_user_id".equals(vm) || "lastModifyUserId".equals(vm) || "lastModifyUser".equals(vm)) {
                    col.setKingcmaioaKey("modifyUser");
                }
            }
            FieLdsModel design = resolveDesignField(fieldMap, col.getVModel());
            if (design == null) {
                continue;
            }
            String key = design.getConfig() != null ? design.getConfig().getKingcmaioaKey() : null;
            if (StringUtil.isEmpty(col.getKingcmaioaKey()) && StringUtil.isNotEmpty(key)) {
                col.setKingcmaioaKey(key);
            }
            // select/radio/checkbox：尽量带上选项（含颜色），与 TableList 一致
            String renderKey = StringUtil.isNotEmpty(col.getKingcmaioaKey()) ? col.getKingcmaioaKey() : key;
            if ("select".equals(renderKey) || "radio".equals(renderKey) || "checkbox".equals(renderKey)) {
                Object opt = resolveFieldOptions(design);
                if (opt != null && (col.getOptions() == null || isEmptyOptions(col.getOptions()))) {
                    col.setOptions(opt);
                }
            } else if (col.getOptions() == null) {
                Object opt = resolveFieldOptions(design);
                if (opt != null) {
                    col.setOptions(opt);
                }
            }
            if (col.getProps() == null && design.getProps() != null) {
                col.setProps(design.getProps());
            }
            if ("slider".equals(renderKey)) {
                enrichSliderStyle(col, design);
            }
        }
        return columns;
    }

    /** 从表单设计补齐进度条样式，与 TableList / kingcmaioa-slider 一致 */
    private void enrichSliderStyle(BizTodoDisplayField col, FieLdsModel design) {
        if (col == null || design == null) {
            return;
        }
        try {
            com.alibaba.fastjson2.JSONObject obj = JSON.parseObject(JsonUtil.getObjectToString(design));
            if (obj == null) {
                return;
            }
            if (col.getMin() == null && obj.get("min") != null) {
                col.setMin(obj.getInteger("min"));
            }
            if (col.getMax() == null && obj.get("max") != null) {
                col.setMax(obj.getInteger("max"));
            }
            if (col.getStep() == null && obj.get("step") != null) {
                col.setStep(obj.getInteger("step"));
            }
            if (StringUtil.isEmpty(col.getActiveColor()) && StringUtil.isNotEmpty(obj.getString("activeColor"))) {
                col.setActiveColor(obj.getString("activeColor"));
            }
            if (StringUtil.isEmpty(col.getTrackColor()) && StringUtil.isNotEmpty(obj.getString("trackColor"))) {
                col.setTrackColor(obj.getString("trackColor"));
            }
            if (StringUtil.isEmpty(col.getTextColor()) && StringUtil.isNotEmpty(obj.getString("textColor"))) {
                col.setTextColor(obj.getString("textColor"));
            }
            if (col.getShowPercent() == null && obj.get("showPercent") != null) {
                col.setShowPercent(obj.getBoolean("showPercent"));
            }
            if (col.getBarHeight() == null && obj.get("barHeight") != null) {
                col.setBarHeight(obj.getInteger("barHeight"));
            }
        } catch (Exception ignore) {
            // keep defaults on FE
        }
    }

    private boolean isEmptyOptions(Object options) {
        if (options == null) {
            return true;
        }
        if (options instanceof Collection) {
            return ((Collection<?>) options).isEmpty();
        }
        if (options instanceof Object[]) {
            return ((Object[]) options).length == 0;
        }
        String s = String.valueOf(options).trim();
        return s.isEmpty() || "[]".equals(s) || "null".equalsIgnoreCase(s);
    }

    private FieLdsModel resolveDesignField(Map<String, FieLdsModel> fieldMap, String vModel) {
        if (fieldMap == null || fieldMap.isEmpty() || StringUtil.isEmpty(vModel)) {
            return null;
        }
        FieLdsModel hit = fieldMap.get(vModel);
        if (hit != null) {
            return hit;
        }
        // 大小写不敏感兜底
        for (Map.Entry<String, FieLdsModel> e : fieldMap.entrySet()) {
            if (e.getKey() != null && e.getKey().equalsIgnoreCase(vModel)) {
                return e.getValue();
            }
        }
        return null;
    }

    private Object resolveFieldOptions(FieLdsModel design) {
        if (design == null) {
            return null;
        }
        if (StringUtil.isNotEmpty(design.getOptions())) {
            try {
                return JSON.parse(design.getOptions());
            } catch (Exception e) {
                try {
                    return JsonUtil.getJsonToList(design.getOptions(), Map.class);
                } catch (Exception ignore) {
                    return null;
                }
            }
        }
        // 部分表单 options 以对象序列化，尝试从整字段 JSON 再取一次
        try {
            String raw = JsonUtil.getObjectToString(design);
            com.alibaba.fastjson2.JSONObject obj = JSON.parseObject(raw);
            if (obj != null && obj.get("options") != null) {
                return obj.get("options");
            }
        } catch (Exception ignore) {
            // keep null
        }
        return null;
    }

    private Map<String, FieLdsModel> loadFormFieldMap(String formId, Map<String, VisualdevEntity> formCache) {
        Map<String, FieLdsModel> map = new HashMap<>();
        if (StringUtil.isEmpty(formId)) {
            return map;
        }
        try {
            VisualdevEntity entity = null;
            if (formCache != null) {
                entity = formCache.get(formId);
            }
            if (entity == null) {
                entity = loadVisualdevEntity(formId);
                if (entity != null && formCache != null) {
                    formCache.put(formId, entity);
                }
            }
            if (entity == null || StringUtil.isEmpty(entity.getFormData())) {
                return map;
            }
            FormDataModel formDataModel = JsonUtil.getJsonToBean(entity.getFormData(), FormDataModel.class);
            if (formDataModel == null || formDataModel.getFields() == null) {
                return map;
            }
            walkFormFields(JsonUtil.getJsonToList(formDataModel.getFields(), FieLdsModel.class), map);
        } catch (Exception e) {
            log.debug("load form field map failed formId={}: {}", formId, e.getMessage());
        }
        return map;
    }

    private void walkFormFields(List<FieLdsModel> fields, Map<String, FieLdsModel> map) {
        if (CollUtil.isEmpty(fields)) {
            return;
        }
        for (FieLdsModel field : fields) {
            if (field == null) {
                continue;
            }
            if (StringUtil.isNotEmpty(field.getVModel())) {
                map.put(field.getVModel(), field);
            }
            if (StringUtil.isNotEmpty(field.getId())) {
                map.putIfAbsent(field.getId(), field);
            }
            if (field.getConfig() != null && CollUtil.isNotEmpty(field.getConfig().getChildren())) {
                walkFormFields(field.getConfig().getChildren(), map);
            }
        }
    }

    private BizTodoConditionModel parseCondition(String json) {
        if (StringUtil.isEmpty(json)) {
            return null;
        }
        return JsonUtil.getJsonToBean(json, BizTodoConditionModel.class);
    }

    private BizTodoNotifyTimingModel parseTiming(String json) {
        if (StringUtil.isEmpty(json)) {
            return new BizTodoNotifyTimingModel();
        }
        return JsonUtil.getJsonToBean(json, BizTodoNotifyTimingModel.class);
    }
}
