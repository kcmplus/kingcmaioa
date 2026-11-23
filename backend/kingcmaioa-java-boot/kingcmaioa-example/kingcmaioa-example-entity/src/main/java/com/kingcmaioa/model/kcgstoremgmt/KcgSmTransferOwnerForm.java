package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "门店负责人转让")
public class KcgSmTransferOwnerForm {
    /** 新负责人用户ID */
    private String ownerId;
}
