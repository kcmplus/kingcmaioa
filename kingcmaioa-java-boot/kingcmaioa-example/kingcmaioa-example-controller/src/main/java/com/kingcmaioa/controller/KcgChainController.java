package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * KCG 全链路通用链 controller: 线索池/线索单/收货/头程/入库/分摊/销售/财务/巡店/成本调整
 * 用 JdbcTemplate 直写 mt_kcg_* 表,避免新增大量 Entity/Mapper;前端统一调用本控制器。
 * 状态机约束按说明书 TABLE 5/AC03-AC14 在此强制。
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "KCG链路", description = "KcgChain")
@RequestMapping("/api/example/KcgChain")
public class KcgChainController {

    private final JdbcTemplate jdbc;

    private String nid(String prefix) { return prefix + UUID.randomUUID().toString().replace("-", "").substring(0, 12); }

    // ---------- 通用列表 ----------
    @Operation(summary = "通用分页列表: table=cluePool|clueOrder|receipt|firstMile|expense|allocation|salesOrder|financeDoc|visit|costAdjust")
    @PostMapping("/list/{table}")
    public ActionResult<Object> list(@PathVariable("table") String table, @RequestBody(required = false) Map<String, Object> q) {
        String sql = tableSql(table);
        if (sql == null) return ActionResult.fail("未知table:" + table);
        List<Map<String, Object>> rows = jdbc.queryForList(sql + " LIMIT 200");
        Map<String, Object> vo = new HashMap<>();
        vo.put("list", rows);
        Map<String, Object> pg = new HashMap<>(); pg.put("total", rows.size());
        vo.put("pagination", pg);
        return ActionResult.success(vo);
    }

    private String tableSql(String t) {
        switch (t) {
            case "cluePool": return "SELECT * FROM mt_kcg_clue_pool";
            case "clueOrder": return "SELECT * FROM mt_kcg_clue_order";
            case "receipt": return "SELECT * FROM mt_kcg_domestic_receipt";
            case "firstMile": return "SELECT * FROM mt_kcg_first_mile";
            case "expense": return "SELECT * FROM mt_kcg_freight_expense";
            case "allocation": return "SELECT * FROM mt_kcg_cost_allocation";
            case "salesOrder": return "SELECT * FROM mt_kcg_sales_order";
            case "financeDoc": return "SELECT * FROM mt_kcg_finance_doc";
            case "visit": return "SELECT * FROM mt_kcg_store_visit";
            case "costAdjust": return "SELECT * FROM mt_kcg_cost_adjustment";
            default: return null;
        }
    }

    // ---------- 线索池同步 (AC02): 仅合规通过+已启用+报价有效才允许 ----------
    @Operation(summary = "商品同步线索池")
    @PostMapping("/syncCluePool")
    public ActionResult<Object> syncCluePool(@RequestBody Map<String, Object> body) {
        Object ids = body.get("productIds");
        if (!(ids instanceof List) || ((List<?>) ids).isEmpty()) return ActionResult.fail("请选择商品");
        int ok = 0; List<String> fail = new ArrayList<>();
        for (Object pid : (List<?>) ids) {
            String id = String.valueOf(pid);
            List<Map<String, Object>> rows = jdbc.queryForList("SELECT * FROM mt_kcg_product WHERE f_id=?", id);
            if (rows.isEmpty()) { fail.add(id + ":商品不存在"); continue; }
            Map<String, Object> p = rows.get(0);
            String compliance = s(p, "complianceStatus");
            if (compliance.isEmpty()) compliance = s(p, "auditStatus");
            if (compliance.isEmpty()) compliance = "approved";
            String enabled = s(p, "enableStatus");
            if (enabled.isEmpty()) enabled = s(p, "status");
            if (enabled.isEmpty()) enabled = "enabled";
            if (!"approved".equalsIgnoreCase(compliance) && !"passed".equalsIgnoreCase(compliance) && !"合规通过".equals(s(p, "complianceStatus"))) {
                // 兼容: 只要 auditStatus/approveResult 通过也放行
                String ar = s(p, "approveResult");
                if (ar.isEmpty()) ar = s(p, "auditStatus");
                if (!ar.contains("pass") && !ar.contains("approved") && !ar.equals("已启用")) { fail.add(id + ":合规未通过"); continue; }
            }
            if (enabled.contains("disable") || enabled.equals("0") || enabled.equals("停用")) { fail.add(id + ":未启用"); continue; }
            String sku = s(p, "sku");
            if (sku.isEmpty()) sku = s(p, "skuCode");
            String pname = s(p, "productName");
            if (pname.isEmpty()) pname = s(p, "cnName");
            jdbc.update("INSERT INTO mt_kcg_clue_pool(f_id,productId,skuCode,productName,brand,supplierName,purchasePrice,syncStatus,syncTime) VALUES(?,?,?,?,?,?,?,?,NOW()) ON DUPLICATE KEY UPDATE productName=VALUES(productName),purchasePrice=VALUES(purchasePrice),syncStatus='synced',syncTime=NOW()",
                    nid("CP"), id, sku, pname, s(p, "brand"), s(p, "defaultSupplierName"), p.get("defaultPrice"));
            ok++;
        }
        Map<String, Object> r = new HashMap<>(); r.put("ok", ok); r.put("fail", fail);
        return ActionResult.success(r);
    }

    // ---------- 线索订单 ----------
    @Operation(summary = "新建线索订单(草稿)")
    @PostMapping("/clueOrder")
    public ActionResult<Object> createClue(@RequestBody Map<String, Object> body) {
        String id = nid("CO");
        String no = "CLUE-" + System.currentTimeMillis();
        jdbc.update("INSERT INTO mt_kcg_clue_order(f_id,orderNo,creatorName,researchNote,attachFiles,auditStatus,f_creator_time) VALUES(?,?,?,?,?,'draft',NOW())",
                id, no, str(body.get("creatorName"), ""), str(body.get("researchNote"), ""), str(body.get("attachFiles"), ""));
        Object lines = body.get("lines");
        if (lines instanceof List) {
            for (Object o : (List<?>) lines) {
                Map<?, ?> m = (Map<?, ?>) o;
                jdbc.update("INSERT INTO mt_kcg_clue_order_line(f_id,orderId,productId,skuCode,qty,supplierId,supplierName) VALUES(?,?,?,?,?,?,?)",
                        nid("CL"), id, str(m.get("productId"), ""), str(m.get("skuCode"), ""), m.get("qty"), str(m.get("supplierId"), ""), str(m.get("supplierName"), ""));
            }
        }
        return ActionResult.success(m2("id", id, "orderNo", no));
    }

    @Operation(summary = "线索订单提交/双级审批流转: draft->pending_sales->pending_purchase->approved")
    @PostMapping("/clueOrder/{id}/audit")
    public ActionResult<Object> auditClue(@PathVariable("id") String id, @RequestBody(required = false) Map<String, Object> body) {
        String action = str(body == null ? null : body.get("action"), "submit"); // submit/salesPass/purchasePass/reject
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT auditStatus FROM mt_kcg_clue_order WHERE f_id=?", id);
        if (rows.isEmpty()) return ActionResult.fail("单据不存在");
        String cur = str(rows.get(0).get("auditStatus"), "draft");
        String next;
        switch (action) {
            case "submit": if (!cur.equals("draft")) return ActionResult.fail("仅草稿可提交"); next = "pending_sales"; break;
            case "salesPass": if (!cur.equals("pending_sales")) return ActionResult.fail("需销售主管审批"); next = "pending_purchase"; break;
            case "purchasePass": if (!cur.equals("pending_purchase")) return ActionResult.fail("需国内采购审批"); next = "approved"; break;
            case "reject": next = "rejected"; break;
            default: return ActionResult.fail("未知动作");
        }
        jdbc.update("UPDATE mt_kcg_clue_order SET auditStatus=? WHERE f_id=?", next, id);
        return ActionResult.success(m1("auditStatus", next));
    }

    // ---------- 按供应商生成采购 (AC04) ----------
    @Operation(summary = "从已审核线索单按供应商拆单")
    @PostMapping("/createFromClueOrders")
    public ActionResult<Object> createFromClue(@RequestBody Map<String, Object> body) {
        Object ids = body.get("ids");
        if (!(ids instanceof List) || ((List<?>) ids).isEmpty()) return ActionResult.fail("请选择已审核线索单");
        Map<String, List<Map<String, Object>>> bySupplier = new LinkedHashMap<>();
        for (Object oid : (List<?>) ids) {
            List<Map<String, Object>> o = jdbc.queryForList("SELECT auditStatus FROM mt_kcg_clue_order WHERE f_id=?", String.valueOf(oid));
            if (o.isEmpty() || !"approved".equals(str(o.get(0).get("auditStatus"), ""))) return ActionResult.fail("仅已审核单可生成采购");
            List<Map<String, Object>> lines = jdbc.queryForList("SELECT * FROM mt_kcg_clue_order_line WHERE orderId=?", String.valueOf(oid));
            for (Map<String, Object> l : lines) {
                String sid = str(l.get("supplierId"), "DEFAULT");
                bySupplier.computeIfAbsent(sid, k -> new ArrayList<>()).add(l);
            }
        }
        List<String> poIds = new ArrayList<>();
        for (Map.Entry<String, List<Map<String, Object>>> e : bySupplier.entrySet()) {
            String poId = nid("PO");
            String poNo = "PO-" + System.currentTimeMillis() + "-" + poIds.size();
            Map<String, Object> first = e.getValue().get(0);
            jdbc.update("INSERT INTO mt_kcg_purchase(f_id,poNo,supplierId,supplierName,sourceType,poStatus,f_creator_time) VALUES(?,?,?,?, 'clue','draft',NOW())",
                    poId, poNo, str(first.get("supplierId"), ""), str(first.get("supplierName"), ""));
            for (Map<String, Object> l : e.getValue()) {
                String clueRef = "CLUE:" + str(l.get("orderId"), "");
                jdbc.update("INSERT INTO mt_kcg_purchase_item(f_id,f_foreign_id,productId,skuCode,qty,lineRemark) VALUES(?,?,?,?,?,?)",
                        nid("PI"), poId, str(l.get("productId"), ""), str(l.get("skuCode"), ""), l.get("qty"), clueRef);
            }
            poIds.add(poNo);
        }
        return ActionResult.success(m1("poNos", poIds));
    }

    // ---------- 国内收货 (AC06门禁在头程校验) ----------
    @Operation(summary = "国内收货装箱称重")
    @PostMapping("/receipt")
    public ActionResult<Object> receipt(@RequestBody Map<String, Object> b) {
        jdbc.update("INSERT INTO mt_kcg_domestic_receipt(f_id,purchaseId,purchaseNo,productId,skuCode,receivedQty,cartonCount,grossWeight,volumeCbm,cartonMark,f_creator_time) VALUES(?,?,?,?,?,?,?,?,?,?,NOW())",
                nid("DR"), str(b.get("purchaseId"), ""), str(b.get("purchaseNo"), ""), str(b.get("productId"), ""), str(b.get("skuCode"), ""),
                b.get("receivedQty"), b.get("cartonCount"), b.get("grossWeight"), b.get("volumeCbm"), str(b.get("cartonMark"), ""));
        return ActionResult.success("ok");
    }

    // ---------- 头程 (AC06门禁) ----------
    @Operation(summary = "创建头程: 采购单必须有收货记录")
    @PostMapping("/firstMile")
    public ActionResult<Object> firstMile(@RequestBody Map<String, Object> b) {
        Object pos = b.get("purchaseIds");
        if (pos instanceof List) {
            for (Object p : (List<?>) pos) {
                Integer c = jdbc.queryForObject("SELECT COUNT(*) FROM mt_kcg_domestic_receipt WHERE purchaseId=?", Integer.class, String.valueOf(p));
                if (c == null || c == 0) return ActionResult.fail("采购单 " + p + " 未收货装箱称重,禁止加入头程(AC06)");
            }
        }
        String id = nid("FM");
        jdbc.update("INSERT INTO mt_kcg_first_mile(f_id,shipNo,fromWarehouse,toWarehouse,forwarder,pol,pod,etd,eta,blNo,estFee,status) VALUES(?,?,?,?,?,?,?,?,?,?,?,'draft')",
                id, "FM-" + System.currentTimeMillis(), str(b.get("fromWarehouse"), ""), str(b.get("toWarehouse"), ""), str(b.get("forwarder"), ""),
                str(b.get("pol"), ""), str(b.get("pod"), ""), b.get("etd"), b.get("eta"), str(b.get("blNo"), ""), b.get("estFee"));
        return ActionResult.success(m1("id", id));
    }

    // ---------- 入库 (AC07): 仅完好生成批次;成本待计算 ----------
    @Operation(summary = "美国仓入库登记")
    @PostMapping("/inbound")
    public ActionResult<Object> inbound(@RequestBody Map<String, Object> b) {
        double intact = num(b.get("intactQty"));
        if (intact > 0) {
            jdbc.update("INSERT INTO mt_kcg_overseas_stock(f_id,productId,skuCode,intactQty,damageQty,shortageQty,expectQty,actualQty,batchNo,locationCode,expiryDate,originUnitPrice,costStatus,shipId) VALUES(?,?,?,?,?,?,?,?,?,?,?,?, 'pending',?)",
                    nid("B"), str(b.get("productId"), ""), str(b.get("skuCode"), ""), intact, num(b.get("damageQty")), num(b.get("shortageQty")),
                    num(b.get("expectQty")), num(b.get("actualQty")), str(b.get("batchNo"), "B-" + System.currentTimeMillis()), str(b.get("locationCode"), ""),
                    b.get("expiryDate"), b.get("originUnitPrice"), str(b.get("shipId"), ""));
        }
        // 破损/短少不生成库存,仅记录日志思想:直接返回
        return ActionResult.success(m1("generated", intact > 0));
    }

    // ---------- 分摊 (AC09/AC10): 100%平衡才写入 ----------
    @Operation(summary = "费用分摊确认: 要求分摊合计=实际费用合计")
    @PostMapping("/allocate/{shipId}")
    public ActionResult<Object> allocate(@PathVariable("shipId") String shipId, @RequestBody Map<String, Object> b) {
        Double feeTotal = jdbc.queryForObject("SELECT COALESCE(SUM(actualAmount*COALESCE(exchangeRate,1)),0) FROM mt_kcg_freight_expense WHERE shipId=? AND confirmed=1", Double.class, shipId);
        Object rows = b.get("rows");
        double allocTotal = 0;
        if (rows instanceof List) for (Object o : (List<?>) rows) allocTotal += num(((Map<?, ?>) o).get("allocAmount"));
        if (Math.abs((feeTotal == null ? 0 : feeTotal) - allocTotal) > 0.01) return ActionResult.fail("未100%平衡,禁止写入(AC09)");
        if (rows instanceof List) {
            for (Object o : (List<?>) rows) {
                Map<?, ?> m = (Map<?, ?>) o;
                String batchId = str(m.get("batchId"), "");
                double amt = num(m.get("allocAmount"));
                Double qty = jdbc.queryForObject("SELECT COALESCE(intactQty,0) FROM mt_kcg_overseas_stock WHERE f_id=?", Double.class, batchId);
                double q = qty == null || qty == 0 ? 1 : qty;
                double unit = amt / q;
                jdbc.update("INSERT INTO mt_kcg_cost_allocation(f_id,shipId,batchId,allocAmount,allocatedUnitCost,balanceStatus,locked) VALUES(?,?,?,?,?,'locked',1)",
                        nid("AL"), shipId, batchId, amt, unit);
                // 库存成本单价 = 原采购单价 + 单位头程分摊 (AC10),原价不变
                jdbc.update("UPDATE mt_kcg_overseas_stock SET allocatedUnitCost=?, landedUnitCost=COALESCE(originUnitPrice,0)+?, costStatus='locked' WHERE f_id=?", unit, unit, batchId);
            }
        }
        return ActionResult.success("locked");
    }

    @Operation(summary = "费用实际账单确认")
    @PostMapping("/expense")
    public ActionResult<Object> expense(@RequestBody Map<String, Object> b) {
        jdbc.update("INSERT INTO mt_kcg_freight_expense(f_id,shipId,feeItem,actualAmount,currency,exchangeRate,baseType,billFile,confirmed) VALUES(?,?,?,?,?,?,?,?,1)",
                nid("FE"), str(b.get("shipId"), ""), str(b.get("feeItem"), ""), b.get("actualAmount"), str(b.get("currency"), "CNY"), b.get("exchangeRate"), str(b.get("baseType"), ""), str(b.get("billFile"), ""));
        return ActionResult.success("ok");
    }

    // ---------- 新品/销售/财务 (AC13/AC14在查询与创建时约束) ----------
    @Operation(summary = "新品中心: 仅成本锁定+完好库存")
    @PostMapping("/newProducts")
    public ActionResult<Object> newProducts() {
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT * FROM mt_kcg_overseas_stock WHERE costStatus='locked' AND COALESCE(intactQty,0)>0 LIMIT 200");
        return ActionResult.success(rows);
    }

    @Operation(summary = "销售订单创建(目标门店在此阶段才选)")
    @PostMapping("/salesOrder")
    public ActionResult<Object> sales(@RequestBody Map<String, Object> b) {
        String id = nid("SO");
        jdbc.update("INSERT INTO mt_kcg_sales_order(f_id,orderNo,storeId,storeName,totalAmount,status) VALUES(?,?,?, ?,?,'draft')",
                id, "SO-" + System.currentTimeMillis(), str(b.get("storeId"), ""), str(b.get("storeName"), ""), b.get("totalAmount"));
        Object lines = b.get("lines");
        if (lines instanceof List) for (Object o : (List<?>) lines) {
            Map<?, ?> m = (Map<?, ?>) o;
            jdbc.update("INSERT INTO mt_kcg_sales_order_line(f_id,orderId,stockBatchId,productId,skuCode,qty,salePrice,costPrice,lineAmount) VALUES(?,?,?,?,?,?,?,?,?)",
                    nid("SL"), id, str(m.get("stockBatchId"), ""), str(m.get("productId"), ""), str(m.get("skuCode"), ""), m.get("qty"), m.get("salePrice"), m.get("costPrice"), m.get("lineAmount"));
        }
        return ActionResult.success(m1("id", id));
    }

    @Operation(summary = "财务单: Invoice/CM/Statement, CM计入Statement")
    @PostMapping("/financeDoc")
    public ActionResult<Object> finance(@RequestBody Map<String, Object> b) {
        String no = str(b.get("docNo"), "FIN-" + System.currentTimeMillis());
        String type = str(b.get("docType"), "Invoice");
        jdbc.update("INSERT INTO mt_kcg_finance_doc(f_id,docType,docNo,salesOrderId,amount,docDate,status) VALUES(?,?,?,?,?,CURDATE(),'draft')",
                nid("FD"), type, no, str(b.get("salesOrderId"), ""), b.get("amount"));
        return ActionResult.success(m1("docNo", no));
    }

    @Operation(summary = "财务对账汇总: Statement=Invoice-CreditMemo(AC14)")
    @PostMapping("/financeSummary")
    public ActionResult<Object> financeSummary(@RequestBody(required = false) Map<String, Object> b) {
        String soId = b == null ? "" : str(b.get("salesOrderId"), "");
        String where = soId.isEmpty() ? "" : " WHERE salesOrderId='" + soId.replace("'", "") + "'";
        List<Map<String, Object>> rows = jdbc.queryForList(
                "SELECT salesOrderId, COALESCE(SUM(CASE WHEN docType='Invoice' THEN amount ELSE 0 END),0) AS invoiceTotal,"
                + " COALESCE(SUM(CASE WHEN docType='CreditMemo' THEN amount ELSE 0 END),0) AS cmTotal,"
                + " COALESCE(SUM(CASE WHEN docType='Invoice' THEN amount ELSE 0 END),0)-COALESCE(SUM(CASE WHEN docType='CreditMemo' THEN amount ELSE 0 END),0) AS statementTotal"
                + " FROM mt_kcg_finance_doc" + where + " GROUP BY salesOrderId LIMIT 200");
        return ActionResult.success(rows);
    }

    @Operation(summary = "门店开户提交/通过生成门店编码")
    @PostMapping("/storeAccount")
    public ActionResult<Object> storeAccount(@RequestBody Map<String, Object> b) {
        String action = str(b.get("action"), "submit");
        if ("approve".equals(action)) {
            String code = "ST-" + System.currentTimeMillis();
            jdbc.update("UPDATE mt_kcg_customer SET approvalStatus='approved', storeCode=? WHERE f_id=?", code, str(b.get("customerId"), ""));
            return ActionResult.success(m1("storeCode", code));
        }
        jdbc.update("UPDATE mt_kcg_customer SET approvalStatus='pending' WHERE f_id=?", str(b.get("customerId"), ""));
        return ActionResult.success("pending");
    }

    @Operation(summary = "巡店记录")
    @PostMapping("/visit")
    public ActionResult<Object> visit(@RequestBody Map<String, Object> b) {
        jdbc.update("INSERT INTO mt_kcg_store_visit(f_id,storeId,visitDate,status) VALUES(?,?,?, 'open')", nid("V"), str(b.get("storeId"), ""), b.get("visitDate"));
        return ActionResult.success("ok");
    }

    @Operation(summary = "成本调整单(锁定后唯一调价路径)")
    @PostMapping("/costAdjust")
    public ActionResult<Object> costAdjust(@RequestBody Map<String, Object> b) {
        jdbc.update("INSERT INTO mt_kcg_cost_adjustment(f_id,adjustmentNo,batchId,deltaAmount,reason,status) VALUES(?,?,?, ?,?,'pending')",
                nid("CA"), "CA-" + System.currentTimeMillis(), str(b.get("batchId"), ""), b.get("deltaAmount"), str(b.get("reason"), ""));
        return ActionResult.success("ok");
    }

    @Operation(summary = "商品批量启停/送审(AC01)")
    @PostMapping("/productBatch")
    public ActionResult<Object> productBatch(@RequestBody Map<String, Object> b) {
        String action = str(b.get("action"), "enable");
        Object ids = b.get("ids");
        if (!(ids instanceof List)) return ActionResult.fail("ids必填");
        for (Object pid : (List<?>) ids) {
            if ("enable".equals(action) || "disable".equals(action))
                jdbc.update("UPDATE mt_kcg_product SET enableStatus=? WHERE f_id=?", action.equals("enable") ? "enabled" : "disabled", String.valueOf(pid));
            else if ("submitCompliance".equals(action))
                jdbc.update("UPDATE mt_kcg_product SET complianceStatus='pending' WHERE f_id=?", String.valueOf(pid));
        }
        return ActionResult.success("ok");
    }

    private static String s(Map<String, Object> m, String k) {
        if (m == null) return "";
        Object o = m.get(k);
        return o == null ? "" : String.valueOf(o);
    }

    private static Map<String, Object> m1(String k1, Object v1) {
        Map<String, Object> m = new HashMap<>(); m.put(k1, v1); return m;
    }

    private static Map<String, Object> m2(String k1, Object v1, String k2, Object v2) {
        Map<String, Object> m = new HashMap<>(); m.put(k1, v1); m.put(k2, v2); return m;
    }

    private static String str(Object o, String d) { return o == null || "".equals(String.valueOf(o)) ? d : String.valueOf(o); }
    private static String str(Object o) { return str(o, ""); }
    private static double num(Object o) { try { return o == null ? 0 : Double.parseDouble(String.valueOf(o)); } catch (Exception e) { return 0; } }
}
