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
package com.kingcmaioa.util.message;

import com.kingcmaioa.base.SmsModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 短信工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-12-11
 */
@Component
public class SmsUtil {
    
    private SmsUtil() {
    }
    
    /**
     * 获取短信模板参数
     *
     * @param type
     * @param smsModel
     * @param templateId
     * @return
     */
    public static List<String> querySmsTemplateRequest(Integer type, SmsModel smsModel, String endpoint, String region,
            String templateId) {
        if (type == 1) {
            return SmsAliYunUtil.querySmsTemplateRequest(smsModel.getAliAccessKey(), smsModel.getAliSecret(), endpoint,
                    templateId);
        }
        return SmsTenCentCloudUtil.querySmsTemplateRequest(smsModel.getTencentSecretId(),
                smsModel.getTencentSecretKey(), endpoint, region, templateId);
    }
    
    /**
     * 获取短信模板内容
     *
     * @param type
     * @param smsModel
     * @param templateId
     * @return
     */
    public static String querySmsTemplateContent(Integer type, SmsModel smsModel, String endpoint, String region,
            String templateId) {
        if (type == 1) {
            return SmsAliYunUtil.querySmsTemplateContent(smsModel.getAliAccessKey(), smsModel.getAliSecret(), endpoint,
                    templateId);
        }
        return SmsTenCentCloudUtil.querySmsTemplateContent(smsModel.getTencentSecretId(),
                smsModel.getTencentSecretKey(), endpoint, region, templateId);
    }
    
    /**
     * 发送消息
     *
     * @param type
     * @param smsModel
     * @param phoneNumbers
     * @param signContent
     * @param templateId
     * @param map
     * @return
     */
    public static String sentSms(Integer type, SmsModel smsModel, String endpoint, String region, String phoneNumbers,
            String signContent, String templateId, Map<String, Object> map) {
        if (type == 1) {
            return SmsAliYunUtil.sentSms(smsModel.getAliAccessKey(), smsModel.getAliSecret(), endpoint, phoneNumbers,
                    signContent, templateId, map);
        }
        return SmsTenCentCloudUtil.sentSms(smsModel.getTencentSecretId(), smsModel.getTencentSecretKey(), endpoint,
                region, phoneNumbers, smsModel.getTencentAppId(), signContent, templateId, map);
    }
    
}
