package com.kingcmaioa.model.kcgcustomer;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 客户负责人行
 */
@Data
@Schema(description = "客户负责人")
public class KcgCustomerOwnerModel {
    private String id;
    private String foreignId;
    private String ownerType;
    private String name;
    private String title;
    private String phone;
    private String email;
    private String address;
    private Long sortCode;
}
