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

import cn.hutool.core.bean.BeanUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.entity.ScheduleNewEntity;
import com.kingcmaioa.base.entity.ScheduleNewUserEntity;
import com.kingcmaioa.base.model.schedule.ScheduleDetailModel;
import com.kingcmaioa.base.model.schedule.ScheduleNewAppListVO;
import com.kingcmaioa.base.model.schedule.ScheduleNewCrForm;
import com.kingcmaioa.base.model.schedule.ScheduleNewDetailInfoVO;
import com.kingcmaioa.base.model.schedule.ScheduleNewInfoVO;
import com.kingcmaioa.base.model.schedule.ScheduleNewListVO;
import com.kingcmaioa.base.model.schedule.ScheduleNewTime;
import com.kingcmaioa.base.model.schedule.ScheduleNewUpForm;
import com.kingcmaioa.base.service.DictionaryDataService;
import com.kingcmaioa.base.service.ScheduleNewApi;
import com.kingcmaioa.base.service.ScheduleNewService;
import com.kingcmaioa.base.service.ScheduleNewUserService;
import com.kingcmaioa.base.vo.ListVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.service.SendMessageConfigService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 日程
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
@Tag(name = "日程", description = "Schedule")
@RestController
@RequestMapping("/api/system/Schedule")
@RequiredArgsConstructor
@Slf4j
public class ScheduleNewController extends SuperController<ScheduleNewService, ScheduleNewEntity>
        implements ScheduleNewApi {
    
    private final UserService userService;
    
    private final SendMessageConfigService messageTemplateConfigService;
    
    private final DictionaryDataService dictionaryDataService;
    
    private final ScheduleNewService scheduleNewService;
    
    private final ScheduleNewUserService scheduleNewUserService;
    
    /**
     * 获取日程安排列表
     *
     * @param scheduleNewTime 分页模型
     */
    @Operation(summary = "获取日程安排列表")
    @GetMapping
    public ActionResult<ListVO<ScheduleNewListVO>> list(ScheduleNewTime scheduleNewTime) {
        List<ScheduleNewEntity> list = scheduleNewService.getList(scheduleNewTime);
        Date start = DateUtil.stringToDates(scheduleNewTime.getStartTime());
        Date end = DateUtil.stringToDates(scheduleNewTime.getEndTime());
        List<Date> dataAll = DateUtil.getAllDays(start, end);
        List<ScheduleNewEntity> result = new ArrayList<>();
        if (!list.isEmpty()) {
            for (Date date : dataAll) {
                for (ScheduleNewEntity entity : list) {
                    Date startDay = DateUtil.stringToDates(DateUtil.daFormat(entity.getStartDay()));
                    Date endDay = DateUtil.stringToDates(DateUtil.daFormat(entity.getEndDay()));
                    if (DateUtil.isEffectiveDate(date, startDay, endDay)) {
                        result.add(entity);
                    }
                }
            }
        }
        for (ScheduleNewEntity item : result) {
            ScheduleNewEntity entity = BeanUtil.copyProperties(item, ScheduleNewEntity.class);
            if (entity.getAllDay() == 1) {
                entity.setEndDay(DateUtil.dateAddSeconds(entity.getEndDay(), 1));
            }
        }
        List<ScheduleNewListVO> vo = JsonUtil.getJsonToList(result, ScheduleNewListVO.class);
        ListVO<ScheduleNewListVO> listVO = new ListVO<>();
        listVO.setList(vo);
        return ActionResult.success(listVO);
    }
    
    /**
     * 获取日程安排列表
     *
     * @param scheduleNewTime 分页模型
     */
    @Operation(summary = "获取日程安排列表")
    @GetMapping("/AppList")
    public ActionResult<ScheduleNewAppListVO> selectList(ScheduleNewTime scheduleNewTime) {
        Map<String, Object> signMap = new HashMap<>(16);
        List<ScheduleNewEntity> list = scheduleNewService.getList(scheduleNewTime);
        Date start = DateUtil.stringToDates(scheduleNewTime.getStartTime());
        Date end = DateUtil.stringToDates(scheduleNewTime.getEndTime());
        ArrayList<Date> arrayList = new ArrayList<>();
        arrayList.add(start);
        arrayList.add(end);
        if (StringUtils.isNotEmpty(scheduleNewTime.getDateTime())) {
            arrayList.add(DateUtil.strToDate(scheduleNewTime.getDateTime()));
        }
        Date minDate = new Date();
        Date maxDate = new Date();
        Optional<Date> min = arrayList.stream().min(Date::compareTo);
        if (min.isPresent()) {
            minDate = min.get();
        }
        Optional<Date> max = arrayList.stream().max(Date::compareTo);
        if (max.isPresent()) {
            maxDate = max.get();
        }
        
        List<Date> dataAll = DateUtil.getAllDays(minDate, maxDate);
        ScheduleNewAppListVO vo = new ScheduleNewAppListVO();
        String pattern = "yyyyMMdd";
        String dateTime = StringUtils.isEmpty(scheduleNewTime.getDateTime()) ? DateUtil.dateNow(pattern)
                : scheduleNewTime.getDateTime().replace("-", "");
        List<ScheduleNewEntity> todayList = new ArrayList<>();
        for (Date date : dataAll) {
            String time = DateUtil.dateToString(date, pattern);
            List<ScheduleNewEntity> result = new ArrayList<>();
            for (ScheduleNewEntity entity : list) {
                Date startDay = DateUtil.stringToDates(DateUtil.daFormat(entity.getStartDay()));
                Date endDay = DateUtil.stringToDates(DateUtil.daFormat(entity.getEndDay()));
                if (DateUtil.isEffectiveDate(date, startDay, endDay)) {
                    result.add(entity);
                }
            }
            signMap.put(time, result.size());
            if (time.equals(dateTime)) {
                todayList.addAll(result);
            }
        }
        vo.setSignList(signMap);
        vo.setTodayList(JsonUtil.getJsonToList(todayList, ScheduleNewListVO.class));
        return ActionResult.success(vo);
    }
    
    /**
     * 信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取日程安排信息")
    @GetMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<ScheduleNewInfoVO> info(@PathVariable("id") String id) {
        ScheduleNewEntity entity = scheduleNewService.getInfo(id);
        ScheduleNewInfoVO vo = JsonUtil.getJsonToBean(entity, ScheduleNewInfoVO.class);
        String loginUserId = UserProvider.getLoginUserId();
        if (vo != null) {
            List<String> toUserIds = scheduleNewUserService.getList(entity.getId(), 2)
                    .stream()
                    .map(ScheduleNewUserEntity::getToUserId)
                    .collect(Collectors.toList());
            vo.setToUserIds(toUserIds);
            if (!toUserIds.contains(loginUserId) && !Objects.equals(entity.getCreatorUserId(), loginUserId)) {
                return ActionResult.fail(MsgCode.AD104.get());
            }
            SendMessageConfigEntity config =
                    StringUtil.isNotEmpty(vo.getSend()) ? messageTemplateConfigService.getInfo(vo.getSend()) : null;
            vo.setSendName(config != null ? config.getFullName() : "");
            return ActionResult.success(vo);
        }
        return ActionResult.fail(MsgCode.FA001.get());
    }
    
    /**
     * 信息
     *
     * @param detailModel 查询模型
     */
    @Operation(summary = "获取日程安排信息")
    @GetMapping("/detail")
    public ActionResult<ScheduleNewDetailInfoVO> detail(ScheduleDetailModel detailModel) {
        List<ScheduleNewEntity> groupList = scheduleNewService.getGroupList(detailModel);
        ScheduleNewEntity entity = !groupList.isEmpty() ? groupList.get(0) : null;
        boolean isVO = entity != null;
        if (isVO) {
            ScheduleNewDetailInfoVO vo = JsonUtil.getJsonToBean(entity, ScheduleNewDetailInfoVO.class);
            DictionaryDataEntity info = dictionaryDataService.getInfo(entity.getCategory());
            vo.setCategory(info != null ? info.getFullName() : "");
            String s = "2".equals(vo.getUrgent()) ? "重要" : "紧急";
            vo.setUrgent("1".equals(vo.getUrgent()) ? "普通" : s);
            UserEntity infoById = userService.getInfo(vo.getCreatorUserId());
            vo.setCreatorUserId(infoById != null ? infoById.getRealName() + "/" + infoById.getAccount() : "");
            List<String> toUserIds = scheduleNewUserService.getList(entity.getId(), 2)
                    .stream()
                    .map(ScheduleNewUserEntity::getToUserId)
                    .collect(Collectors.toList());
            List<String> userIdList = new ArrayList<>(toUserIds);
            userIdList.add(entity.getCreatorUserId());
            if (!userIdList.contains(UserProvider.getLoginUserId())) {
                return ActionResult.fail(MsgCode.AD104.get());
            }
            List<UserEntity> userName = userService.getUserName(toUserIds);
            StringJoiner joiner = new StringJoiner(",");
            for (UserEntity userEntity : userName) {
                joiner.add(userEntity.getRealName() + "/" + userEntity.getAccount());
            }
            vo.setToUserIds(joiner.toString());
            return ActionResult.success(vo);
        }
        return ActionResult.fail(MsgCode.SYS042.get());
    }
    
    /**
     * 新建
     *
     * @param scheduleCrForm 日程模型
     */
    @Override
    @Operation(summary = "新建日程安排")
    @PostMapping
    @Parameter(name = "scheduleCrForm", description = "日程模型", required = true)
    public ActionResult<Object> create(@RequestBody @Valid ScheduleNewCrForm scheduleCrForm) {
        if (scheduleCrForm.paramCheck()) {
            return ActionResult.fail(scheduleCrForm.getErrMsg());
        }
        ScheduleNewEntity entity = JsonUtil.getJsonToBean(scheduleCrForm, ScheduleNewEntity.class);
        try {
            scheduleNewService.create(entity, scheduleCrForm.getToUserIds(), RandomUtil.uuId(), "1", new ArrayList<>());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ActionResult.fail(e.getMessage());
        }
        return ActionResult.success(MsgCode.SU001.get());
    }
    
    /**
     * 更新
     *
     * @param id             主键
     * @param scheduleUpForm 日程模型
     * @param type           1.此日程 2.此日程及后续 3.所有日程
     */
    @Operation(summary = "更新日程安排")
    @PutMapping("/{id}/{type}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "scheduleUpForm", description = "日程模型", required = true)
    @Parameter(name = "type", description = "类型", required = true)
    public ActionResult<Object> update(@PathVariable("id") String id,
            @RequestBody @Valid ScheduleNewUpForm scheduleUpForm, @PathVariable("type") String type) {
        if ("1".equals(type)) {
            scheduleUpForm.setRepeatTime(null);
            scheduleUpForm.setRepetition(1);
        }
        if (scheduleUpForm.paramCheck()) {
            return ActionResult.fail(scheduleUpForm.getErrMsg());
        }
        ScheduleNewEntity info = scheduleNewService.getInfo(id);
        if (!Objects.equals(info.getCreatorUserId(), UserProvider.getLoginUserId())) {
            return ActionResult.fail(MsgCode.AD104.get());
        }
        ScheduleNewEntity entity = JsonUtil.getJsonToBean(scheduleUpForm, ScheduleNewEntity.class);
        boolean flag = false;
        try {
            flag = scheduleNewService.update(id, entity, scheduleUpForm.getToUserIds(), type);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ActionResult.fail(e.getMessage());
        }
        if (!flag) {
            return ActionResult.fail(MsgCode.FA002.get());
        }
        return ActionResult.success(MsgCode.SU004.get());
    }
    
    /**
     * 删除
     *
     * @param id   主键
     * @param type 1.此日程 2.此日程及后续 3.所有日程
     */
    @Operation(summary = "删除日程安排")
    @DeleteMapping("/{id}/{type}")
    @Parameter(name = "id", description = "主键", required = true)
    @Parameter(name = "type", description = "类型", required = true)
    public ActionResult<Object> delete(@PathVariable("id") String id, @PathVariable("type") String type) {
        ScheduleNewEntity entity = scheduleNewService.getInfo(id);
        if (entity != null) {
            List<String> toUserIds = scheduleNewUserService.getList(entity.getId(), 2)
                    .stream()
                    .map(ScheduleNewUserEntity::getToUserId)
                    .collect(Collectors.toList());
            if (!Objects.equals(entity.getCreatorUserId(), UserProvider.getLoginUserId()) && !toUserIds.contains(
                    UserProvider.getLoginUserId())) {
                return ActionResult.fail(MsgCode.AD104.get());
            }
            scheduleNewService.delete(entity, type);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.fail(MsgCode.FA003.get());
    }
    
}
