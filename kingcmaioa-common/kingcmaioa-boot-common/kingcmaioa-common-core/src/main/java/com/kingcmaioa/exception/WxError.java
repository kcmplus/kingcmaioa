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
package com.kingcmaioa.exception;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;

import java.io.Serializable;

/**
 * 微信错误码说明，请阅读： <a href="http://mp.weixin.qq.com/wiki/10/6380dc743053a91c544ffd2b7c959166.html">全局返回码说明</a>
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:57
 */
public class WxError implements Serializable {
    
    private static final long serialVersionUID = 7869786563361406291L;
    
    @JSONField(name = "errcode")
    private int errorCode;
    
    @JSONField(name = "errmsg")
    private String errorMsg;
    
    private String json;
    
    public static WxError fromJson(String json) {
        WxError error = JSON.parseObject(json, WxError.class);
        error.setJson(json);
        return error;
    }
    
    public static WxError fromJson(JSONObject jsonObject) {
        return WxError.newBuilder()
                .setErrorCode(jsonObject.getInteger("errcode"))
                .setErrorMsg(jsonObject.getString("errmsg"))
                .build();
    }
    
    public static Builder newBuilder() {
        return new Builder();
    }
    
    public int getErrorCode() {
        return this.errorCode;
    }
    
    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }
    
    public String getErrorMsg() {
        return this.errorMsg;
    }
    
    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
    
    public String getJson() {
        return this.json;
    }
    
    public void setJson(String json) {
        this.json = json;
    }
    
    @Override
    public String toString() {
        if (this.json != null) {
            return this.json;
        }
        return "错误: Code=" + this.errorCode + ", Msg=" + this.errorMsg;
    }
    
    public static class Builder {
        
        private int errorCode;
        
        private String errorMsg;
        
        public Builder setErrorCode(int errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        
        public Builder setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        
        public WxError build() {
            WxError wxError = new WxError();
            wxError.setErrorCode(this.errorCode);
            wxError.setErrorMsg(this.errorMsg);
            return wxError;
        }
    }
}
