package com.kingcmaioa.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.entity.KcgArPaymentEntity;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.entity.KcgCustStatementEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import com.kingcmaioa.model.kcgfinance.KcgFinancePagination;
import com.kingcmaioa.service.KcgFinanceService;
import com.kingcmaioa.util.JsonUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.kingcmaioa.constant.MsgCode;

/**
 * 财务对账
 */
@RestController
@RequiredArgsConstructor
@Tag(name = "财务对账", description = "KcgFinance")
@RequestMapping("/api/example/KcgFinance")
public class KcgFinanceController {

    private final KcgFinanceService financeService;

    @Operation(summary = "销售发票列表")
    @PostMapping("/invoice/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listInvoice(@RequestBody KcgFinancePagination pagination) {
        List<KcgSalesInvoiceEntity> list = financeService.listInvoice(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "销售发票详情")
    @GetMapping("/invoice/{id}")
    public ActionResult<Map<String, Object>> invoiceDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(financeService.invoiceDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "Credit Memo列表")
    @PostMapping("/creditMemo/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listCm(@RequestBody KcgFinancePagination pagination) {
        List<KcgCreditMemoEntity> list = financeService.listCreditMemo(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "Credit Memo详情")
    @GetMapping("/creditMemo/{id}")
    public ActionResult<Map<String, Object>> cmDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(financeService.creditMemoDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "确认 Credit Memo")
    @PostMapping("/creditMemo/{id}/confirm")
    public ActionResult<Object> confirmCm(@PathVariable("id") String id) {
        try {
            financeService.confirmCreditMemo(id);
            return ActionResult.success("已确认");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "登记收款")
    @PostMapping("/payment/create")
    public ActionResult<Map<String, Object>> createPayment(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(financeService.createPayment(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "收款列表")
    @PostMapping("/payment/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listPayment(@RequestBody KcgFinancePagination pagination) {
        List<KcgArPaymentEntity> list = financeService.listPayment(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "生成客户结算单")
    @PostMapping("/statement/generate")
    public ActionResult<Map<String, Object>> generateStatement(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(financeService.generateStatement(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "预览客户结算单汇总")
    @PostMapping("/statement/preview")
    public ActionResult<Map<String, Object>> previewStatement(@RequestBody Map<String, Object> body) {
        try {
            return ActionResult.success(financeService.previewStatement(body));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "客户结算单列表")
    @PostMapping("/statement/getList")
    public ActionResult<PageListVO<Map<String, Object>>> listStatement(@RequestBody KcgFinancePagination pagination) {
        List<KcgCustStatementEntity> list = financeService.listStatement(pagination);
        return page(list, pagination);
    }

    @Operation(summary = "客户结算单详情")
    @GetMapping("/statement/{id}")
    public ActionResult<Map<String, Object>> statementDetail(@PathVariable("id") String id) {
        try {
            return ActionResult.success(financeService.statementDetail(id));
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "更新结算单状态")
    @PostMapping("/statement/{id}/status")
    public ActionResult<Object> updateStatementStatus(@PathVariable("id") String id,
                                                      @RequestBody Map<String, Object> body) {
        try {
            String status = body != null && body.get("status") != null ? String.valueOf(body.get("status")) : null;
            financeService.updateStatementStatus(id, status);
            return ActionResult.success("已更新");
        } catch (IllegalArgumentException ex) {
            return ActionResult.fail(ex.getMessage());
        }
    }

    @Operation(summary = "客户授信敞口")
    @GetMapping("/creditExposure")
    public ActionResult<BigDecimal> creditExposure(@RequestParam("companyId") String companyId) {
        return ActionResult.success(financeService.calcCreditExposure(companyId));
    }

    private <T> ActionResult<PageListVO<Map<String, Object>>> page(List<T> list, KcgFinancePagination pagination) {
        List<Map<String, Object>> realList = JsonUtil.getJsonToListMap(JsonUtil.getObjectToString(list));
        PageListVO<Map<String, Object>> vo = new PageListVO<>();
        vo.setList(realList);
        vo.setPagination(JsonUtil.getJsonToBean(pagination, PaginationVO.class));
        return ActionResult.success(vo);
    }

    @Operation(summary = "删除销售发票")
    @DeleteMapping("/invoice/{id}")
    public ActionResult<Object> deleteInvoice(@PathVariable("id") String id) {
        financeService.deleteInvoice(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除销售发票")
    @DeleteMapping("/invoice/batchRemove")
    public ActionResult<Object> batchDeleteInvoice(@RequestBody List<String> ids) {
        financeService.batchDeleteInvoice(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除 Credit Memo")
    @DeleteMapping("/creditMemo/{id}")
    public ActionResult<Object> deleteCreditMemo(@PathVariable("id") String id) {
        financeService.deleteCreditMemo(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除 Credit Memo")
    @DeleteMapping("/creditMemo/batchRemove")
    public ActionResult<Object> batchDeleteCreditMemo(@RequestBody List<String> ids) {
        financeService.batchDeleteCreditMemo(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "删除客户结算单")
    @DeleteMapping("/statement/{id}")
    public ActionResult<Object> deleteStatement(@PathVariable("id") String id) {
        financeService.deleteStatement(id);
        return ActionResult.success(MsgCode.SU003.get());
    }

    @Operation(summary = "批量删除客户结算单")
    @DeleteMapping("/statement/batchRemove")
    public ActionResult<Object> batchDeleteStatement(@RequestBody List<String> ids) {
        financeService.batchDeleteStatement(ids);
        return ActionResult.success(MsgCode.SU003.get());
    }

}
