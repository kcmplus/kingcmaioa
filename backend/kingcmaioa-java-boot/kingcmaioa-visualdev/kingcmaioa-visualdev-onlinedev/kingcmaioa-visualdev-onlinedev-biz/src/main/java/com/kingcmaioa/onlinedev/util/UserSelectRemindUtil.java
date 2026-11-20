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
package com.kingcmaioa.onlinedev.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.BusinessCategoryEntity;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.service.BusinessCategoryService;
import com.kingcmaioa.base.util.DateTimeFormatConstant;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import com.kingcmaioa.message.enums.MessageTypeEnum;
import com.kingcmaioa.message.service.NoticeService;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.FormEnum;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 用户选择「是否提醒」：表单新增成功后向被选用户发送站内消息（飞书由站内镜像通道发卡片）。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UserSelectRemindUtil {

    private static final int SUMMARY_FIELD_LIMIT = 6;

    private static final int SUMMARY_VALUE_MAX = 80;

    private final NoticeService noticeService;

    private final OnlineSwapDataUtils onlineSwapDataUtils;

    private final BusinessCategoryService businessCategoryService;

    private final UserService userService;

    private final OrganizeService organizeService;

    private final FormNotifyAccessHelper formNotifyAccessHelper;

    /**
     * 新增成功后提醒（异常仅记日志，不影响主流程）。
     */
    public void remindAfterCreate(VisualdevEntity visualdevEntity, List<FieLdsModel> formFields,
            List<FormAllModel> formAllModel, Map<String, Object> dataMap, String dataId) {
        try {
            if (visualdevEntity == null || StringUtil.isEmpty(dataId) || dataMap == null) {
                log.warn("用户选择提醒跳过：参数不完整 modelId={}, dataId={}",
                        visualdevEntity != null ? visualdevEntity.getId() : null, dataId);
                return;
            }
            Map<String, Object> dataCopy = new LinkedHashMap<>(dataMap);
            List<FieLdsModel> fieldsCopy = formFields == null ? new ArrayList<>() : new ArrayList<>(formFields);
            List<FormAllModel> allModelCopy = formAllModel == null ? new ArrayList<>() : new ArrayList<>(formAllModel);
            String modelId = visualdevEntity.getId();
            String formName = StringUtil.isNotEmpty(visualdevEntity.getFullName()) ? visualdevEntity.getFullName()
                    : "表单";
            UserInfo userInfo = UserProvider.getUser();

            // 必须在当前请求线程发送，保留租户/用户上下文；异步线程池会丢 ThreadLocal
            Runnable task = () -> doRemind(modelId, formName, fieldsCopy, allModelCopy, dataCopy, dataId, userInfo);
            if (TransactionSynchronizationManager.isSynchronizationActive()) {
                TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        task.run();
                    }
                });
            } else {
                task.run();
            }
        } catch (Exception e) {
            log.warn("用户选择提醒调度失败 modelId={}, dataId={}: {}",
                    visualdevEntity != null ? visualdevEntity.getId() : null, dataId, e.getMessage(), e);
        }
    }

    private void doRemind(String modelId, String formName, List<FieLdsModel> formFields,
            List<FormAllModel> formAllModel, Map<String, Object> dataMap, String dataId, UserInfo userInfo) {
        try {
            Set<String> toUserIds = collectRemindUserIds(formFields, formAllModel, dataMap);
            log.info("用户选择提醒收件人 modelId={}, dataId={}, users={}", modelId, dataId, toUserIds);
            if (toUserIds.isEmpty()) {
                log.warn("用户选择提醒未找到收件人 modelId={}, dataId={}, dataKeys={}", modelId, dataId,
                        dataMap.keySet());
                return;
            }

            String creatorName = userInfo != null && StringUtil.isNotEmpty(userInfo.getUserName())
                    ? userInfo.getUserName()
                    : "";
            String summary = buildSummary(formFields, formAllModel, dataMap, modelId);

            String title = "【任务提醒】" + formName;
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("formTemplateId", modelId);
            body.put("formDataId", dataId);
            body.put("formId", modelId);
            body.put("dataId", dataId);
            body.put("userSelectRemind", 1);
            body.put("formName", formName);
            body.put("creatorName", creatorName);
            body.put("operateTime", DateUtil.getNow());
            body.put("summary", summary);

            String category = resolveFormCategory();
            UserInfo sendUser = userInfo != null ? userInfo : new UserInfo();
            noticeService.sentMessage(new ArrayList<>(toUserIds), title, JsonUtil.getObjectToString(body), sendUser,
                    MessageTypeEnum.SYS_MESSAGE.getCode(), BusinessCategoryEnum.FORM.getType(), category);
            // 为收件人授予该条数据查看权，飞书/站内跳转无需菜单权限
            formNotifyAccessHelper.grant(toUserIds, modelId, dataId);
            log.info("用户选择提醒已发送 modelId={}, dataId={}, title={}, category={}, users={}", modelId, dataId,
                    title, category, toUserIds);
        } catch (Exception e) {
            log.warn("用户选择提醒发送失败 modelId={}, dataId={}: {}", modelId, dataId, e.getMessage(), e);
        }
    }

    /** 优先用业务分类主键，便于站内列表按分类过滤；找不到则回退 PREFIX_FORM */
    private String resolveFormCategory() {
        try {
            // FORM / FLOW 共用 encode=flow；用 PREFIX_FORM 与业务待办保持一致
            BusinessCategoryEntity entity = businessCategoryService.getInfoByEnCode(BusinessCategoryEnum.FORM.getEnCode());
            if (entity != null && StringUtil.isNotEmpty(entity.getId())) {
                return entity.getId();
            }
        } catch (Exception e) {
            log.debug("解析表单消息分类失败，回退 PREFIX_FORM: {}", e.getMessage());
        }
        return BusinessCategoryEnum.PREFIX_FORM;
    }

    private Set<String> collectRemindUserIds(List<FieLdsModel> formFields, List<FormAllModel> formAllModel,
            Map<String, Object> dataMap) {
        Set<String> userIds = new LinkedHashSet<>();
        // 1) 优先从已解析的主表字段收集（最稳）
        if (CollUtil.isNotEmpty(formAllModel)) {
            for (FormAllModel model : formAllModel) {
                if (model == null || model.getFormColumnModel() == null
                        || model.getFormColumnModel().getFieLdsModel() == null) {
                    continue;
                }
                if (!FormEnum.MAST.getMessage().equals(model.getKingcmaioaKey())
                        && !FormEnum.MAST_TABLE.getMessage().equals(model.getKingcmaioaKey())) {
                    continue;
                }
                FieLdsModel field = model.getFormColumnModel().getFieLdsModel();
                collectFromField(userIds, field, dataMap);
            }
        }
        // 2) 回退：递归原始 fields
        if (userIds.isEmpty() && CollUtil.isNotEmpty(formFields)) {
            List<FieLdsModel> flatFields = new ArrayList<>();
            safeRecursionFormFields(flatFields, formFields);
            for (FieLdsModel field : flatFields) {
                collectFromField(userIds, field, dataMap);
            }
        }
        return userIds;
    }

    private void collectFromField(Set<String> userIds, FieLdsModel field, Map<String, Object> dataMap) {
        if (field == null || field.getConfig() == null) {
            return;
        }
        if (!KingcmaioaKeyConsts.USERSELECT.equals(field.getConfig().getKingcmaioaKey())) {
            return;
        }
        if (!isRemindEnabled(field)) {
            log.info("用户选择字段已关闭提醒 vModel={}", field.getVModel());
            return;
        }
        String vModel = field.getVModel();
        if (StringUtil.isEmpty(vModel)) {
            return;
        }
        Object value = dataMap.get(vModel);
        if (value == null) {
            // 兼容大小写/别名
            for (Map.Entry<String, Object> e : dataMap.entrySet()) {
                if (e.getKey() != null && e.getKey().equalsIgnoreCase(vModel)) {
                    value = e.getValue();
                    break;
                }
            }
        }
        List<String> ids = parseUserIds(value);
        log.info("用户选择提醒字段 vModel={}, raw={}, parsed={}", vModel, value, ids);
        userIds.addAll(ids);
    }

    /** 默认开启；显式 false 才关闭。用 JSON 读取，避免 Lombok is* 命名差异 */
    private boolean isRemindEnabled(FieLdsModel field) {
        try {
            Object json = JSON.toJSON(field);
            if (json instanceof JSONObject) {
                JSONObject obj = (JSONObject) json;
                if (obj.containsKey("isRemind")) {
                    return !Boolean.FALSE.equals(obj.getBoolean("isRemind"));
                }
                if (obj.containsKey("remind")) {
                    return !Boolean.FALSE.equals(obj.getBoolean("remind"));
                }
            }
        } catch (Exception ignored) {
            // fall through
        }
        try {
            return !Boolean.FALSE.equals(field.getRemind());
        } catch (Throwable t) {
            return true;
        }
    }

    private void safeRecursionFormFields(List<FieLdsModel> allFields, List<FieLdsModel> fieLdsModelList) {
        if (CollUtil.isEmpty(fieLdsModelList)) {
            return;
        }
        for (FieLdsModel fieLdsModel : fieLdsModelList) {
            if (fieLdsModel == null || fieLdsModel.getConfig() == null) {
                continue;
            }
            ConfigModel config = fieLdsModel.getConfig();
            String kingcmaioaKey = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(kingcmaioaKey)) {
                allFields.add(fieLdsModel);
            } else if (CollUtil.isNotEmpty(config.getChildren())) {
                safeRecursionFormFields(allFields, config.getChildren());
            } else {
                allFields.add(fieLdsModel);
            }
        }
    }

    private List<String> parseUserIds(Object value) {
        if (value == null) {
            return Collections.emptyList();
        }
        List<String> result = new ArrayList<>();
        if (value instanceof List) {
            for (Object item : (List<?>) value) {
                addUserId(result, item);
            }
            return result;
        }
        if (value instanceof JSONArray) {
            JSONArray arr = (JSONArray) value;
            for (int i = 0; i < arr.size(); i++) {
                addUserId(result, arr.get(i));
            }
            return result;
        }
        String text = String.valueOf(value).trim();
        if (StringUtil.isEmpty(text) || "null".equalsIgnoreCase(text)) {
            return Collections.emptyList();
        }
        if (text.startsWith("[")) {
            try {
                JSONArray arr = JSON.parseArray(text);
                if (arr != null) {
                    for (int i = 0; i < arr.size(); i++) {
                        addUserId(result, arr.get(i));
                    }
                }
            } catch (Exception ignored) {
                addUserId(result, text);
            }
            return result;
        }
        addUserId(result, text);
        return result;
    }

    private void addUserId(List<String> result, Object item) {
        if (item == null) {
            return;
        }
        if (item instanceof Map) {
            Object id = ((Map<?, ?>) item).get("id");
            if (id == null) {
                id = ((Map<?, ?>) item).get("userId");
            }
            if (id != null) {
                addUserId(result, id);
            }
            return;
        }
        String id = String.valueOf(item).trim();
        if (StringUtil.isNotEmpty(id) && !"null".equalsIgnoreCase(id)) {
            result.add(id);
        }
    }

    private String buildSummary(List<FieLdsModel> formFields, List<FormAllModel> formAllModel,
            Map<String, Object> dataMap, String modelId) {
        List<FieLdsModel> flatFields = resolveFlatFields(formFields, formAllModel);
        if (CollUtil.isEmpty(flatFields)) {
            return "";
        }

        Map<String, Object> displayMap = new LinkedHashMap<>(dataMap);
        try {
            // 与详情/日志一致：先走在线开发字段转换（用户、组织、日期、下拉等）
            List<Map<String, Object>> swapped = onlineSwapDataUtils.getSwapInfo(
                    Collections.singletonList(new LinkedHashMap<>(dataMap)), flatFields, modelId);
            if (CollUtil.isNotEmpty(swapped) && swapped.get(0) != null) {
                displayMap.putAll(swapped.get(0));
            }
        } catch (Exception e) {
            log.warn("用户选择提醒摘要 swap 失败，启用兜底转换 modelId={}: {}", modelId, e.getMessage(), e);
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;
        List<String> systemKeys = KingcmaioaKeyConsts.getSystemKey();
        for (FieLdsModel field : flatFields) {
            if (count >= SUMMARY_FIELD_LIMIT) {
                break;
            }
            if (field == null || field.getConfig() == null || StringUtil.isEmpty(field.getVModel())) {
                continue;
            }
            ConfigModel config = field.getConfig();
            String key = config.getKingcmaioaKey();
            if (KingcmaioaKeyConsts.CHILD_TABLE.equals(key) || systemKeys.contains(key)) {
                continue;
            }
            if (Boolean.TRUE.equals(config.getNoShow())) {
                continue;
            }
            // 附件/富文本等不适合进摘要
            if (KingcmaioaKeyConsts.UPLOADFZ.equals(key) || KingcmaioaKeyConsts.UPLOADIMG.equals(key)
                    || KingcmaioaKeyConsts.EDITOR.equals(key) || KingcmaioaKeyConsts.SIGN.equals(key)
                    || KingcmaioaKeyConsts.QR_CODE.equals(key) || KingcmaioaKeyConsts.BARCODE.equals(key)) {
                continue;
            }
            Object raw = dataMap.get(field.getVModel());
            Object swappedVal = displayMap.get(field.getVModel());
            String text = convertFieldValue(field, raw, swappedVal);
            if (StringUtil.isEmpty(text)) {
                continue;
            }
            String label = StringUtil.isNotEmpty(config.getLabel()) ? config.getLabel() : field.getVModel();
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(label).append('：').append(truncate(text, SUMMARY_VALUE_MAX));
            count++;
        }
        return sb.toString();
    }

    private List<FieLdsModel> resolveFlatFields(List<FieLdsModel> formFields, List<FormAllModel> formAllModel) {
        List<FieLdsModel> flatFields = new ArrayList<>();
        // 优先与日志模块一致：从原始 fields 递归（含 format/options）
        if (CollUtil.isNotEmpty(formFields)) {
            try {
                OnlinePublicUtils.recursionFields(flatFields, formFields);
            } catch (Exception e) {
                flatFields.clear();
                safeRecursionFormFields(flatFields, formFields);
            }
        }
        if (CollUtil.isEmpty(flatFields) && CollUtil.isNotEmpty(formAllModel)) {
            for (FormAllModel model : formAllModel) {
                if (model == null || model.getFormColumnModel() == null
                        || model.getFormColumnModel().getFieLdsModel() == null) {
                    continue;
                }
                if (FormEnum.MAST.getMessage().equals(model.getKingcmaioaKey())
                        || FormEnum.MAST_TABLE.getMessage().equals(model.getKingcmaioaKey())) {
                    flatFields.add(model.getFormColumnModel().getFieLdsModel());
                }
            }
        }
        return flatFields;
    }

    /**
     * 展示值转换：优先用 swap 结果；若仍像原始 id/时间戳则按控件类型兜底转换。
     */
    private String convertFieldValue(FieLdsModel field, Object raw, Object swappedVal) {
        String key = field.getConfig() != null ? field.getConfig().getKingcmaioaKey() : "";
        String swappedText = formatPlainValue(swappedVal);
        String rawText = formatPlainValue(raw);

        // swap 已转成可读文本（与原始不同，且不像纯数字 id/时间戳）
        if (StringUtil.isNotEmpty(swappedText) && !swappedText.equals(rawText) && !looksLikeRawIdOrTimestamp(swappedText)) {
            return swappedText;
        }

        Object source = raw != null ? raw : swappedVal;
        if (source == null) {
            return "";
        }
        try {
            switch (key) {
                case KingcmaioaKeyConsts.USERSELECT:
                case KingcmaioaKeyConsts.CREATEUSER:
                case KingcmaioaKeyConsts.MODIFYUSER:
                    return convertUserNames(source);
                case KingcmaioaKeyConsts.COMSELECT:
                case KingcmaioaKeyConsts.DEPSELECT:
                case KingcmaioaKeyConsts.CURRORGANIZE:
                case KingcmaioaKeyConsts.CURRDEPT:
                    return convertOrgNames(source);
                case KingcmaioaKeyConsts.DATE:
                case KingcmaioaKeyConsts.DATE_CALCULATE:
                case KingcmaioaKeyConsts.CREATETIME:
                case KingcmaioaKeyConsts.MODIFYTIME:
                    return convertDateValue(source, field.getFormat());
                case KingcmaioaKeyConsts.TIME:
                    return convertDateValue(source,
                            StringUtil.isNotEmpty(field.getFormat()) ? field.getFormat()
                                    : DateTimeFormatConstant.HOUR_MINUTE_SECOND);
                case KingcmaioaKeyConsts.SELECT:
                case KingcmaioaKeyConsts.RADIO:
                case KingcmaioaKeyConsts.CHECKBOX:
                case KingcmaioaKeyConsts.TREESELECT:
                case KingcmaioaKeyConsts.CASCADER:
                    return convertOptionLabels(source, field);
                case KingcmaioaKeyConsts.SWITCH:
                    if ("1".equals(String.valueOf(source)) || Boolean.TRUE.equals(source)) {
                        return StringUtil.isNotEmpty(field.getActiveTxt()) ? field.getActiveTxt() : "开";
                    }
                    return StringUtil.isNotEmpty(field.getInactiveTxt()) ? field.getInactiveTxt() : "关";
                default:
                    break;
            }
        } catch (Exception e) {
            log.debug("字段兜底转换失败 vModel={}, key={}: {}", field.getVModel(), key, e.getMessage());
        }

        // swap 文本可用则用；否则原始文本；再尝试时间戳兜底
        if (StringUtil.isNotEmpty(swappedText) && !looksLikeRawIdOrTimestamp(swappedText)) {
            return swappedText;
        }
        if (looksLikeTimestamp(rawText) || looksLikeTimestamp(swappedText)) {
            String dateText = convertDateValue(source, field.getFormat());
            if (StringUtil.isNotEmpty(dateText)) {
                return dateText;
            }
        }
        return StringUtil.isNotEmpty(swappedText) ? swappedText : rawText;
    }

    private String convertUserNames(Object value) {
        List<String> ids = parseUserIds(value);
        if (ids.isEmpty()) {
            return formatPlainValue(value);
        }
        List<UserEntity> users = userService.getUserName(ids);
        if (CollUtil.isEmpty(users)) {
            return String.join("、", ids);
        }
        Map<String, String> nameMap = users.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(UserEntity::getId, u -> {
                    if (StringUtil.isNotEmpty(u.getRealName())) {
                        return u.getRealName();
                    }
                    return StringUtil.isNotEmpty(u.getAccount()) ? u.getAccount() : u.getId();
                }, (a, b) -> a, LinkedHashMap::new));
        return ids.stream().map(id -> nameMap.getOrDefault(id, id)).collect(Collectors.joining("、"));
    }

    private String convertOrgNames(Object value) {
        List<String> ids = parseUserIds(value);
        if (ids.isEmpty()) {
            return formatPlainValue(value);
        }
        List<OrganizeEntity> orgs = organizeService.getOrganizeName(ids);
        if (CollUtil.isEmpty(orgs)) {
            return String.join("、", ids);
        }
        Map<String, String> nameMap = orgs.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(OrganizeEntity::getId,
                        o -> StringUtil.isNotEmpty(o.getFullName()) ? o.getFullName() : o.getId(), (a, b) -> a,
                        LinkedHashMap::new));
        return ids.stream().map(id -> nameMap.getOrDefault(id, id)).collect(Collectors.joining("、"));
    }

    private String convertDateValue(Object value, String format) {
        if (value == null) {
            return "";
        }
        try {
            Long ms = null;
            if (value instanceof Number) {
                ms = ((Number) value).longValue();
            } else {
                String text = String.valueOf(value).trim();
                if (looksLikeTimestamp(text)) {
                    ms = Long.parseLong(text);
                    // 10 位秒级时间戳
                    if (text.length() == 10) {
                        ms = ms * 1000L;
                    }
                } else {
                    ms = DateTimeFormatConstant.getDateObjToLong(value);
                }
            }
            if (ms == null || ms <= 0) {
                String text = String.valueOf(value).trim();
                return looksLikeTimestamp(text) ? "" : text;
            }
            String pattern = DateTimeFormatConstant.getFormat(format);
            if (StringUtil.isEmpty(pattern)) {
                pattern = DateTimeFormatConstant.YEAR_MONTH_DHMS;
            }
            LocalDateTime dateTime = LocalDateTimeUtil.of(new Date(ms));
            return DateTimeFormatter.ofPattern(pattern).format(dateTime);
        } catch (Exception e) {
            return formatPlainValue(value);
        }
    }

    private String convertOptionLabels(Object value, FieLdsModel field) {
        Map<String, String> optionMap = parseOptionMap(field);
        List<String> ids = parseUserIds(value);
        if (ids.isEmpty()) {
            String plain = formatPlainValue(value);
            return optionMap.getOrDefault(plain, plain);
        }
        if (optionMap.isEmpty()) {
            return String.join("、", ids);
        }
        return ids.stream().map(id -> optionMap.getOrDefault(id, id)).collect(Collectors.joining("、"));
    }

    private Map<String, String> parseOptionMap(FieLdsModel field) {
        Map<String, String> map = new LinkedHashMap<>();
        if (field == null) {
            return map;
        }
        Object options = field.getOptions();
        if (options == null && field.getProps() != null) {
            // 部分控件 options 在 props 内
            try {
                JSONObject props = JSON.parseObject(JSON.toJSONString(field.getProps()));
                if (props != null) {
                    options = props.get("options");
                }
            } catch (Exception ignored) {
                // ignore
            }
        }
        if (options == null) {
            return map;
        }
        try {
            JSONArray arr;
            if (options instanceof String) {
                String s = ((String) options).trim();
                if (!s.startsWith("[")) {
                    return map;
                }
                arr = JSON.parseArray(s);
            } else if (options instanceof JSONArray) {
                arr = (JSONArray) options;
            } else {
                arr = JSON.parseArray(JSON.toJSONString(options));
            }
            if (arr == null) {
                return map;
            }
            for (int i = 0; i < arr.size(); i++) {
                Object item = arr.get(i);
                if (!(item instanceof JSONObject) && !(item instanceof Map)) {
                    continue;
                }
                JSONObject obj = item instanceof JSONObject ? (JSONObject) item
                        : JSON.parseObject(JSON.toJSONString(item));
                String id = firstNonBlank(obj.getString("id"), obj.getString("value"), obj.getString("enCode"));
                String name = firstNonBlank(obj.getString("fullName"), obj.getString("label"),
                        obj.getString("name"), obj.getString("text"));
                if (StringUtil.isNotEmpty(id) && StringUtil.isNotEmpty(name)) {
                    map.put(id, name);
                }
            }
        } catch (Exception e) {
            log.debug("解析下拉选项失败: {}", e.getMessage());
        }
        return map;
    }

    private static String firstNonBlank(String... values) {
        if (values == null) {
            return "";
        }
        for (String v : values) {
            if (StringUtil.isNotEmpty(v)) {
                return v;
            }
        }
        return "";
    }

    private static boolean looksLikeRawIdOrTimestamp(String text) {
        if (StringUtil.isEmpty(text)) {
            return false;
        }
        String t = text.trim();
        if (looksLikeTimestamp(t)) {
            return true;
        }
        // 纯数字长 id（雪花）
        return t.matches("\\d{15,}");
    }

    private static boolean looksLikeTimestamp(String text) {
        if (StringUtil.isEmpty(text)) {
            return false;
        }
        String t = text.trim();
        return t.matches("\\d{13}") || t.matches("\\d{10}");
    }

    private static String formatPlainValue(Object val) {
        if (val == null) {
            return "";
        }
        if (val instanceof List) {
            List<?> list = (List<?>) val;
            if (list.isEmpty()) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (Object o : list) {
                if (o == null) {
                    continue;
                }
                if (sb.length() > 0) {
                    sb.append('、');
                }
                sb.append(formatPlainValue(o));
            }
            return sb.toString();
        }
        if (val instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) val;
            Object name = map.get("fullName");
            if (name == null) {
                name = map.get("name");
            }
            if (name == null) {
                name = map.get("realName");
            }
            if (name != null) {
                return String.valueOf(name).trim();
            }
        }
        String text = String.valueOf(val).trim();
        if (StringUtil.isEmpty(text) || "null".equalsIgnoreCase(text) || "[]".equals(text)) {
            return "";
        }
        if (text.startsWith("{") && text.contains(":")) {
            try {
                Map<String, Object> map = JsonUtil.stringToMap(text);
                if (map != null) {
                    Object name = map.get("fullName");
                    if (name == null) {
                        name = map.get("name");
                    }
                    if (name == null) {
                        name = map.get("realName");
                    }
                    if (name != null) {
                        return String.valueOf(name).trim();
                    }
                }
            } catch (Exception ignored) {
                // keep raw
            }
        }
        return text;
    }

    private static String truncate(String text, int max) {
        if (text == null) {
            return "";
        }
        if (text.length() <= max) {
            return text;
        }
        return text.substring(0, max) + "…";
    }
}
