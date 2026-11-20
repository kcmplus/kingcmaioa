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
package com.kingcmaioa.base.util;

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.wxutil.HttpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReportExportUtil {
    
    private final ConfigValueUtil configValueUtil;
    
    private String getFlowAbleUrl(boolean isOld) {
        return isOld ? configValueUtil.getOldReportDomain() : configValueUtil.getReportDomain();
    }
    
    public List<Object> getExportList(String systemId) {
        List<Object> list = new ArrayList<>();
        try {
            String url = getFlowAbleUrl(false) + "/api/Report/getExportList?systemId=" + systemId;
            JSONObject jsonObject = HttpUtil.httpRequest(url, "GET", null, UserProvider.getToken());
            if (jsonObject == null || jsonObject.getInteger("code") == 200) {
                list = (List<Object>) jsonObject.get("data");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return list;
    }
    
    public boolean importCopy(List<Object> list, String systemId) {
        try {
            String url = getFlowAbleUrl(false) + "/api/Report/importCopy";
            JSONObject body = new JSONObject();
            body.put("list", list);
            body.put("systemId", systemId);
            JSONObject jsonObject = HttpUtil.httpRequest(url, "POST", body.toJSONString(), UserProvider.getToken());
            if (jsonObject == null || jsonObject.getInteger("code") == 200) {
                return true;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return false;
    }
    
    public void deleteBySystemId(String systemId) {
        String url = getFlowAbleUrl(false) + "/api/Report/deleteBySystemId?systemId=" + systemId;
        HttpUtil.httpRequest(url, "GET", null, UserProvider.getToken());
    }
    
    //++++++++++++++++++++++++++++++++旧报表接口++++++++++++++++++++++++++++++++
    
    public List<Object> getExportListOld(String systemId) {
        List<Object> list = new ArrayList<>();
        try {
            String url = getFlowAbleUrl(true) + "/Data/getExportList?systemId=" + systemId;
            JSONObject jsonObject = HttpUtil.httpRequest(url, "GET", null, UserProvider.getToken());
            if (jsonObject == null || jsonObject.getInteger("code") == 200) {
                list = (List<Object>) jsonObject.get("data");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return list;
    }
    
    public boolean importCopyOld(List<Object> list, String systemId) {
        try {
            String url = getFlowAbleUrl(true) + "/Data/importCopy";
            JSONObject body = new JSONObject();
            body.put("list", list);
            body.put("systemId", systemId);
            JSONObject jsonObject = HttpUtil.httpRequest(url, "POST", body.toJSONString(), UserProvider.getToken());
            if (jsonObject == null || jsonObject.getInteger("code") == 200) {
                return true;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return false;
    }
    
    public void deleteBySystemIdOld(String systemId) {
        String url = getFlowAbleUrl(true) + "/Data/deleteBySystemId?systemId=" + systemId;
        HttpUtil.httpRequest(url, "GET", null, UserProvider.getToken());
    }
}
