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
package com.kingcmaioa.utils;

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.model.YozoFileParams;
import com.kingcmaioa.model.YozoParams;
import com.kingcmaioa.util.XSSEscape;
import com.kingcmaioa.util.context.SpringContext;
import org.apache.commons.lang3.StringUtils;

/**
 * @author KINGCMAIOA开发平台组
 */
public class SplicingUrlUtil {
    
    private static final YozoParams YOZO_PARAMS = SpringContext.getBean(YozoParams.class);
    
    private SplicingUrlUtil() {
    }
    
    /**
     * 永中预览url拼接
     *
     */
    public static String getPreviewUrl(YozoFileParams params) {
        StringBuilder paramsUrl = new StringBuilder();
        if (!ObjectUtil.isEmpty(params.getNoCache())) {
            paramsUrl.append("&noCache=").append(params.getNoCache());
        }
        if (!StringUtils.isEmpty(params.getWatermark())) {
            String watermark = XSSEscape.escape(params.getWatermark());
            paramsUrl.append("&watermark=").append(watermark);
        }
        if (!ObjectUtil.isEmpty(params.getIsCopy())) {
            paramsUrl.append("&isCopy=").append(params.getIsCopy());
        }
        if (!ObjectUtil.isEmpty(params.getPageStart())) {
            paramsUrl.append("&pageStart=").append(params.getPageStart());
        }
        if (!ObjectUtil.isEmpty(params.getPageEnd())) {
            paramsUrl.append("&pageEnd=").append(params.getPageEnd());
        }
        if (!StringUtils.isEmpty(params.getType())) {
            String type = XSSEscape.escape(params.getType());
            paramsUrl.append("&type=").append(type);
        }
        String s = paramsUrl.toString();
        return YOZO_PARAMS.getDomain() + "?k=" + YOZO_PARAMS.getDomainKey() + "&url=" + params.getUrl() + s;
    }
    
}
