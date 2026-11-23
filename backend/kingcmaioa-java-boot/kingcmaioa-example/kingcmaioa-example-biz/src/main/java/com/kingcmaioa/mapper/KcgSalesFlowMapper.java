package com.kingcmaioa.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import java.util.List;
import java.util.Map;

@Mapper
public interface KcgSalesFlowMapper {

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "summary")
    Map<String, Object> summary(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "byCurrency")
    List<Map<String, Object>> byCurrency(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "byUnit")
    List<Map<String, Object>> byUnit(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "byProduct")
    List<Map<String, Object>> byProduct(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "bySales")
    List<Map<String, Object>> bySales(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "byStore")
    List<Map<String, Object>> byStore(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "count")
    long count(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);

    @SelectProvider(type = KcgSalesFlowSqlProvider.class, method = "rows")
    List<Map<String, Object>> rows(
            @Param("q") Map<String, Object> query,
            @Param("scopeStoreIds") List<String> scopeStoreIds,
            @Param("tenantId") String tenantId);
}
