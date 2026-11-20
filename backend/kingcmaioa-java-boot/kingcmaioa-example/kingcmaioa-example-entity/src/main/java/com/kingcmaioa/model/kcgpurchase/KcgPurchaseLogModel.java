package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.util.Date;

@Data
public class KcgPurchaseLogModel {
    private String id;
    private String logType;
    private Date logDate;
    private String logUser;
    private String logRemark;
    private String logAttachNote;
}
