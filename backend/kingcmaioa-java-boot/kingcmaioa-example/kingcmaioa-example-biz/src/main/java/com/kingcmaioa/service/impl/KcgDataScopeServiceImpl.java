package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.entity.KcgDataScopeEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.mapper.KcgDataScopeMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.permission.entity.PermissionGroupEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.PermissionGroupService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.KcgDataScopeService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 门店订单数据权限：按权限组配置 self / subordinate / all
 */
@Service
@RequiredArgsConstructor
public class KcgDataScopeServiceImpl implements KcgDataScopeService {

    /** 数据范围：仅本人 */
    public static final String SCOPE_SELF = "self";
    /** 数据范围：本人及下属 */
    public static final String SCOPE_SUBORDINATE = "subordinate";
    /** 数据范围：全部 */
    public static final String SCOPE_ALL = "all";

    private static final int MAX_DEPTH = 6;

    private final KcgDataScopeMapper dataScopeMapper;
    private final KcgSmStoreMapper storeMapper;
    private final UserService userService;
    private final PositionService positionService;
    private final PermissionGroupService permissionGroupService;

    @Override
    public KcgDataScopeEntity getByGroupId(String groupId) {
        if (StringUtil.isEmpty(groupId)) {
            return null;
        }
        QueryWrapper<KcgDataScopeEntity> qw = new QueryWrapper<>();
        qw.eq("f_group_id", groupId.trim()).last("LIMIT 1");
        return dataScopeMapper.selectOne(qw);
    }

    @Override
    public void save(String groupId, String scopeType) {
        if (StringUtil.isEmpty(groupId)) {
            throw new IllegalArgumentException("权限组不能为空");
        }
        String type = normalize(scopeType);
        if (type == null) {
            throw new IllegalArgumentException("数据范围无效");
        }
        String uid = UserProvider.getLoginUserId();
        Date now = new Date();
        KcgDataScopeEntity db = getByGroupId(groupId);
        if (db == null) {
            db = new KcgDataScopeEntity();
            db.setId(RandomUtil.uuId());
            db.setGroupId(groupId.trim());
            db.setScopeType(type);
            db.setTenantId(currentTenantId());
            db.setCreatorTime(now);
            db.setCreatorUserId(uid);
            db.setLastModifyTime(now);
            db.setLastModifyUserId(uid);
            dataScopeMapper.insert(db);
        } else {
            db.setScopeType(type);
            db.setLastModifyTime(now);
            db.setLastModifyUserId(uid);
            dataScopeMapper.updateById(db);
        }
    }

    @Override
    public String currentScopeType() {
        String uid = UserProvider.getLoginUserId();
        UserEntity me = safeUser(uid);
        if (me != null && me.getIsAdministrator() != null && me.getIsAdministrator() == 1) {
            return SCOPE_ALL;
        }
        if (me == null) {
            return SCOPE_SELF;
        }
        Set<String> memberKeys = new LinkedHashSet<>();
        if (StringUtil.isNotEmpty(me.getOrganizeId())) {
            memberKeys.add(me.getOrganizeId() + "--org");
        }
        if (StringUtil.isNotEmpty(me.getPositionId())) {
            memberKeys.add(me.getPositionId() + "--pos");
        }
        if (StringUtil.isNotEmpty(me.getRoleId())) {
            memberKeys.add(me.getRoleId() + "--role");
        }
        String best = SCOPE_SELF;
        for (PermissionGroupEntity group : listGroupsOfUser(me)) {
            if (group.getPermissionMember() == null) {
                continue;
            }
            boolean matched = false;
            for (String key : memberKeys) {
                if (group.getPermissionMember().contains(key)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                continue;
            }
            KcgDataScopeEntity cfg = getByGroupId(group.getId());
            if (cfg == null) {
                continue;
            }
            String scope = normalize(cfg.getScopeType());
            if (scope == null) {
                continue;
            }
            if (weight(scope) > weight(best)) {
                best = scope;
            }
        }
        return best;
    }

    @Override
    public List<String> visibleOwnerIds() {
        String scope = currentScopeType();
        String uid = UserProvider.getLoginUserId();
        if (SCOPE_ALL.equals(scope)) {
            return null;
        }
        Set<String> ids = new LinkedHashSet<>();
        if (StringUtil.isNotEmpty(uid)) {
            ids.add(uid);
        }
        if (SCOPE_SUBORDINATE.equals(scope) && StringUtil.isNotEmpty(uid)) {
            ids.addAll(collectSubordinates(uid));
        }
        return new ArrayList<>(ids);
    }

    @Override
    public List<Map<String, Object>> visibleStaff() {
        String uid = UserProvider.getLoginUserId();
        String scope = currentScopeType();
        List<String> allowed = visibleOwnerIds();
        Set<String> ids = new LinkedHashSet<>();
        Map<String, Integer> storeCountMap = new LinkedHashMap<>();
        if (SCOPE_ALL.equals(scope)) {
            // 全部范围时列出实际拥有门店的销售 + 本人（用 selectObjs 避免 DISTINCT 映射不到实体字段）
            if (StringUtil.isNotEmpty(uid)) {
                ids.add(uid);
            }
            List<Object> ownerObjs = storeMapper.selectObjs(
                    new QueryWrapper<KcgSmStoreEntity>().select("DISTINCT f_creator_user_id"));
            if (ownerObjs != null) {
                for (Object o : ownerObjs) {
                    if (o == null) {
                        continue;
                    }
                    String oid = String.valueOf(o).trim();
                    if (StringUtil.isNotEmpty(oid)) {
                        ids.add(oid);
                    }
                }
            }
        } else if (allowed != null) {
            ids.addAll(allowed);
        }
        // 各负责人名下门店数（方便前端切换时看到谁有店）
        if (!ids.isEmpty()) {
            QueryWrapper<KcgSmStoreEntity> cq = new QueryWrapper<>();
            cq.select("f_id", "f_creator_user_id");
            cq.and(w -> w.isNull("disabledMark").or().eq("disabledMark", 0));
            cq.in("f_creator_user_id", ids);
            List<KcgSmStoreEntity> owned = storeMapper.selectList(cq);
            if (owned != null) {
                for (KcgSmStoreEntity s : owned) {
                    if (s == null || StringUtil.isEmpty(s.getCreatorUserId())) {
                        continue;
                    }
                    storeCountMap.merge(s.getCreatorUserId(), 1, Integer::sum);
                }
            }
        }
        List<UserEntity> users = loadUsers(ids);
        Map<String, String> posMap;
        try {
            posMap = positionService.getPosMap();
        } catch (Exception e) {
            posMap = new LinkedHashMap<>();
        }
        List<Map<String, Object>> list = new ArrayList<>();
        for (UserEntity u : users) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", u.getId());
            m.put("realName", StringUtil.isNotEmpty(u.getRealName()) ? u.getRealName() : u.getAccount());
            m.put("account", u.getAccount());
            m.put("headIcon", u.getHeadIcon());
            m.put("positionId", u.getPositionId());
            m.put("positionName", u.getPositionId() != null ? posMap.get(u.getPositionId()) : null);
            m.put("isSelf", u.getId().equals(uid));
            m.put("storeCount", storeCountMap.getOrDefault(u.getId(), 0));
            list.add(m);
        }
        // 本人排在最前
        list.sort((a, b) -> {
            boolean sa = Boolean.TRUE.equals(a.get("isSelf"));
            boolean sb = Boolean.TRUE.equals(b.get("isSelf"));
            if (sa != sb) {
                return sa ? -1 : 1;
            }
            return String.valueOf(a.get("realName")).compareTo(String.valueOf(b.get("realName")));
        });
        return list;
    }

    private List<UserEntity> loadUsers(Set<String> ids) {
        List<UserEntity> list = new ArrayList<>();
        if (ids == null || ids.isEmpty()) {
            return list;
        }
        try {
            List<UserEntity> users = userService.getListByUserIds(new ArrayList<>(ids));
            if (users != null) {
                list.addAll(users);
            }
        } catch (Exception ignore) {
            // ignore
        }
        Map<String, UserEntity> found = new LinkedHashMap<>();
        for (UserEntity u : list) {
            if (u != null && u.getId() != null) {
                found.put(u.getId(), u);
            }
        }
        for (String id : ids) {
            if (!found.containsKey(id)) {
                UserEntity fallback = new UserEntity();
                fallback.setId(id);
                fallback.setRealName(id);
                fallback.setAccount(id);
                list.add(fallback);
            }
        }
        return list;
    }

    private List<PermissionGroupEntity> listGroupsOfUser(UserEntity me) {
        List<PermissionGroupEntity> groups = new ArrayList<>();
        try {
            if (StringUtil.isNotEmpty(me.getOrganizeId())) {
                addAll(groups, permissionGroupService.getPermissionGroupByObjectId(me.getOrganizeId(), "org"));
                addAll(groups, permissionGroupService.getPermissionGroupByObjectId(me.getOrganizeId(), "organize"));
            }
            if (StringUtil.isNotEmpty(me.getPositionId())) {
                addAll(groups, permissionGroupService.getPermissionGroupByObjectId(me.getPositionId(), "pos"));
                addAll(groups, permissionGroupService.getPermissionGroupByObjectId(me.getPositionId(), "position"));
            }
            if (StringUtil.isNotEmpty(me.getRoleId())) {
                addAll(groups, permissionGroupService.getPermissionGroupByObjectId(me.getRoleId(), "role"));
            }
        } catch (Exception ignore) {
            // ignore
        }
        return groups;
    }

    private void addAll(List<PermissionGroupEntity> target, List<PermissionGroupEntity> source) {
        if (source == null || source.isEmpty()) {
            return;
        }
        Set<String> exist = new LinkedHashSet<>();
        for (PermissionGroupEntity g : target) {
            exist.add(g.getId());
        }
        for (PermissionGroupEntity g : source) {
            if (g != null && g.getId() != null && exist.add(g.getId())) {
                target.add(g);
            }
        }
    }

    private Set<String> collectSubordinates(String managerId) {
        Set<String> all = new LinkedHashSet<>();
        Set<String> frontier = new LinkedHashSet<>();
        frontier.add(managerId);
        for (int depth = 0; depth < MAX_DEPTH && !frontier.isEmpty(); depth++) {
            Set<String> next = new LinkedHashSet<>();
            for (String mid : frontier) {
                List<UserEntity> subs;
                try {
                    subs = userService.getListByManagerId(mid, null);
                } catch (Exception e) {
                    subs = null;
                }
                if (subs == null) {
                    continue;
                }
                for (UserEntity sub : subs) {
                    if (sub != null && StringUtil.isNotEmpty(sub.getId()) && all.add(sub.getId())) {
                        next.add(sub.getId());
                    }
                }
            }
            frontier = next;
        }
        return all;
    }

    private UserEntity safeUser(String uid) {
        if (StringUtil.isEmpty(uid)) {
            return null;
        }
        try {
            return userService.getInfo(uid);
        } catch (Exception e) {
            return null;
        }
    }

    private String normalize(String scopeType) {
        String type = scopeType == null ? "" : scopeType.trim().toLowerCase();
        if (SCOPE_SELF.equals(type) || SCOPE_SUBORDINATE.equals(type) || SCOPE_ALL.equals(type)) {
            return type;
        }
        return null;
    }

    private int weight(String scope) {
        if (SCOPE_ALL.equals(scope)) {
            return 3;
        }
        if (SCOPE_SUBORDINATE.equals(scope)) {
            return 2;
        }
        return 1;
    }

    private String currentTenantId() {
        try {
            return UserProvider.getUser() != null ? UserProvider.getUser().getTenantId() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
