package com.kingcmaioa.model.kcgwarehouse;

import lombok.Data;

/**
 * 仓库档案表单
 */
@Data
public class KcgWarehouseForm {
    private String id;
    private String whCode;
    private String whName;
    private String regionType;
    private String country;
    private String city;
    private String storageCond;
    private String address;
    private String managerName;
    private String contactPhone;
    private Integer enabledMark;
    private Long sortCode;
    private String remark;
}
