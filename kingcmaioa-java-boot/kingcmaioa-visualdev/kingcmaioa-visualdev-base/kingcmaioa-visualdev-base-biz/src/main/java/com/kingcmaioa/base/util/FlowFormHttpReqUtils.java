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

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.ActionResultCode;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import com.kingcmaioa.util.wxutil.HttpUtil;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 流程表单 http请求处理表单
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.5
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/21
 */
@Component
public class FlowFormHttpReqUtils {
    
    private static final ConfigValueUtil configValueUtil = SpringContext.getBean(ConfigValueUtil.class);
    
    public Map<String, Object> info(VisualdevEntity visualdevEntity, String id, String token) {
        String requestURL = this.getReqURL(visualdevEntity, id);
        JSONObject jsonObject = HttpUtil.httpRequest(requestURL, "GET", null, token);
        ActionResult<Object> actionResult = JSON.to(ActionResult.class, jsonObject);
        if (actionResult == null) {
            return new HashMap<>();
        }
        Object data = actionResult.getData();
        return data != null ? JsonUtil.entityToMapNull(data) : new HashMap<>();
    }
    
    public boolean isUpdate(VisualdevEntity visualdevEntity, String id, String token) {
        String requestURL = this.getReqURL(visualdevEntity, id);
        JSONObject jsonObject = HttpUtil.httpRequest(requestURL, "GET", null, token);
        ActionResult<Object> actionResult = JSON.to(ActionResult.class, jsonObject);
        return actionResult != null && actionResult.getData() != null;
    }
    
    public void create(VisualdevEntity visualdevEntity, String id, String token, Map<String, Object> map)
            throws WorkFlowException {
        String requestURL = this.getReqURL(visualdevEntity, id);
        map.remove("id");
        JSONObject jsonObject = HttpUtil.httpRequest(requestURL, "POST", JsonUtil.getObjectToString(map), token);
        ActionResult<Object> actionResult = JSON.to(ActionResult.class, jsonObject);
        boolean b = actionResult != null && ActionResultCode.SUCCESS.getCode().equals(actionResult.getCode());
        if (!b) {
            String msg = actionResult != null ? actionResult.getMsg() : MsgCode.FM001.get();
            throw new WorkFlowException(msg);
        }
    }
    
    public void update(VisualdevEntity visualdevEntity, String id, String token, Map<String, Object> map)
            throws WorkFlowException {
        String requestURL = this.getReqURL(visualdevEntity, id);
        JSONObject jsonObject = HttpUtil.httpRequest(requestURL, "PUT", JsonUtil.getObjectToString(map), token);
        ActionResult<Object> actionResult = JSON.to(ActionResult.class, jsonObject);
        boolean b = actionResult != null && ActionResultCode.SUCCESS.getCode().equals(actionResult.getCode());
        if (!b) {
            String msg = actionResult != null ? actionResult.getMsg() : MsgCode.FM001.get();
            throw new WorkFlowException(msg);
        }
    }
    
    public void saveOrUpdate(VisualdevEntity visualdevEntity, String id, String token, Map<String, Object> map)
            throws WorkFlowException {
        boolean update = this.isUpdate(visualdevEntity, id, token);
        if (update) {
            this.update(visualdevEntity, id, token, map);
        } else {
            this.create(visualdevEntity, id, token, map);
        }
    }
    
    private String getReqURL(VisualdevEntity visualdevEntity, String id) {
        //请求来源
        String requestURL = visualdevEntity.getInterfaceUrl();
        boolean isHttp = requestURL.toLowerCase().startsWith("http");
        if (!isHttp) {
            requestURL = configValueUtil.getApiDomain() + requestURL;
        }
        return requestURL + "/" + id;
    }
    
    /**
     * 删除数据
     *
     */
    public void delete(VisualdevEntity visualdevEntity, String id, String token) throws WorkFlowException {
        String requestURL = this.getReqURL(visualdevEntity, id) + "?forceDel=true";
        JSONObject jsonObject = HttpUtil.httpRequest(requestURL, "DELETE", null, token);
        ActionResult<Object> actionResult = JSON.toJavaObject(jsonObject, ActionResult.class);
        boolean b = actionResult != null && ActionResultCode.SUCCESS.getCode().equals(actionResult.getCode());
        if (!b) {
            String msg = actionResult != null ? actionResult.getMsg() : MsgCode.FM001.get();
            throw new WorkFlowException(msg);
        }
    }
    
    /**
     * 流程状态修改
     *
     */
    public void saveState(VisualdevEntity visualdevEntity, String flowTaskId, Integer flowState) {
        //请求来源
        String requestURL = visualdevEntity.getInterfaceUrl();
        boolean isHttp = requestURL.toLowerCase().startsWith("http");
        if (!isHttp) {
            requestURL = configValueUtil.getApiDomain() + requestURL;
        }
        requestURL += "/saveState?flowTaskId=" + flowTaskId + "&flowState=" + flowState;
        HttpUtil.httpRequest(requestURL, "POST", null, UserProvider.getToken());
    }
}
