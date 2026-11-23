package com.kingcmaioa.service;

import com.kingcmaioa.entity.KcgArPaymentEntity;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.entity.KcgCustStatementEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.model.kcgfinance.KcgFinancePagination;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 财务对账：发票 / Credit Memo / 收款 / 结算单
 */
public interface KcgFinanceService {

    /** 出库确认后自动开票（幂等） */
    KcgSalesInvoiceEntity createInvoiceFromOutbound(KcgStoreOutEntity out, String deliveryId, String deliveryNo);

    /** 退货验收后自动生成 CM（幂等） */
    KcgCreditMemoEntity createCreditMemoFromReturn(KcgStoreReturnEntity rtn);

    List<KcgSalesInvoiceEntity> listInvoice(KcgFinancePagination pagination);

    Map<String, Object> invoiceDetail(String id);

    List<KcgCreditMemoEntity> listCreditMemo(KcgFinancePagination pagination);

    Map<String, Object> creditMemoDetail(String id);

    void confirmCreditMemo(String id);

    Map<String, Object> createPayment(Map<String, Object> body);

    List<KcgArPaymentEntity> listPayment(KcgFinancePagination pagination);

    Map<String, Object> generateStatement(Map<String, Object> body);

    /** 生成前预览：返回账期内将汇总的发票/贷项/收款条数与金额 */
    Map<String, Object> previewStatement(Map<String, Object> body);

    List<KcgCustStatementEntity> listStatement(KcgFinancePagination pagination);

    Map<String, Object> statementDetail(String id);

    void updateStatementStatus(String id, String status);

    /** 按发票查找所属结算单详情（未结算返回 null） */
    Map<String, Object> statementByInvoice(String invoiceId);

    /** 按门店订单查找相关结算单详情（通过发票关联，未结算返回 null） */
    Map<String, Object> statementBySoId(String soId);

    /**
     * 门店订单下单日期变更时，同步该单关联发票日期、到期日及结算明细行日期。
     */
    void syncOrderDateBySoId(String soId, Date orderDate);

    /** 客户公司当前敞口：未核销发票 - 已确认CM - 收款 */
    BigDecimal calcCreditExposure(String companyId);

    void deleteInvoice(String id);

    void batchDeleteInvoice(List<String> ids);

    void deleteCreditMemo(String id);

    void batchDeleteCreditMemo(List<String> ids);

    void deleteStatement(String id);

    void batchDeleteStatement(List<String> ids);
}
