package com.kingcmaioa.model.kcgstoremgmt;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "KcgSmStorePhotoModel")
public class KcgSmStorePhotoModel {

    private String id;
    private String storeId;
    private String photoType;
    private String fileUrl;
    private String fileName;
    private Long sortCode;
}