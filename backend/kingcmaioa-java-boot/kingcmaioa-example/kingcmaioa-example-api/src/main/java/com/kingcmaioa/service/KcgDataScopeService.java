package com.kingcmaioa.service;

import com.kingcmaioa.entity.KcgDataScopeEntity;

import java.util.List;
import java.util.Map;

/**
 * 门店订单数据权限（按权限组配置）
 */
public interface KcgDataScopeService {

    /** 权限组对应的数据范围配置 */
    KcgDataScopeEntity getByGroupId(String groupId);

    /** 保存权限组的数据范围：self / subordinate / all */
    void save(String groupId, String scopeType);

    /** 当前登录用户生效的数据范围 */
    String currentScopeType();

    /** 当前登录用户可见的负责人集合；返回 null 表示不限制（全部） */
    List<String> visibleOwnerIds();

    /** 当前登录用户可切换/查看的销售人员（含姓名、岗位） */
    List<Map<String, Object>> visibleStaff();
}
