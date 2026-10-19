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

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.model.dto.JdbcResult;
import com.kingcmaioa.database.model.dto.ModelDTO;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.interfaces.JdbcCreUpDel;
import com.kingcmaioa.database.model.interfaces.JdbcGetMod;
import com.kingcmaioa.database.model.page.JdbcPageMod;
import com.kingcmaioa.database.sql.util.SqlFastUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.context.SpringContext;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JDBC Dynamic
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.3
 * @copyright 高玥贸易有限公司
 * @date 2024/10/10
 */
@Slf4j
public class JdbcUtil {
    
    private static final String SELECT_MAPPER = "com.kingcmaioa.database.mapper.JdbcMapper.getListSql";
    
    private static final String UPDATE_MAPPER = "com.kingcmaioa.database.mapper.JdbcMapper.updateSql";
    
    private static final String UPDATE_MAPPERS = "com.kingcmaioa.database.mapper.JdbcMapper.updatesSql";
    
    private static final String DELETE_MAPPER = "com.kingcmaioa.database.mapper.JdbcMapper.deleteSql";
    
    private static final String INSERT_MAPPER = "com.kingcmaioa.database.mapper.JdbcMapper.insertSql";
    
    private JdbcUtil() {
    }
    
    private static SqlSessionFactory getSqlSessionFactory() {
        return SpringContext.getBean(SqlSessionFactory.class);
    }
    
    /**
     * 批量执行一条SQL语句(适合增、删、改) CRUD：增加(Create)、检索(Retrieve)、更新(Update)、删除(Delete)
     *
     * @return 返回值：i>0 成功条数，i=0 执行失败
     */
    public static int creUpDe(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try {
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(UPDATE_MAPPER, dto.getMapParams());
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    /**
     * update更新语句
     */
    public static int update(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try {
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(UPDATE_MAPPERS, dto.getMapParams());
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    public static int delete(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try {
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(DELETE_MAPPER, dto.getMapParams());
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    public static int insert(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try {
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(INSERT_MAPPER, dto.getMapParams());
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    /**
     * 同一条语句批量执行 同数据源
     *
     * @param dto SQL语句参数对象
     * @return 执行结果
     * @throws SQLException ignore
     */
    public static int[] creUpDeBatchOneSql(PrepSqlDTO dto) throws SQLException {
        @Cleanup Connection conn = ConnUtil.getConnOrDefault(dto.getDbLinkEntity());
        return JdbcCreUpDel.get(conn, () -> {
            @Cleanup PreparedStatement statement = conn.prepareStatement(dto.getSql());
            for (List<?> data : dto.getMultiDataList()) {
                JdbcCreUpDel.setData(statement, data);
                statement.addBatch();
            }
            return statement.executeBatch();
        });
    }
    
    /*========================query查询语句==============================*/
    
    /*============ 模式一：MapList ============*/
    
    /**
     * 通用：单字段多条查询
     */
    public static JdbcResult<List<Map<String, Object>>> queryList(PrepSqlDTO dto) {
        return new JdbcResult<>(jdbcResult -> {
            try {
                return JdbcUtil.getMybatisModel0(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsAlias());
            } catch (SQLException e) {
                throw new DataException(e.getMessage());
            }
        });
    }
    
    /**
     * 通用：单字段单条查询
     */
    public static Map<String, Object> queryOne(PrepSqlDTO dto) {
        List<Map<String, Object>> mapList = queryList(dto).get();
        return !mapList.isEmpty() ? mapList.get(0) : new HashMap<>();
    }
    
    /**
     * 查单条Int类型返回值
     */
    public static Integer queryOneInt(PrepSqlDTO dto, String keyWord) {
        Map<String, Object> map = queryOne(dto);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> mapEntity : map.entrySet()) {
                if (mapEntity.getKey().equalsIgnoreCase(keyWord)) {
                    return Integer.parseInt(String.valueOf(mapEntity.getValue()));
                }
            }
        }
        throw new DataException(MsgCode.FA020.get());
    }
    
    public static JdbcResult<JdbcPageMod> queryPage(PrepSqlDTO dto, String sortType, Integer currentPage,
            Integer pageSize) {
        final String finalSortType = sortType;
        return new JdbcResult<>(jdbcResult -> {
            String sortTypeStr = finalSortType;
            String orderSign = null;
            String dbEncode = dto.getDbLinkEntity().getDbType();
            String[] split = sortTypeStr.split(",");
            if (split.length > 1) {
                sortTypeStr = split[0];
                orderSign = split[1];
            }
            String selectSql = "";
            JdbcPageMod pageModel = new JdbcPageMod();
            try {
                String[] sqlArray = SqlFastUtil.getPageSql(dbEncode, dto.getSql(), sortTypeStr, orderSign, currentPage,
                        pageSize);
                selectSql = sqlArray[0];
                //方便测试打印到控制台
                dto.setSql(selectSql);
                List<?> resultData = getMybatisModel0(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsAlias());
                pageModel.setDataList(resultData);
                selectSql = sqlArray[1];
                dto.setSql(selectSql);
                pageModel.setTotalRecord(queryOneInt(dto, DbAliasEnum.TOTAL_RECORD.getAlias(dbEncode)));
                pageModel.setCurrentPage(currentPage);
                pageModel.setPageSize(pageSize);
            } catch (Exception e) {
                log.error("在线列表sql语句错误：" + selectSql);
                throw new DataException(MsgCode.DB017.get(selectSql));
            }
            return pageModel;
        });
    }
    
    public static <T extends JdbcGetMod> JdbcResult<Pagination> queryModelPage(PrepSqlDTO dto, Pagination pagination,
            Class<T> modType) throws SQLException {
        String dbEncode = dto.getDbLinkEntity().getDbType();
        String[] sqlArray = SqlFastUtil.getPageSql(dbEncode, dto.getSql(), pagination);
        List<T> list = getMybatisModel2(dto.setSql(sqlArray[0]), modType);
        Integer total = queryOneInt(dto.setSql(sqlArray[1]), DbAliasEnum.TOTAL_RECORD.getAlias(dbEncode));
        return new JdbcResult<>(jdbcResult -> {
            pagination.setData(list, total);
            return pagination;
        });
    }
    
    /*============ 模式二：JdbcColumnModel ============*/
    
    /**
     * 专用：查询模板 说明：DbJdbcModel对象，为通用的数据返回对象，每条信息不同字段对应的数据，包含此相应字段的信息
     */
    public static JdbcResult<List<List<JdbcColumnModel>>> queryJdbcColumns(PrepSqlDTO dto) {
        return new JdbcResult<>(jdbcResult -> {
            try {
                return getMybatisModel1(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsValue());
            } catch (SQLException e) {
                return new ArrayList<>();
            }
        });
    }
    
    /*============ 模式三：JdbcColumnModel ============*/
    
    /**
     * 自定义模板查询
     */
    public static <T extends JdbcGetMod> List<T> queryCustomMods(PrepSqlDTO dto, Class<T> modType) throws SQLException {
        return getMybatisModel2(dto, modType);
    }
    
    /*=========================== 基础方法 ==========================*/
    
    /**
     * 模式一： ResultSet转Map
     *
     * @return 结果集的Map集合
     */
    public static List<Map<String, Object>> getMybatisModel0(PrepSqlDTO dto, Boolean isLowercase, Boolean isAlias)
            throws SQLException {
        dto.switchConn();
        try {
            List<Map<String, Object>> mapMods = new ArrayList<>();
            ResultHandler<?> handler = handle -> {
                try {
                    ResultSet rs = ResetSetHolder.getResultSet();
                    ResultSetMetaData md = rs.getMetaData();
                    Map<String, Object> map = new HashMap<>();
                    //获取字段集合信息
                    int columnCount = md.getColumnCount();
                    for (int i = 1; i <= columnCount; i++) {
                        String fieldName = Boolean.TRUE.equals(isAlias) ? md.getColumnLabel(i) : md.getColumnName(i);
                        fieldName = Boolean.TRUE.equals(isLowercase) ? fieldName.toLowerCase() : fieldName;
                        map.put(fieldName, XSSEscape.escapeObj(rs.getObject(i)));
                    }
                    mapMods.add(map);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            return mapMods;
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    /**
     * 模式二： 内置基础结果对象 （包含类型）
     *
     * @return 包含字段信息的结果集对象
     */
    public static List<List<JdbcColumnModel>> getMybatisModel1(PrepSqlDTO dto, Boolean isLowercase, Boolean isValue)
            throws SQLException {
        dto.switchConn();
        try {
            List<List<JdbcColumnModel>> includeFieldMods = new ArrayList<>();
            ResultHandler<?> handler = handle -> {
                try {
                    ResultSet rs = ResetSetHolder.getResultSet();
                    do {
                        includeFieldMods.add(JdbcColumnModel.getList(rs, isLowercase, isValue));
                    } while (rs.next());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            return includeFieldMods;
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
    /**
     * 模式三： 获取自定义对象模型集合
     *
     * @param <T> 自定义对象模型类型
     * @return 自定义对象集合
     * @throws SQLException ignore
     */
    public static <T extends JdbcGetMod> List<T> getMybatisModel2(PrepSqlDTO dto, Class<T> modType)
            throws SQLException {
        dto.switchConn();
        try {
            List<T> customMods = new ArrayList<>();
            String dbEncode = dto.getDbLinkEntity().getDbType();
            ResultHandler<?> handler = handle -> {
                try {
                    T t = modType.getDeclaredConstructor().newInstance();
                    t.setMod(new ModelDTO(ResetSetHolder.getResultSet(), dbEncode));
                    t = XSSEscape.escapeObj(t);
                    customMods.add(t);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };
            
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            //返回值：自定义jdbc模型对象
            return customMods;
        } finally {
            dto.clearSwitchDataSource();
        }
    }
    
}
