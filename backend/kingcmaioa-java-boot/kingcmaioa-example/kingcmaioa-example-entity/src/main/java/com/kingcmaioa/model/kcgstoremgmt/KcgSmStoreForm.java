package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "KcgSmStoreForm")
public class KcgSmStoreForm {

    private String id;
    private String storeNo;
    /** 所属客户（优先）；无 companyId 时由客户的 smCompanyId 推导 */
    private String customerId;
    /** 所属客户公司（兼容旧前端）；可与 customerId 二选一 */
    private String companyId;
    private String storeName;
    private String storeType;
    private String country;
    private String state;
    private String city;
    private String address;
    private String storePhone;
    private String bizStatus;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String accountStatus;
    private String creditStatus;
    private String tradeMethod;
    private String paymentTerm;
    private String remark;
    private Integer photoCount;
    private BigDecimal creditLimit;
    private Integer disabledMark;
    private List<KcgSmStorePhotoModel> photos;
}