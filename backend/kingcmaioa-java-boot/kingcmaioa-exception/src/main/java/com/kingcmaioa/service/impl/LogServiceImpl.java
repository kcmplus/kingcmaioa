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
package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.SysConfigEntity;
import com.kingcmaioa.base.mapper.SysconfigMapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.entity.LogEntity;
import com.kingcmaioa.mapper.LogMapper;
import com.kingcmaioa.model.PaginationLogModel;
import com.kingcmaioa.service.LogService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.ThreadPoolExecutorUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 系统日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class LogServiceImpl extends SuperServiceImpl<LogMapper, LogEntity> implements LogService {
    
    private final Map<String, String> cacheMap = new ConcurrentHashMap<>();
    
    private final SysconfigMapper sysconfigMapper;
    
    private final ConfigValueUtil configValueUtil;
    
    @Override
    public List<LogEntity> getList(int category, PaginationLogModel paginationTime, Boolean filterUser) {
        return this.baseMapper.getList(category, paginationTime, filterUser);
    }
    
    @Override
    public LogEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    @DSTransactional
    public boolean delete(String[] ids) {
        return this.baseMapper.delete(ids);
    }
    
    @Override
    public void writeLogAsync(String userId, String userName, String abstracts, long requestDuration) {
        this.baseMapper.writeLogAsync(userId, userName, abstracts, null, 1, null, requestDuration);
    }
    
    @Override
    public void writeLogAsync(String userId, String userName, String abstracts, UserInfo userInfo, int loginMark,
            Integer loginType, long requestDuration) {
        if (configValueUtil.isMultiTenancy() && userInfo != null) {
            try {
                TenantDataSourceUtil.switchTenant(userInfo.getTenantId());
            } catch (Exception e) {
                return;
            }
        }
        checkDeleteLog();
        this.baseMapper.writeLogAsync(userId, userName, abstracts, userInfo, loginMark, loginType, requestDuration);
    }
    
    @Override
    public void writeLogAsync(LogEntity entity) {
        checkDeleteLog();
        this.baseMapper.writeLogAsync(entity);
    }
    
    @SuppressWarnings("checkstyle:WhitespaceAfter")
    private void checkDeleteLog() {
        UserInfo user = UserProvider.getUser();
        String tenantId = user.getTenantId();
        if (tenantId == null || tenantId.isEmpty()) {
            tenantId = "0";
        }
        String logClean = "";
        String logCleanPeriod = "";
        List<SysConfigEntity> sysConfig = sysconfigMapper.getList("SysConfig");
        for (SysConfigEntity sysConfigEntity : sysConfig) {
            if ("logClean".equals(sysConfigEntity.getFkey())) {
                logClean = sysConfigEntity.getValue();
            }
            
            if ("logCleanPeriod".equals(sysConfigEntity.getFkey())) {
                logCleanPeriod = sysConfigEntity.getValue();
            }
        }
        if ("true".equals(logClean)) {
            String format = DateUtil.dateNow("yyyy-MM-dd");
            boolean isDelete = false;
            String dateTime = cacheMap.computeIfAbsent(tenantId, k -> "");
            if (StringUtils.isEmpty(dateTime) || !dateTime.equals(format)) {
                cacheMap.put(tenantId, format);
                isDelete = true;
            }
            if (isDelete) {
                String finalLogCleanPeriod = logCleanPeriod;
                ThreadPoolExecutorUtil.getExecutor()
                        .execute(() -> this.baseMapper.deleteHandleLogTime(finalLogCleanPeriod));
            }
            
        }
        
    }
    
    @Override
    public void deleteHandleLog(String type, Integer userOnline, String dataInterfaceId) {
        this.baseMapper.deleteHandleLog(type, userOnline, dataInterfaceId);
    }
    
    @Override
    public Set<String> queryList() {
        return this.baseMapper.queryList();
    }
    
    @Override
    public boolean save(LogEntity logEntity) {
        this.baseMapper.insert(logEntity);
        checkDeleteLog();
        return true;
    }
}
