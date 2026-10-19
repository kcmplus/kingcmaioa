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
package com.kingcmaioa.consts;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.util.context.SpringContext;

public class ApiConst {

    private ApiConst(){}

    private static final ConfigValueUtil CONFIGVALUEUTIL = SpringContext.getBean(ConfigValueUtil.class);

    public static String ME = CONFIGVALUEUTIL.getApiDomain() + "/api/oauth/me";
    public static String DATASET_LIST = CONFIGVALUEUTIL.getApiDomain() + "/api/system/DataSet/getListByObjectId";
    public static String DATASET_SAVE = CONFIGVALUEUTIL.getApiDomain() + "/api/system/DataSet/saveRelation";
    public static String DATASET_DATA = CONFIGVALUEUTIL.getApiDomain() + "/api/system/DataSet/Data";
    public static String SAVE_MENU = CONFIGVALUEUTIL.getApiDomain() + "/api/system/Menu/saveReportMenu";
    public static String GET_MENU = CONFIGVALUEUTIL.getApiDomain() + "/api/system/Menu/getReportMenu";
    public static String PARAMETER_DATA = CONFIGVALUEUTIL.getApiDomain() + "/api/system/DataSet/parameterData";
}
