package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgSupplierEntity;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierForm;
import com.kingcmaioa.model.kcgsupplier.KcgSupplierPagination;

import java.util.List;

/**
 * 供应商中心
 */
public interface KcgSupplierService extends SuperService<KcgSupplierEntity> {

    List<KcgSupplierEntity> getList(KcgSupplierPagination pagination);

    KcgSupplierEntity getInfo(String id);

    /**
     * 按供应商名称查重（忽略大小写与首尾空格）。
     * 存在时返回 {exists:true, id, supplierName, supplierCode}，不存在返回 {exists:false}。
     */
    java.util.Map<String, Object> findByName(String supplierName, String excludeId);

    void create(KcgSupplierForm form);

    void update(String id, KcgSupplierForm form);

    void delete(String id);

    void batchDelete(List<String> ids);

    /**
     * 合作审核：仅允许对【合作审核中】的供应商操作。
     * @param pass true=通过→合作中，false=驳回→建联中
     */
    void audit(String id, boolean pass, String comment);

    /**
     * 批量合作审核：跳过非【合作审核中】记录，返回实际处理条数。
     */
    int batchAudit(List<String> ids, boolean pass, String comment);

    /**
     * 批量变更合作状态（仅更新状态字段，不触碰子表）。
     * @param ids            供应商主键列表
     * @param supplierStatus 目标状态
     * @param allowFrom      允许的来源状态（空则不校验）
     * @return 实际更新条数
     */
    int batchChangeStatus(List<String> ids, String supplierStatus, List<String> allowFrom);

    /**
     * 供应商关联单据：详情页底部展示已生成的需求单与采购单明细。
     * 返回 {clue:[...], purchase:[...]}，按创建时间倒序。
     */
    java.util.Map<String, Object> listRelatedOrders(String supplierId);

    /**
     * 供应商关联商品（商品总表，经 mt_kcg_product_supplier）。
     * 支持关键字 / 双审核状态 / 是否入池筛选与分页。
     */
    java.util.List<java.util.Map<String, Object>> listProducts(
            String supplierId, com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination pagination);
}
