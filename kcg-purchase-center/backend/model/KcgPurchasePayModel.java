package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class KcgPurchasePayModel {
    private String id;
    private String payNo;
    private Date payDate;
    private String payType;
    private BigDecimal payAmount;
    private String currency;
    private String payMethod;
    private String payStatus;
    private String voucherFile;
}
