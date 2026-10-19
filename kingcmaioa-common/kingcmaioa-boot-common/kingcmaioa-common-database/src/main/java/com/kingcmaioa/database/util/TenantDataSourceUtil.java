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
package com.kingcmaioa.database.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.StrPool;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.baomidou.dynamic.datasource.ds.ItemDataSource;
import com.baomidou.dynamic.datasource.enums.DdConstants;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.model.interfaces.DbSourceOrDbLink;
import com.kingcmaioa.database.plugins.MySchemaInnerInterceptor;
import com.kingcmaioa.database.plugins.MyTenantLineInnerInterceptor;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbKingbase;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.exception.LoginException;
import com.kingcmaioa.exception.TenantInvalidException;
import com.kingcmaioa.model.tenant.TenantAuthorizeModel;
import com.kingcmaioa.model.tenant.TenantLinkModel;
import com.kingcmaioa.model.tenant.TenantMenuModel;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.util.IpUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.LockObjectUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.TenantProvider;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import com.kingcmaioa.util.data.DataSourceContextHolder;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.Select;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpStatus;
import org.springframework.util.Assert;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.locks.Lock;

/**
 * 租户数据工具类
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/10/13 16:16
 */
@Slf4j
public class TenantDataSourceUtil {
    
    public static final String DBLINK_KEY = "TenantInfo";
    
    public static final String MODULEID_KEY = "ModuleAuthorize";
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    
    private static final MyTenantLineInnerInterceptor MY_TENANT_LINE_INNER_INTERCEPTOR = SpringContext.getBean(
            MyTenantLineInnerInterceptor.class, false);
    
    private static final MySchemaInnerInterceptor MY_SCHEMA_INNER_INTERCEPTOR = SpringContext.getBean(
            MySchemaInnerInterceptor.class, false);
    
    private static boolean absentPermittionApi = false;
    
    private TenantDataSourceUtil() {
    }
    
    /**
     * 清空本地租户缓存信息
     */
    public static void clearLocalTenantInfo() {
        TenantHolder.clearLocalTenantCache();
        DataSourceContextHolder.clearDatasourceType();
    }
    
    /**
     * 设置租户信息到Redis缓存中
     *
     * @param tenantCode
     * @param tenant
     */
    public static void setCacheTenantInfo(String tenantCode, TenantVO tenant) {
        TenantProvider.putTenantCache(tenantCode, DBLINK_KEY, tenant);
    }
    
    /**
     * 设置租户菜单权限信息到Redis缓存中
     *
     * @param tenantCode
     * @param tenantAuthorizeModel
     */
    public static void setCacheModuleAuthorize(String tenantCode, TenantAuthorizeModel tenantAuthorizeModel) {
        TenantProvider.putTenantCache(tenantCode, MODULEID_KEY, tenantAuthorizeModel);
    }
    
    /**
     * 获取当前租户信息
     *
     * @return
     */
    public static TenantVO getTenantInfo() {
        return getTenantInfo(null);
    }
    
    /**
     * 设置租户信息到Redis缓存、线程缓存中
     *
     * @param tenantInfo
     */
    public static void setTenantInfo(TenantVO tenantInfo) {
        setCacheTenantInfo(tenantInfo.getEnCode(), tenantInfo);
        TenantHolder.setLocalTenantCache(tenantInfo);
        
    }
    
    /**
     * 从本地线程、Redis缓存或远程获取租户信息
     *
     * @param tenantCode
     * @return
     */
    public static TenantVO getTenantInfo(String tenantCode) {
        if (!isMultiTenancy()) {
            return null;
        }
        TenantVO tenantVO = TenantHolder.getLocalTenantCache();
        if (tenantVO == null && StringUtil.isEmpty(tenantCode)) {
            UserInfo userInfo = UserProvider.getUser();
            if (userInfo.getUserId() != null) {
                tenantCode = userInfo.getTenantId();
            }
        }
        if (StringUtil.isEmpty(tenantCode) && tenantVO == null) {
            return null;
        }
        if (tenantVO == null) {
            tenantVO = TenantDataSourceUtil.getCacheTenantInfo(tenantCode);
            if (tenantVO == null) {
                tenantVO = TenantDataSourceUtil.getRemoteTenantInfo(tenantCode);
            }
        }
        return tenantVO;
    }
    
    /**
     * 从Redis缓存中获取租户信息
     *
     * @param tenantCode
     * @return
     */
    public static TenantVO getCacheTenantInfo(String tenantCode) {
        return TenantProvider.getTenantCache(tenantCode, DBLINK_KEY);
    }
    
    /**
     * 从Redis缓存中获取租户信息
     *
     * @param tenantCode
     * @return
     */
    public static TenantAuthorizeModel getCacheModuleAuthorize(String tenantCode) {
        TenantAuthorizeModel tenantCache = TenantProvider.getTenantCache(tenantCode, MODULEID_KEY);
        return Optional.ofNullable(tenantCache).isPresent() ? tenantCache : new TenantAuthorizeModel();
    }
    
    /**
     * 从租户系统获取租户信息
     *
     * @param tenantCode
     * @return
     * @throws LoginException
     */
    public static TenantVO getRemoteTenantInfo(String tenantCode) throws LoginException {
        if (!isMultiTenancy()) {
            return null;
        }
        if (StringUtil.isEmpty(tenantCode)) {
            throw new LoginException(MsgCode.LOG114.get());
        }
        //新租户逻辑
        if (Objects.equals(CONFIG_VALUE_UTIL.getMultiTenancyVersion(), 2)) {
            return LoginSaasUtil.getRemoteTenantInfoNew(tenantCode);
        }
        
        Map<String, String> headers = new HashMap<>(2, 1);
        headers.put(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken());
        try {
            String ip = IpUtil.getIpAddr();
            if (StringUtil.isNotEmpty(ip) && !Objects.equals("127.0.0.1", ip)) {
                headers.put("X-Forwarded-For", ip);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        JSONObject object = null;
        try (HttpResponse execute = HttpRequest.get(CONFIG_VALUE_UTIL.getMultiTenancyUrl() + tenantCode)
                .addHeaders(headers)
                .execute()) {
            object = JSON.parseObject(execute.body());
        } catch (Exception e) {
            log.error("获取远端多租户信息失败: {}", e.getMessage());
        }
        if (object == null || "500".equals(object.get("code").toString())) {
            throw new LoginException(MsgCode.LOG105.get());
        }
        if (!"200".equals(object.getString("code"))) {
            log.error("获取多租户信息失败：{}", object.getString("msg"));
            JSONObject data = null;
            if (object.containsKey("data")) {
                data = object.getJSONObject("data");
            }
            throw new TenantInvalidException(object.getString("msg")).setData(data);
        }
        JSONObject resulList = object.getJSONObject("data");
        String name = "db_names";
        // 租户库名
        TenantVO vo;
        if (resulList.containsKey(name)) {
            JSONObject tenantData = resulList.getJSONObject(name);
            if (tenantData == null) {
                throw new TenantInvalidException();
            }
            vo = JsonUtil.getJsonToBean(tenantData, TenantVO.class);
            if (vo.getDbName() == null) {
                vo.setDbName((String) tenantData.get("java"));
            }
            vo.setWl_qrcode(resulList.getObject("wl_qrcode", new TypeReference<Map<String, String>>() {
            }));
            //过期时间
            if (resulList.containsKey("expiresTime")) {
                try {
                    String expiresTimeStr = resulList.getString("expiresTime");
                    if (expiresTimeStr.length() == 8) {
                        vo.setExpiresTime(Integer.parseInt(expiresTimeStr));
                    }
                } catch (Exception e) {
                    // 忽略错误
                }
            }
        } else {
            vo = new TenantVO();
            vo.setDbName(resulList.getString("java"));
        }
        if (Objects.equals(vo.getType(), TenantVO.REMOTE)) {
            //取主库库名作为租户库名
            TenantLinkModel masterLinkModel = vo.getLinkList()
                    .stream()
                    .filter(l -> !Objects.equals(1, l.getConfigType()))
                    .findFirst()
                    .get();
            DbLinkEntity masterLinkEntity = BeanUtil.copyProperties(masterLinkModel, DbLinkEntity.class);
            masterLinkEntity.setDbName(masterLinkModel.getServiceName());
            masterLinkEntity.setPrepareUrl(masterLinkModel.getConnectionStr());
            vo.setDbName(masterLinkEntity.getTenantDbName());
        } else {
            if (StringUtil.isEmpty(vo.getDbName())) {
                throw new TenantInvalidException().setLogMsg(MsgCode.LOG118.get());
            }
        }
        vo.setEnCode(tenantCode);
        TenantDataSourceUtil.setCacheTenantInfo(tenantCode, vo);
        if (!absentPermittionApi) {
            try (HttpResponse execute = HttpRequest.get(
                    CONFIG_VALUE_UTIL.getMultiTenancyUrl() + "authorize/" + tenantCode).addHeaders(headers).execute()) {
                switch (execute.getStatus()) {
                    case HttpStatus.SC_OK:
                        TenantMenuModel model = JsonUtil.getJsonToBean(execute.body(), TenantMenuModel.class);
                        TenantAuthorizeModel tenantAuthorizeModel = new TenantAuthorizeModel(model.getIds(),
                                model.getUrlAddressList());
                        TenantDataSourceUtil.setCacheModuleAuthorize(tenantCode, tenantAuthorizeModel);
                        break;
                    case HttpStatus.SC_NOT_FOUND:
                        absentPermittionApi = true;
                        log.error("租户系统不存在权限管理接口, 关闭权限请求功能");
                        break;
                    default:
                        log.error("获取远端多租户菜单权限失败: {}, {}", tenantCode, execute.body());
                }
            } catch (Exception e) {
                TenantDataSourceUtil.setCacheModuleAuthorize(tenantCode, new TenantAuthorizeModel());
                log.error("获取远端多租户菜单权限失败: {}, {}", tenantCode, e.getMessage());
            }
        }
        
        return vo;
    }
    
    /**
     * 获取租户指定库主库
     *
     * @param tenantCode
     * @return
     */
    public static TenantLinkModel getTenantAssignDataSource(String tenantCode) {
        List<TenantLinkModel> linkList = getTenantAssignDataSourceList(tenantCode);
        return linkList.stream().filter(link -> link.getConfigType().equals(0)).findFirst().orElse(null);
    }
    
    /**
     * 获取租户指定库列表
     *
     * @param tenantCode
     * @return
     */
    public static List<TenantLinkModel> getTenantAssignDataSourceList(String tenantCode) {
        if (isMultiTenancy()) {
            TenantVO tenantVO = getTenantInfo(tenantCode);
            return tenantVO != null ? tenantVO.getLinkList() : new ArrayList<>();
        }
        return Collections.emptyList();
    }
    
    /**
     * 切换租户， 先从Redis缓存中获取， 再从租户系统中获取
     *
     * @param tenantCode
     */
    public static TenantVO switchTenant(String tenantCode) {
        if (!isMultiTenancy()) {
            return null;
        }
        TenantHolder.clearLocalTenantCache();
        TenantVO tenantVO = TenantDataSourceUtil.getTenantInfo(tenantCode);
        switchTenant(tenantCode, tenantVO);
        return tenantVO;
    }
    
    /**
     * 切换租户
     */
    public static void switchTenant(String tenantCode, TenantVO tenantVO) throws LoginException {
        if (!isMultiTenancy()) {
            return;
        }
        if (!Optional.ofNullable(tenantVO).isPresent()) {
            throw new LoginException(MsgCode.LOG115.get());
        }
        boolean isAssign = Objects.equals(tenantVO.getType(), TenantVO.REMOTE);
        TenantHolder.setLocalTenantCache(tenantVO);
        try {
            initTenantAssignDataSource(tenantVO);
        } catch (SQLException e) {
            throw new LoginException(e.getMessage());
        }
        DataSourceContextHolder.setDatasource(tenantCode, tenantVO.getDbName(), isAssign);
    }
    
    /**
     * 获取库隔离模式的租户库名称
     *
     * @return
     */
    public static String getTenantSchema() {
        String result = StringUtils.EMPTY;
        if (isTenantSchema()) {
            result = getTenantName();
        }
        return result;
    }
    
    /**
     * 获取字段隔离的租户库名称, 非字段隔离返回默认值 0
     *
     * @return
     */
    public static String getTenantColumn() {
        String result = GlobalConst.DEFAULT_TENANT_VALUE;
        if (isTenantColumn()) {
            result = getTenantName();
        }
        return result;
    }
    
    /**
     * 获取当前租户名 字段模式返回对应数据库默认隔离实现方式的库名 Postgre、Kingbase模式隔离 Mysql、Sqlserver、Oracle、DM库隔离 租户指定数据源和Schema模式返回租户库名
     *
     * @return
     */
    public static String getTenantDbName() {
        String result = StringUtils.EMPTY;
        if (isMultiTenancy()) {
            if (isTenantColumn()) {
                DataSourceUtil dataSourceUtil = DynamicDataSourceUtil.getDataSourceUtil();
                switch (dataSourceUtil.getDbType()) {
                    case DbBase.POSTGRE_SQL:
                        result = StringUtil.isEmpty(dataSourceUtil.getDbSchema()) ? DbPostgre.DEF_SCHEMA
                                : dataSourceUtil.getDbSchema();
                        break;
                    case DbBase.KINGBASE_ES:
                        result = StringUtil.isEmpty(dataSourceUtil.getDbSchema()) ? DbKingbase.DEF_SCHEMA
                                : dataSourceUtil.getDbSchema();
                        break;
                    case DbBase.ORACLE:
                    default:
                        result = dataSourceUtil.getDbName();
                }
            } else {
                result = TenantHolder.getDatasourceName();
                result = convertSchemaName(result);
            }
        }
        return result;
    }
    
    public static void initDataSourceTenantDbName(DbSourceOrDbLink dataSourceUtil) {
        if (isMultiTenancy()) {
            if (isTenantAssignDataSource()) {
                return;
            }
            if (!(dataSourceUtil instanceof DataSourceUtil) || (dataSourceUtil instanceof DbLinkEntity && !"0".equals(
                    ((DbLinkEntity) dataSourceUtil).getId()) && ((DbLinkEntity) dataSourceUtil).getId() != null)) {
                return;
            }
            boolean isColumn = isTenantColumn();
            //默认库在多租户Schema模式情况下需要切库
            //字段多租户模式下， Schema为空设置默认值
            DataSourceUtil ds = (DataSourceUtil) dataSourceUtil;
            switch (ds.getDbType()) {
                case DbBase.POSTGRE_SQL:
                    if (isColumn) {
                        if (StringUtil.isEmpty(ds.getDbSchema())) {
                            ds.setDbSchema(DbPostgre.DEF_SCHEMA);
                        }
                    } else {
                        ds.setDbSchema(TenantDataSourceUtil.getTenantDbName());
                    }
                    break;
                case DbBase.KINGBASE_ES:
                    if (isColumn) {
                        if (StringUtil.isEmpty(ds.getDbSchema())) {
                            ds.setDbSchema(DbKingbase.DEF_SCHEMA);
                        }
                    } else {
                        ds.setDbSchema(TenantDataSourceUtil.getTenantDbName());
                    }
                    break;
                case DbBase.DM:
                case DbBase.ORACLE:
                    ds.setDbSchema(TenantDataSourceUtil.getTenantDbName());
                    break;
                default:
                    ds.setDbName(TenantDataSourceUtil.getTenantDbName());
            }
        }
        
    }
    
    /**
     * 获取当前租户名
     *
     * @return
     */
    public static String getTenantName() {
        String result = StringUtils.EMPTY;
        TenantVO tenantInfo = getTenantInfo();
        if (isMultiTenancy() && tenantInfo != null && !tenantInfo.isRemote()) {
            result = TenantHolder.getDatasourceName();
            result = convertSchemaName(result);
        }
        return result;
    }
    
    /**
     * 转换不同数据库租户模式名
     *
     * @param dbName
     * @return
     */
    public static String convertSchemaName(String dbName) {
        if (StringUtil.isNotEmpty(dbName)) {
            switch (Objects.requireNonNull(getDataSourceConfig()).getDbType()) {
                case DbBase.POSTGRE_SQL:
                    dbName = dbName.toLowerCase();
                    break;
                case DbBase.DM:
                case DbBase.ORACLE:
                    dbName = dbName.toUpperCase();
                    break;
                default:
                    break;
            }
        }
        return dbName;
    }
    
    /**
     * 初始化连接隔离数据源
     *
     * @throws SQLException
     */
    public static void initTenantAssignDataSource(TenantVO tenantVO) throws SQLException {
        if (isTenantAssignDataSource()) {
            String tenantId = TenantHolder.getDatasourceId();
            String dbKey = tenantId + StrPool.DASHED + DdConstants.MASTER;
            Lock lock = LockObjectUtil.lockObject(tenantId);
            lock.lock();
            try {
                if (!DynamicDataSourceUtil.getDynamicRoutingDataSource().getGroupDataSources().containsKey(dbKey)) {
                    List<String> list = new ArrayList<>(16);
                    List<TenantLinkModel> linkList = tenantVO.getLinkList();
                    Assert.notNull(linkList, MsgCode.FA035.get());
                    // 添加数据源信息到redis中
                    String mKey = dbKey + StrPool.UNDERLINE;
                    String sKey = tenantId + StrPool.DASHED + DdConstants.SLAVE + StrPool.UNDERLINE;
                    for (TenantLinkModel model : linkList) {
                        DbLinkEntity dbLinkEntity = model.toDbLink(new DbLinkEntity());
                        if ("0".equals(String.valueOf(model.getConfigType()))) {
                            dbLinkEntity.setId(mKey + dbLinkEntity.getId());
                        } else {
                            dbLinkEntity.setId(sKey + dbLinkEntity.getId());
                        }
                        try {
                            DataSource dataSource = DynamicDataSourceUtil.createDataSource(dbLinkEntity);
                            dataSource.getConnection().close();
                            list.add(String.valueOf(dbLinkEntity.getId()));
                            DynamicDataSourceUtil.getDynamicRoutingDataSource()
                                    .addDataSource(String.valueOf(dbLinkEntity.getId()), dataSource);
                        } catch (SQLException e) {
                            for (String s : list) {
                                try {
                                    DynamicDataSourceUtil.getDynamicRoutingDataSource().removeDataSource(s);
                                } catch (Exception exception) {
                                    exception.printStackTrace();
                                }
                            }
                            throw e;
                        }
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }
    
    /**
     * 移除当前租户的指定数据源信息
     */
    public static void removeAllAssignDataSource() {
        if (isTenantAssignDataSource()) {
            String tenantId = TenantHolder.getDatasourceId();
            String dbKey = tenantId + StrPool.DASHED + DdConstants.MASTER;
            TenantVO tenantVO = TenantDataSourceUtil.getTenantInfo();
            if (tenantVO != null) {
                List<TenantLinkModel> linkList = tenantVO.getLinkList();
                if (linkList != null) {
                    // 添加数据源信息到redis中
                    String mKey = dbKey + StrPool.UNDERLINE;
                    String sKey = tenantId + StrPool.DASHED + DdConstants.SLAVE + StrPool.UNDERLINE;
                    for (TenantLinkModel model : linkList) {
                        DbLinkEntity dbLinkEntity = model.toDbLink(new DbLinkEntity());
                        String key;
                        if ("0".equals(String.valueOf(model.getConfigType()))) {
                            key = mKey + dbLinkEntity.getId();
                        } else {
                            key = sKey + dbLinkEntity.getId();
                        }
                        try {
                            DataSource dataSource = DynamicDataSourceUtil.getDynamicRoutingDataSource()
                                    .getDataSources()
                                    .get(key);
                            if (dataSource instanceof ItemDataSource
                                    && ((ItemDataSource) dataSource).getRealDataSource() instanceof DruidDataSource) {
                                //Druid数据源如果正在获取数据源 有概率连接创建线程无法停止
                                ((DruidDataSource) ((ItemDataSource) dataSource).getRealDataSource()).setBreakAfterAcquireFailure(
                                        true);
                            }
                            DynamicDataSourceUtil.getDynamicRoutingDataSource().removeDataSource(key);
                        } catch (Exception e) {
                            e.getStackTrace();
                        }
                    }
                }
            } else {
                log.error("获取缓存租户库列表失败: {}", tenantId);
            }
        }
    }
    
    /**
     * 获取租户指定数据源 在连接池中的主库KEY
     *
     * @return
     */
    public static String getTenantAssignDataSourceMasterKeyName() {
        if (isTenantAssignDataSource()) {
            return TenantHolder.getDatasourceId() + StrPool.DASHED + DdConstants.MASTER;
        }
        return StringUtils.EMPTY;
    }
    
    public static boolean isMultiTenancy() {
        return CONFIG_VALUE_UTIL.isMultiTenancy();
    }
    
    public static boolean isTenantAssignDataSource() {
        TenantVO tenantInfo = getTenantInfo();
        return isMultiTenancy() && tenantInfo != null && tenantInfo.isRemote();
    }
    
    /**
     * 是否开启多租户, 且Column模式
     *
     * @return
     */
    public static boolean isTenantColumn() {
        TenantVO tenantInfo = getTenantInfo();
        return isMultiTenancy() && tenantInfo != null && tenantInfo.isColumn();
    }
    
    /**
     * 是否开启多租户, 且Schema模式
     *
     * @return
     */
    public static boolean isTenantSchema() {
        TenantVO tenantInfo = getTenantInfo();
        return isMultiTenancy() && tenantInfo != null && tenantInfo.isSchema();
    }
    
    /**
     * 将SQL语句添加多租户过滤
     *
     * @param sql
     * @return
     */
    public static String parseTenantSql(String sql) {
        if (isTenantColumn()) {
            try {
                Statement statement = CCJSqlParserUtil.parse(sql);
                if (statement instanceof Select) {
                    return MY_TENANT_LINE_INNER_INTERCEPTOR.parserSingle(sql, null);
                } else {
                    return MY_TENANT_LINE_INNER_INTERCEPTOR.parserMulti(sql, null);
                }
            } catch (JSQLParserException e) {
                e.getStackTrace();
            }
        } else if (isTenantSchema()) {
            return MY_SCHEMA_INNER_INTERCEPTOR.changeTable(sql);
        }
        return sql;
    }
    
    /**
     * 非多租户获取当前系统数据源配置, 多租户实例隔离情况下获取隔离连接配置
     *
     * @return
     */
    public static DbLinkEntity getDataSourceConfig() {
        if (CONFIG_VALUE_UTIL.isMultiTenancy() && isTenantAssignDataSource()) {
            TenantVO tenantInfo = getTenantInfo();
            if (tenantInfo == null) {
                return null;
            }
            List<TenantLinkModel> linkList = tenantInfo.getLinkList();
            if (CollUtil.isEmpty(linkList)) {
                return null;
            }
            TenantLinkModel tenantLinkModel = linkList.stream()
                    .filter(l -> !Objects.equals(1, l.getConfigType()))
                    .findFirst()
                    .orElse(new TenantLinkModel());
            tenantLinkModel.setId(null);
            return BeanUtil.copyProperties(tenantLinkModel, DbLinkEntity.class);
        }
        return DynamicDataSourceUtil.getDataSourceUtil().init();
    }
    
    /**
     * 官网租户短信验证码专用
     *
     * @param mobile 手机号
     * @param code   验证码
     * @param type   验证类型, 1:登录, 2:重置密码
     * @return
     */
    public static boolean checkOfficialSmsCode(String mobile, String code, int type) throws LoginException {
        String url;
        switch (type) {
            case 1:
                url = CONFIG_VALUE_UTIL.getMultiTenancyOfficialLoginCodeUrl();
                break;
            case 2:
                url = CONFIG_VALUE_UTIL.getMultiTenancyOfficialResetCodeUrl();
                break;
            default:
                throw new LoginException(MsgCode.LOG116.get());
        }
        JSONObject object = null;
        try (HttpResponse execute = HttpRequest.get(String.format("%s%s/%s", url, mobile, code)).execute()) {
            object = JSON.parseObject(execute.body());
        } catch (Exception e) {
            log.error("校验官网短信失败", e);
        }
        if (object == null || Objects.equals(500, object.getIntValue("code"))) {
            throw new LoginException(MsgCode.LOG105.get());
        }
        if (!Objects.equals(200, object.getIntValue("code"))) {
            throw new LoginException(MsgCode.LOG117.get(object.getString("msg")));
        }
        return true;
        
    }
    
}
