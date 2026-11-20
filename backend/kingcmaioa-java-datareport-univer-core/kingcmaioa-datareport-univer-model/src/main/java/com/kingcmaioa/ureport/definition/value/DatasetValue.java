/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.ureport.definition.value;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DatasetValue implements Value {

    private String datasetName;
    private AggregateType aggregate;
    private String property;
    private String groupType;
    private String sort;

    @Override
    public String getValue() {
        StringBuilder sb = new StringBuilder();
        sb.append(getDatasetName());
        sb.append(".");
        sb.append(getAggregate().name());
        sb.append("(");
        String prop = getProperty();
        if (prop != null) {
            if (prop.length() > 13) {
                prop = prop.substring(0, 10) + "...";
            }
            sb.append(prop);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String getType() {
        return ValueType.dataset.name();
    }
}
