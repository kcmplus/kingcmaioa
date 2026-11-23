package com.kingcmaioa.mapper;

import java.util.List;
import java.util.Map;

/**
 * Read-only SQL for the store-sales flow dashboard.
 * All business values are bound parameters; only fixed SQL fragments are composed here.
 */
public class KcgSalesFlowSqlProvider {

    public String summary(Map<String, Object> params) {
        return "SELECT COUNT(DISTINCT f.productId) AS productCount, "
                + "COUNT(DISTINCT f.storeId) AS storeCount, "
                + "COUNT(DISTINCT f.soId) AS orderCount, "
                + "COUNT(1) AS lineCount FROM (" + flow(params) + ") f";
    }

    public String rows(Map<String, Object> params) {
        return "SELECT f.* FROM (" + flow(params) + ") f "
                + "ORDER BY f.shipDate DESC, f.soNo DESC, f.skuCode ASC "
                + "LIMIT #{q.pageSize} OFFSET #{q.offset}";
    }

    public String count(Map<String, Object> params) {
        return "SELECT COUNT(1) FROM (" + flow(params) + ") f";
    }

    public String byCurrency(Map<String, Object> params) {
        String flow = flow(params);
        return "SELECT amounts.currency, SUM(amounts.salesAmount) AS salesAmount, "
                + "SUM(amounts.invoiceAmount) AS invoiceAmount, "
                + "SUM(amounts.pendingInvoiceAmount) AS pendingInvoiceAmount "
                + "FROM ("
                + "SELECT COALESCE(NULLIF(f.salesCurrency, ''), 'USD') AS currency, "
                + "SUM(f.salesAmount) AS salesAmount, 0 AS invoiceAmount, "
                + "SUM(f.pendingInvoiceAmount) AS pendingInvoiceAmount "
                + "FROM (" + flow + ") f GROUP BY COALESCE(NULLIF(f.salesCurrency, ''), 'USD') "
                + "UNION ALL "
                + "SELECT COALESCE(NULLIF(f.invoiceCurrency, ''), 'USD') AS currency, "
                + "0 AS salesAmount, SUM(f.invoiceAmount) AS invoiceAmount, "
                + "0 AS pendingInvoiceAmount "
                + "FROM (" + flow + ") f WHERE f.invoiceCurrency IS NOT NULL "
                + "GROUP BY COALESCE(NULLIF(f.invoiceCurrency, ''), 'USD')"
                + ") amounts GROUP BY amounts.currency ORDER BY amounts.currency ASC";
    }

    public String byUnit(Map<String, Object> params) {
        return "SELECT COALESCE(NULLIF(f.baseUnit, ''), '—') AS unit, "
                + "SUM(f.shippedQty) AS shippedQty, SUM(f.returnedQty) AS returnedQty, "
                + "SUM(f.netSoldQty) AS netSoldQty "
                + "FROM (" + flow(params) + ") f "
                + "GROUP BY COALESCE(NULLIF(f.baseUnit, ''), '—') "
                + "ORDER BY shippedQty DESC";
    }

    public String byProduct(Map<String, Object> params) {
        return "SELECT f.productId AS id, f.productName AS name, f.skuCode, "
                + "MAX(f.baseUnit) AS unit, "
                + "SUM(f.shippedQty) AS shippedQty, SUM(f.netSoldQty) AS netSoldQty "
                + "FROM (" + flow(params) + ") f "
                + "GROUP BY f.productId, f.productName, f.skuCode "
                + "ORDER BY shippedQty DESC, f.skuCode ASC LIMIT 8";
    }

    public String bySales(Map<String, Object> params) {
        return "SELECT f.salesId AS id, f.salesName AS name, "
                + "COUNT(DISTINCT f.soId) AS orderCount "
                + "FROM (" + flow(params) + ") f "
                + "GROUP BY f.salesId, f.salesName "
                + "ORDER BY orderCount DESC, f.salesName ASC LIMIT 8";
    }

    public String byStore(Map<String, Object> params) {
        return "SELECT f.storeId AS id, f.storeName AS name, "
                + "COUNT(DISTINCT f.soId) AS orderCount "
                + "FROM (" + flow(params) + ") f "
                + "GROUP BY f.storeId, f.storeName "
                + "ORDER BY orderCount DESC, f.storeName ASC LIMIT 8";
    }

    private String flow(Map<String, Object> params) {
        return "SELECT CONCAT(so.f_id, '-', IFNULL(ol.productId, ''), '-', IFNULL(ol.skuCode, '')) AS flowKey, "
                + "so.f_id AS soId, so.soNo AS soNo, "
                + "COALESCE(NULLIF(so.ordererId, ''), so.f_creator_user_id) AS salesId, "
                + "COALESCE(NULLIF(so.ordererName, ''), so.f_creator_user_id) AS salesName, "
                + "so.storeId AS storeId, so.storeName AS storeName, "
                + "ol.productId AS productId, ol.skuCode AS skuCode, "
                + "MAX(ol.productName) AS productName, MAX(ol.baseUnit) AS baseUnit, "
                + "SUM(ol.shipQty) AS shippedQty, "
                + "MAX(IFNULL(ret.returnedQty, 0)) AS returnedQty, "
                + "GREATEST(SUM(ol.shipQty) - MAX(IFNULL(ret.returnedQty, 0)), 0) AS netSoldQty, "
                + "SUM(IFNULL(inv.invoiceQty, 0)) AS invoicedQty, "
                + "SUM(IFNULL(inv.invoiceAmount, 0)) AS invoiceAmount, "
                + "SUM(ol.salesAmount) AS salesAmount, "
                + "GREATEST(SUM(ol.salesAmount) - SUM(IFNULL(inv.invoiceAmount, 0)), 0) AS pendingInvoiceAmount, "
                + "MAX(so.currency) AS salesCurrency, MAX(inv.currency) AS invoiceCurrency, "
                + "GROUP_CONCAT(DISTINCT o.outNo ORDER BY o.outNo SEPARATOR ', ') AS outNos, "
                + "GROUP_CONCAT(DISTINCT o.deliveryNo ORDER BY o.deliveryNo SEPARATOR ', ') AS deliveryNos, "
                + "GROUP_CONCAT(DISTINCT inv.invoiceNos ORDER BY inv.invoiceNos SEPARATOR ', ') AS invoiceNos, "
                + "MAX(o.shipDate) AS shipDate, "
                + "SUM(IFNULL(dl.signedQty, 0)) AS signedQty, "
                + "MAX(d.status) AS deliveryStatus, "
                + "CASE WHEN SUM(IFNULL(inv.invoiceQty, 0)) <= 0 THEN 'not_invoiced' "
                + "WHEN SUM(IFNULL(inv.invoiceQty, 0)) < SUM(ol.shipQty) THEN 'partial' "
                + "ELSE 'invoiced' END AS invoiceStatus, "
                + "CASE WHEN SUM(IFNULL(inv.invoiceCount, 0)) <= 0 THEN '' "
                + "WHEN SUM(CASE WHEN inv.paymentStatus = 'cleared' THEN inv.invoiceCount ELSE 0 END) "
                + "= SUM(IFNULL(inv.invoiceCount, 0)) THEN 'cleared' "
                + "WHEN SUM(CASE WHEN inv.paymentStatus = 'pending_clear' THEN inv.invoiceCount ELSE 0 END) > 0 "
                + "THEN 'pending_clear' "
                + "WHEN SUM(CASE WHEN inv.paymentStatus = 'open' THEN inv.invoiceCount ELSE 0 END) > 0 "
                + "THEN 'open' ELSE 'not_due' END AS paymentStatus "
                + "FROM mt_kcg_store_out o "
                + "INNER JOIN mt_kcg_store_so so ON so.f_id = o.soId "
                + "AND so.f_tenant_id = #{tenantId} "
                + "INNER JOIN ("
                + "SELECT outId, productId, MAX(skuCode) AS skuCode, "
                + "MAX(productName) AS productName, MAX(baseUnit) AS baseUnit, "
                + "SUM(shipQty) AS shipQty, SUM(amount) AS salesAmount "
                + "FROM mt_kcg_store_out_line WHERE f_tenant_id = #{tenantId} "
                + "GROUP BY outId, productId"
                + ") ol ON ol.outId = o.f_id "
                + "LEFT JOIN mt_kcg_store_delivery d ON d.f_id = o.deliveryId "
                + "AND d.f_tenant_id = #{tenantId} "
                + "LEFT JOIN ("
                + "SELECT deliveryId, productId, SUM(signedQty) AS signedQty "
                + "FROM mt_kcg_store_delivery_line WHERE f_tenant_id = #{tenantId} "
                + "GROUP BY deliveryId, productId"
                + ") dl ON dl.deliveryId = d.f_id AND dl.productId = ol.productId "
                + "LEFT JOIN ("
                + "SELECT invoice_lines.outId, invoice_lines.productId, "
                + "SUM(invoice_lines.invoiceQty) AS invoiceQty, "
                + "SUM(invoice_lines.invoiceAmount) AS invoiceAmount, "
                + "COUNT(1) AS invoiceCount, "
                + "GROUP_CONCAT(invoice_lines.invoiceNo ORDER BY invoice_lines.invoiceNo SEPARATOR ', ') AS invoiceNos, "
                + "MAX(invoice_lines.currency) AS currency, "
                + "CASE WHEN SUM(CASE WHEN invoice_lines.paymentStatus = 'cleared' THEN 1 ELSE 0 END) "
                + "= COUNT(1) THEN 'cleared' "
                + "WHEN SUM(CASE WHEN invoice_lines.paymentStatus = 'pending_clear' THEN 1 ELSE 0 END) > 0 "
                + "THEN 'pending_clear' "
                + "WHEN SUM(CASE WHEN invoice_lines.paymentStatus = 'open' THEN 1 ELSE 0 END) > 0 "
                + "THEN 'open' ELSE 'not_due' END AS paymentStatus "
                + "FROM ("
                + "SELECT i.f_id AS invoiceId, i.outId AS outId, il.productId AS productId, "
                + "MAX(i.invoiceNo) AS invoiceNo, SUM(il.qty) AS invoiceQty, "
                + "SUM(il.amount) AS invoiceAmount, MAX(i.currency) AS currency, "
                + "MAX(i.paymentStatus) AS paymentStatus "
                + "FROM mt_kcg_sales_invoice i "
                + "INNER JOIN mt_kcg_sales_invoice_line il ON il.invoiceId = i.f_id "
                + "AND il.f_tenant_id = #{tenantId} "
                + "WHERE i.f_tenant_id = #{tenantId} "
                + "GROUP BY i.f_id, i.outId, il.productId"
                + ") invoice_lines "
                + "GROUP BY invoice_lines.outId, invoice_lines.productId"
                + ") inv ON inv.outId = o.f_id AND inv.productId = ol.productId "
                + "LEFT JOIN ("
                + "SELECT r.soId, rl.productId, SUM(rl.returnQty) AS returnedQty "
                + "FROM mt_kcg_store_return r "
                + "INNER JOIN mt_kcg_store_return_line rl ON rl.rtnId = r.f_id "
                + "AND rl.f_tenant_id = #{tenantId} "
                + "WHERE r.f_tenant_id = #{tenantId} AND r.status = 'confirmed' "
                + "GROUP BY r.soId, rl.productId"
                + ") ret ON ret.soId = so.f_id AND ret.productId = ol.productId "
                + "WHERE o.f_tenant_id = #{tenantId} "
                + "AND o.status = 'shipped' "
                + "AND IFNULL(so.status, '') <> 'cancelled' "
                + where(params)
                + "GROUP BY so.f_id, so.soNo, salesId, salesName, so.storeId, so.storeName, "
                + "ol.productId, ol.skuCode "
                + having(params);
    }

    private String where(Map<String, Object> params) {
        StringBuilder sql = new StringBuilder();
        Map<?, ?> query = query(params);
        if (query.get("startDate") != null) sql.append(" AND o.shipDate >= #{q.startDate}");
        if (query.get("endExclusive") != null) sql.append(" AND o.shipDate < #{q.endExclusive}");
        if (hasText(text(query, "salesId"))) sql.append(" AND COALESCE(NULLIF(so.ordererId, ''), so.f_creator_user_id) = #{q.salesId}");
        if (hasText(text(query, "storeId"))) sql.append(" AND so.storeId = #{q.storeId}");
        if (hasText(text(query, "keyword"))) sql.append(" AND ")
                .append(
                "(so.soNo LIKE CONCAT('%', #{q.keyword}, '%') "
                        + "OR so.storeName LIKE CONCAT('%', #{q.keyword}, '%') "
                        + "OR ol.skuCode LIKE CONCAT('%', #{q.keyword}, '%') "
                        + "OR ol.productName LIKE CONCAT('%', #{q.keyword}, '%'))");

        Object scopeObject = params.get("scopeStoreIds");
        if (scopeObject instanceof List<?>) {
            List<?> scopeStoreIds = (List<?>) scopeObject;
            if (scopeStoreIds.isEmpty()) {
                sql.append(" AND 1 = 0");
            } else {
                sql.append(" AND so.storeId IN (");
                for (int i = 0; i < scopeStoreIds.size(); i++) {
                    if (i > 0) sql.append(", ");
                    sql.append("#{scopeStoreIds[").append(i).append("]}");
                }
                sql.append(")");
            }
        }
        return sql.toString();
    }

    private String having(Map<String, Object> params) {
        Map<?, ?> query = query(params);
        String invoiceStatus = text(query, "invoiceStatus");
        String paymentStatus = text(query, "paymentStatus");
        StringBuilder sql = new StringBuilder();
        if (hasText(invoiceStatus)) {
            sql.append(" HAVING invoiceStatus = #{q.invoiceStatus}");
        }
        if (hasText(paymentStatus)) {
            sql.append(sql.length() == 0 ? " HAVING " : " AND ");
            sql.append("paymentStatus = #{q.paymentStatus}");
        }
        return sql.toString();
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private String text(Map<?, ?> query, String key) {
        Object value = query.get(key);
        return value == null ? null : String.valueOf(value).trim();
    }

    private Map<?, ?> query(Map<String, Object> params) {
        Object value = params.get("q");
        return value instanceof Map<?, ?> ? (Map<?, ?>) value : java.util.Collections.emptyMap();
    }
}
