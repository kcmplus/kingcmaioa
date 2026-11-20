package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "绑定已有客户档案")
public class KcgSmLinkCustomerForm {
    private String customerId;
}
