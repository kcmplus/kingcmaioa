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

import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.profile.HttpProfile;
import com.tencentcloudapi.sms.v20210111.SmsClient;
import com.tencentcloudapi.sms.v20210111.models.DescribeSmsTemplateListRequest;
import com.tencentcloudapi.sms.v20210111.models.DescribeSmsTemplateListResponse;
import com.tencentcloudapi.sms.v20210111.models.DescribeTemplateListStatus;
import com.tencentcloudapi.sms.v20210111.models.SendSmsRequest;
import com.tencentcloudapi.sms.v20210111.models.SendSmsResponse;
import com.tencentcloudapi.sms.v20210111.models.SendStatus;
import com.kingcmaioa.util.ParameterUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 腾讯云发送短信类
 *
 * @author KINGCMAIOA
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/21 11:58
 */
@Slf4j
public class SmsTenCentCloudUtil {
    
    private SmsTenCentCloudUtil() {
    }
    
    /**
     * 创建客户端
     *
     * @param accessKeyId
     * @param accessKeySecret
     * @return
     */
    private static SmsClient createClient(String accessKeyId, String accessKeySecret, String endpoint, String region) {
        SmsClient smsClient = null;
        try {
            Credential cred = new Credential(accessKeyId, accessKeySecret);
            // 实例化一个http选项，可选的，没有特殊需求可以跳过
            HttpProfile httpProfile = new HttpProfile();
            httpProfile.setEndpoint(endpoint);
            // 实例化一个client选项，可选的，没有特殊需求可以跳过
            ClientProfile clientProfile = new ClientProfile();
            clientProfile.setHttpProfile(httpProfile);
            // 实例化要请求产品的client对象,clientProfile是可选的
            smsClient = new SmsClient(cred, region, clientProfile);
        } catch (Exception e) {
            log.error("创建客户端失败：" + e.getMessage());
        }
        return smsClient;
    }
    
    /**
     * 查询短信模板详情
     *
     * @param accessKeyId
     * @param accessKeySecret
     * @param templateId
     */
    public static List<String> querySmsTemplateRequest(String accessKeyId, String accessKeySecret, String endpoint,
            String region, String templateId) {
        try {
            SmsClient smsClient = createClient(accessKeyId, accessKeySecret, endpoint, region);
            // 实例化一个请求对象,每个接口都会对应一个request对象
            DescribeSmsTemplateListRequest req = new DescribeSmsTemplateListRequest();
            req.setTemplateIdSet(new Long[] {Long.valueOf(templateId)});
            req.setInternational(0L);
            // 返回的resp是一个DescribeSmsTemplateListResponse的实例，与请求对象对应
            DescribeSmsTemplateListResponse resp = smsClient.DescribeSmsTemplateList(req);
            // 输出json格式的字符串回包
            List<String> list = new ArrayList<>();
            DescribeTemplateListStatus[] describeTemplateStatusSet = resp.getDescribeTemplateStatusSet();
            for (DescribeTemplateListStatus describeTemplateListStatus : describeTemplateStatusSet) {
                String templateContent = describeTemplateListStatus.getTemplateContent();
                ParameterUtil.parse("{", "}", templateContent, list);
            }
            return list;
        } catch (Exception e) {
            log.error("查询短信模板参数失败：" + e.getMessage());
        }
        return Collections.emptyList();
    }
    
    /**
     * 查询短信模板详情
     *
     * @param accessKeyId
     * @param accessKeySecret
     * @param templateId
     */
    public static String querySmsTemplateContent(String accessKeyId, String accessKeySecret, String endpoint,
            String region, String templateId) {
        try {
            SmsClient smsClient = createClient(accessKeyId, accessKeySecret, endpoint, region);
            // 实例化一个请求对象,每个接口都会对应一个request对象
            DescribeSmsTemplateListRequest req = new DescribeSmsTemplateListRequest();
            req.setTemplateIdSet(new Long[] {Long.valueOf(templateId)});
            req.setInternational(0L);
            // 返回的resp是一个DescribeSmsTemplateListResponse的实例，与请求对象对应
            DescribeSmsTemplateListResponse resp = smsClient.DescribeSmsTemplateList(req);
            // 输出json格式的字符串回包
            DescribeTemplateListStatus[] describeTemplateStatusSet = resp.getDescribeTemplateStatusSet();
            String template = null;
            if (describeTemplateStatusSet != null) {
                for (DescribeTemplateListStatus describeTemplateListStatus : describeTemplateStatusSet) {
                    template = describeTemplateListStatus.getTemplateContent();
                    if (StringUtils.isNotEmpty(template)) {
                        break;
                    }
                }
            }
            return template;
        } catch (Exception e) {
            log.error("查询短信模板参数失败：" + e.getMessage());
        }
        return null;
    }
    
    /**
     * 发送短信
     *
     * @param accessKeyId
     * @param accessKeySecret
     * @param phoneNumbers
     * @param appId
     * @param signContent
     * @param templateId
     * @param map
     * @return
     */
    public static String sentSms(String accessKeyId, String accessKeySecret, String endpoint, String region,
            String phoneNumbers, String appId, String signContent, String templateId, Map<String, Object> map) {
        try {
            SmsClient client = createClient(accessKeyId, accessKeySecret, endpoint, region);
            // 实例化一个请求对象,每个接口都会对应一个request对象
            SendSmsRequest req = new SendSmsRequest();
            // 接收人
            String[] split = phoneNumbers.split(",");
            req.setPhoneNumberSet(split);
            // AppId
            req.setSmsSdkAppId(appId);
            // TemplateId
            req.setTemplateId(templateId);
            // SignName
            req.setSignName(signContent);
            // 参数
            List<String> list = new ArrayList<>();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                list.add(value != null ? String.valueOf(value) : "");
            }
            req.setTemplateParamSet(list.toArray(new String[0]));
            // 返回的resp是一个SendSmsResponse的实例，与请求对象对应
            SendSmsResponse resp = client.SendSms(req);
            // 判断是否发送成功
            SendStatus[] sendStatusSet = resp.getSendStatusSet();
            for (SendStatus sendStatus : sendStatusSet) {
                String code = sendStatus.getCode();
                if ("Ok".equalsIgnoreCase(code)) {
                    return "Ok";
                } else {
                    return "发送短信失败：" + sendStatus.getMessage();
                }
            }
        } catch (Exception e) {
            return "发送短信失败：" + e.getMessage();
        }
        return null;
    }
    
}
