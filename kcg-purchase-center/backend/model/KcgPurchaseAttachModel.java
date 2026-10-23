package com.kingcmaioa.model.kcgpurchase;

import lombok.Data;

import java.util.Date;

@Data
public class KcgPurchaseAttachModel {
    private String id;
    private String fileName;
    private String fileType;
    private String fileUrl;
    private String uploader;
    private Date uploadTime;
}
