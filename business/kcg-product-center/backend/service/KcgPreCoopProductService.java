package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgPreCoopProductEntity;
import com.kingcmaioa.model.kcgprecoopproduct.KcgPreCoopProductPagination;

import java.util.List;
import java.util.Map;

/**
 * 预合作商品（双审核入池）
 */
public interface KcgPreCoopProductService extends SuperService<KcgPreCoopProductEntity> {

    List<KcgPreCoopProductEntity> getList(KcgPreCoopProductPagination pagination);

    KcgPreCoopProductEntity getInfo(String id);

    /** 商品双审核均通过后：扫描关联供应商入预合作池（不要求供应商合作中） */
    int trySyncPreCoopByProduct(String productId);

    /** 按供应商扫描：关联商品双审核均通过则入池 */
    int trySyncPreCoopBySupplier(String supplierId);

    /** 商品任一审核驳回：失效该商品全部预合作记录 */
    int invalidateByProduct(String productId);

    /** 按供应商失效预合作记录（保留方法，业务侧不再因合作状态调用） */
    int invalidateBySupplier(String supplierId);

    /** 供应商详情：关联商品分页列表 */
    List<Map<String, Object>> listProductsBySupplier(
            String supplierId, com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination pagination);
}
