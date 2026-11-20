package com.kingcmaioa.model.kcgfirstmile;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 创建头程运输单
 */
@Data
public class KcgFirstMileCreateForm {

    /** 发货国内仓编码，多个用逗号分隔 */
    private String fromWarehouseCode;
    private String toWarehouseCode;
    private String shipMethod;
    private String forwarder;
    private String blNo;
    /** 起运港 */
    private String pol;
    /** 目的港 */
    private String pod;
    /** 预计到仓，支持 yyyy-MM-dd */
    private String eta;
    /** 预计离港，支持 yyyy-MM-dd */
    private String etd;
    private Integer boxCount;
    private BigDecimal grossWeight;
    private BigDecimal firstLegFee;
    private String packingRemark;
    private String logisticsRemark;
    private List<Line> lines;
    private List<Attach> attaches;

    @Data
    public static class Line {
        private String productId;
        private String skuCode;
        private String productName;
        private String purchaseId;
        private String purchaseNo;
        private BigDecimal qty;
        /** 该行扣减的国内仓编码 */
        private String fromWarehouseCode;
    }

    @Data
    public static class Attach {
        private String fileName;
        private String fileType;
        private String fileUrl;
        private String uploader;
        private Date uploadTime;
    }
}
