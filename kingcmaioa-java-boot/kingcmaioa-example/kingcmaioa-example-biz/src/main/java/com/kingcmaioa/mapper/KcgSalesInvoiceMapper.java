package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgSalesInvoiceMapper extends SuperMapper<KcgSalesInvoiceEntity> {

    @Select("SELECT invoiceNo FROM mt_kcg_sales_invoice WHERE invoiceNo LIKE CONCAT(#{prefix}, '%') ORDER BY invoiceNo DESC LIMIT 1 FOR UPDATE")
    String findMaxInvoiceNoByPrefix(@Param("prefix") String prefix);
}
