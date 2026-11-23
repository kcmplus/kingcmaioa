package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.model.kcgproduct.KcgProductBatchLinkSupplierForm;
import com.kingcmaioa.model.kcgproduct.KcgProductForm;
import com.kingcmaioa.model.kcgproduct.KcgProductPagination;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 商品中心
 */
public interface KcgProductService extends SuperService<KcgProductEntity> {

    List<KcgProductEntity> getList(KcgProductPagination pagination);

    KcgProductEntity getInfo(String id);

    void create(KcgProductForm form);

    void update(String id, KcgProductForm form);

    void delete(String id);

    void batchDelete(List<String> ids);

    void moveToRecycleBin(List<String> ids);

    void restoreFromRecycleBin(List<String> ids);

    /** 启用中的供应商选项（编码/名称/结算/联系人） */
    List<Map<String, Object>> listSupplierOptions();

    /**
     * 批量关联供应商：对选中商品追加同一供应商（已关联则跳过）
     * @return linked / skipped / failed 统计与明细
     */
    Map<String, Object> batchLinkSupplier(KcgProductBatchLinkSupplierForm form);

    /**
     * 同步到采购线索池：将商品 clueSyncStatus 置为已同步，线索池仅展示已同步商品
     * @return synced / skipped / fail / message
     */
    Map<String, Object> syncCluePool(List<String> ids);

    /** 导出模板（CSV base64） */
    Map<String, Object> exportTemplate();

    /** 按筛选或勾选导出商品 */
    Map<String, Object> exportData(KcgProductPagination pagination, List<String> ids);

    /** 导入 CSV/Excel 文本行 */
    Map<String, Object> importData(MultipartFile file);

    /** 商品关联的各家供应商报价 */
    List<Map<String, Object>> listSupplierQuotes(String productId);

    /** 商品相关线索订单 */
    List<Map<String, Object>> listClueOrders(String productId);

    /** 商品相关门店/销售订单 */
    List<Map<String, Object>> listStoreOrders(String productId);

    /**
     * 按条码查重。存在时返回 {exists:true, id, productName, skuCode, supplierCount}，
     * 不存在返回 {exists:false}，前端据此提示“去该商品关联供应商”。
     */
    Map<String, Object> findByBarcode(String barcode, String excludeId);

    /**
     * 提交审核：draft/rejected → auditing。
     * @param type supplier=供应商审核，internal=内部审核（默认）
     */
    void submitAudit(String id, String type);

    /**
     * 审核：仅 auditing 可操作。
     * @param type supplier=供应商审核，internal=内部审核（默认）
     * @param pass true=通过；双方均通过后入预合作池；驳回则失效预合作
     */
    void audit(String id, String type, boolean pass, String comment);
}
