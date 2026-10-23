package com.kingcmaioa.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 门户趋势/分布聚合 SQL
 */
@Mapper
public interface KcgPortalMapper {

    @Select("SELECT DATE_FORMAT(f_creator_time,'%Y-%m-%d') AS d, COUNT(1) AS cnt "
            + "FROM mt_kcg_purchase "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY DATE_FORMAT(f_creator_time,'%Y-%m-%d') ORDER BY d")
    List<Map<String, Object>> trendPurchase(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT DATE_FORMAT(f_creator_time,'%Y-%m-%d') AS d, COUNT(1) AS cnt "
            + "FROM mt_kcg_domestic_inbound "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY DATE_FORMAT(f_creator_time,'%Y-%m-%d') ORDER BY d")
    List<Map<String, Object>> trendDomesticInbound(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT DATE_FORMAT(f_creator_time,'%Y-%m-%d') AS d, COUNT(1) AS cnt "
            + "FROM mt_kcg_store_so "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY DATE_FORMAT(f_creator_time,'%Y-%m-%d') ORDER BY d")
    List<Map<String, Object>> trendSales(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT IFNULL(NULLIF(poStatus,''),'未知') AS name, COUNT(1) AS value "
            + "FROM mt_kcg_purchase "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY IFNULL(NULLIF(poStatus,''),'未知')")
    List<Map<String, Object>> piePurchaseStatus(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT IFNULL(NULLIF(supplierStatus,''),'未知') AS name, COUNT(1) AS value "
            + "FROM mt_kcg_supplier "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY IFNULL(NULLIF(supplierStatus,''),'未知')")
    List<Map<String, Object>> pieSupplierStatus(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT IFNULL(NULLIF(status,''),'未知') AS name, COUNT(1) AS value "
            + "FROM mt_kcg_first_mile "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY IFNULL(NULLIF(status,''),'未知')")
    List<Map<String, Object>> pieFirstMileStatus(@Param("start") Date start, @Param("end") Date end);

    @Select("SELECT IFNULL(NULLIF(status,''),'未知') AS name, COUNT(1) AS value "
            + "FROM mt_kcg_store_so "
            + "WHERE f_creator_time >= #{start} AND f_creator_time < #{end} "
            + "GROUP BY IFNULL(NULLIF(status,''),'未知')")
    List<Map<String, Object>> pieSalesStatus(@Param("start") Date start, @Param("end") Date end);
}
