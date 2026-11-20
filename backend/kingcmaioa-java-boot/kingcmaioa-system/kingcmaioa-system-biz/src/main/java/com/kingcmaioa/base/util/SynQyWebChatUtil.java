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
import com.kingcmaioa.message.model.message.OrganizeListVO;
import com.kingcmaioa.message.model.message.QyWebChatUserModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.wxutil.HttpUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 同步到企业微信的接口
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/21 8:20
 */
public class SynQyWebChatUtil {
    
    public static final String ERROR = "error";
    
    public static final String ACCESS_TOKEN = "access_token";
    
    public static final String USERID = "userid";
    
    public static final String CORPID = "corpid";
    
    public static final String USER_LIST = "userlist";
    
    /**
     * token 接口
     */
    public static final String TOKEN = "https://qyapi.weixin.qq.com/cgi-bin/gettoken?corpid=%s&corpsecret=%s";
    
    /**
     * 创建部门
     */
    public static final String CREATE_DEPARTMENT =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/department/create?access_token=%s";
    
    //--------------------------------------------部门--------------------------------------
    
    /**
     * 更新部门
     */
    public static final String UPDATE_DEPARTMENT =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/department/update?access_token=%s";
    
    /**
     * 删除部门
     */
    public static final String DELETE_DEPARTMENT =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/department/delete?access_token=%s&id=%s";
    
    /**
     * 获取部门列表
     */
    public static final String GET_DEPARTMENT_LIST =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/department/list?access_token=%s&id=%s";
    
    public static final String GET_DEPARTMENT_SIMPLELIST =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/department/simplelist?access_token=%s&id=%s";
    
    /**
     * 创建用户
     */
    public static final String CREATE_USER = "https://qyapi.weixin.qq.com/cgi-bin/user/create?access_token=%s";
    
    //-------------------------------------------用户-----------------------------------------------------
    
    /**
     * 更新用户
     */
    public static final String UPDATE_USER = "https://qyapi.weixin.qq.com/cgi-bin/user/update?access_token=%s";
    
    /**
     * 删除用户
     */
    public static final String DELETE_USER =
            "https://qyapi.weixin.qq.com/cgi-bin/user/delete?access_token=%s&userid" + "=%s";
    
    /**
     * 获取用户列表(返回精简的员工信息列表)
     */
    public static final String GET_USER_LIST =
            "https://qyapi.weixin.qq.com/cgi-bin/user/simplelist?access_token=%s" + "&department_id=%s&fetch_child=%s";
    
    /**
     * 获取用户列表(返回详细的员工信息列表)
     */
    public static final String GET_USER_DETAIL_LIST =
            "https://qyapi.weixin.qq.com/cgi-bin/user/list?access_token=%s" + "&department_id=%s&fetch_child=%s";
    
    /**
     * 获取单个成员信息
     */
    public static final String GET_SINGLE_USER =
            "https://qyapi.weixin.qq.com/cgi-bin/user/get?access_token=%s&userid" + "=%s";
    
    /**
     * 根据手机号获取用户id
     */
    public static final String POST_MOBILE_USERID =
            "https://qyapi.weixin.qq.com/cgi-bin/user/getuserid?access_token" + "=%s";
    
    /**
     * 自建获取单个成员信息
     */
    public static final String GET_LINKEDCORP_USER =
            "https://qyapi.weixin.qq" + ".com/cgi-bin/linkedcorp/user/get?access_token=%s";
    
    /**
     * 上传素材
     */
    public static final String MEDIA_UPLOAD =
            "https://qyapi.weixin.qq.com/cgi-bin/media/upload?access_token=%s&type" + "=%s";
    
    //-------------------------------------上传---------------------------------------------------
    
    /**
     * 发送消息
     */
    public static final String SEND_MESSAGE = "https://qyapi.weixin.qq.com/cgi-bin/message/send?access_token=%s";
    
    //-------------------------------------消息--------------------------------------------------
    
    SynQyWebChatUtil() {
    
    }
    
    /**
     * 获取接口访问凭证
     */
    public static JSONObject getAccessToken(String corpId, String corpSecret) {
        JSONObject rstObj = HttpUtil.httpRequest(String.format(TOKEN, corpId, corpSecret), "GET", null);
        rstObj.put("code", true);
        if (HttpUtil.isWxError(rstObj)) {
            rstObj.put("code", false);
            rstObj.put(ACCESS_TOKEN, "");
        }
        return rstObj;
    }
    
    /**
     * 发送消息 20210416 Add By GongXishan 不抛出异常，返回Json
     */
    public static JSONObject sendMessage(String message, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(SEND_MESSAGE, accessToken), "POST", message);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        return retMsg;
    }
    
    /**
     * 向企业微信发送信息
     */
    public static JSONObject sendWxMessage(String corpId, String corpSecret, String agentId, String toUserId,
            String contents) {
        JSONObject retMsg = new JSONObject();
        JSONObject message = null;
        JSONObject tokenObject = null;
        JSONObject content = null;
        
        message = new JSONObject();
        message.put("touser", toUserId);
        message.put("agentid", agentId);
        content = new JSONObject();
        content.put("content", contents);
        message.put("text", content);
        message.put("msgtype", "text");
        tokenObject = getAccessToken(corpId, corpSecret);
        if (tokenObject.getString(ACCESS_TOKEN) != null && !"".equals(tokenObject.getString(ACCESS_TOKEN))) {
            retMsg = sendMessage(message.toJSONString(), tokenObject.getString(ACCESS_TOKEN));
        } else {
            retMsg.put("code", false);
            retMsg.put(ERROR, "access_token值为空,不能发送信息！");
        }
        return retMsg;
    }
    
    //------------------------------------企业微信接口：部门管理的增删改查-------------------------------------
    
    /**
     * 创建部门
     *
     * @param department json数据格式
     */
    public static JSONObject createDepartment(String department, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        String qyDeptId = "0";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(CREATE_DEPARTMENT, accessToken), "POST", department);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            codeFlag = true;
            qyDeptId = rstObj.getInteger("id").toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put("retDeptId", qyDeptId);
        return retMsg;
    }
    
    /**
     * 更新部门
     *
     * @param department json数据格式
     */
    public static JSONObject updateDepartment(String department, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(UPDATE_DEPARTMENT, accessToken), "POST", department);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        
        return retMsg;
    }
    
    /**
     * 删除部门
     *
     * @param id 部门ID
     */
    public static JSONObject deleteDepartment(String id, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(DELETE_DEPARTMENT, accessToken, id), "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        
        return retMsg;
    }
    
    /**
     * 部门列表
     *
     * @param id 根部门ID
     */
    public static JSONObject getDepartmentList(String id, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        String departmentStr = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(GET_DEPARTMENT_LIST, accessToken, id), "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            departmentStr = rstObj.getString("department");
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put("department", departmentStr);
        return retMsg;
    }
    
    //------------------------------------------企业微信接口：用户管理的增删改查--------------------------------------------
    
    /**
     * 创建用户
     *
     * @param user json数据格式
     */
    public static JSONObject createUser(String user, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(CREATE_USER, accessToken), "POST", user);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        return retMsg;
    }
    
    /**
     * 更新用户
     *
     * @param user json数据格式
     */
    public static JSONObject updateUser(String user, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(UPDATE_USER, accessToken), "POST", user);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        return retMsg;
    }
    
    /**
     * 删除用户
     *
     * @param id 用户ID
     */
    public static JSONObject deleteUser(String id, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(DELETE_USER, accessToken, id), "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        return retMsg;
    }
    
    /**
     * 获取单个成员信息
     *
     * @param id 企业微信成员ID
     */
    public static JSONObject getUserById(String id, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        String userInfo = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(GET_SINGLE_USER, accessToken, id), "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            userInfo = rstObj.toJSONString();
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put("userinfo", userInfo);
        return retMsg;
    }
    
    /**
     * 自建应用获取单个成员信息
     */
    public static void getDetailUserById(QyWebChatUserModel qyWebChatUserModel, String accessToken, String secretId) {
        String userInfo = "";
        JSONObject userObject = new JSONObject();
        userObject.put(USERID, secretId + "/" + qyWebChatUserModel.getUserid());
        userObject.put(CORPID, secretId);
        JSONObject rstObj = HttpUtil.httpRequest(String.format(GET_LINKEDCORP_USER, accessToken), "POST",
                JsonUtil.getObjectToString(userObject));
        if (!HttpUtil.isWxError(rstObj)) {
            userInfo = rstObj.getJSONObject("user_info").toJSONString();
            QyWebChatUserModel jsonToBean = JsonUtil.getJsonToBean(userInfo, QyWebChatUserModel.class);
            qyWebChatUserModel.setMobile(jsonToBean.getMobile());
        }
    }
    
    /**
     * 获取用户列表(返回精简的成员信息)
     *
     * @param isGetChild  1-递归获取，0-只获取本部门
     * @param accessToken GET_USER_LIST
     */
    public static JSONObject getUserList(String id, String isGetChild, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        List<Map<String, Object>> userList = new ArrayList<>();
        JSONObject rstObj = HttpUtil.httpRequest(String.format(GET_USER_DETAIL_LIST, accessToken, id, isGetChild),
                "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            userList = JsonUtil.getJsonToList(rstObj.getJSONArray(USER_LIST));
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put(USER_LIST, userList);
        return retMsg;
    }
    
    /**
     * 获取用户列表(返回详细的成员信息)
     *
     * @param isGetChild 1-递归获取，0-只获取本部门
     */
    public static JSONObject getUserDetailList(String id, String isGetChild, String accessToken) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        String userList = "";
        JSONObject rstObj = HttpUtil.httpRequest(String.format(GET_SINGLE_USER, accessToken, id), "GET", null);
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            userList = rstObj.getString(USER_LIST);
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put(USER_LIST, userList);
        return retMsg;
    }
    
    /**
     * 按目录树结构数据转化为列表
     */
    public static <T> void getOrganizeTreeToList(OrganizeListVO selectorVO, Map<String, T> organizeList,
            List<T> listByOrder) {
        if (selectorVO.isHasChildren()) {
            List<OrganizeListVO> voChildren = selectorVO.getChildren();
            for (OrganizeListVO organizeSelectorVO : voChildren) {
                T entity = organizeList.get(organizeSelectorVO.getId());
                listByOrder.add(entity);
                if (organizeSelectorVO.isHasChildren()) {
                    getOrganizeTreeToList(organizeSelectorVO, organizeList, listByOrder);
                }
            }
        }
    }
    
    public static JSONObject getUserIdByMobile(String mobile, String token) {
        JSONObject retMsg = new JSONObject();
        boolean codeFlag = true;
        String errorMsg = "";
        String userId = "";
        JSONObject userObject = new JSONObject();
        userObject.put("mobile", mobile);
        JSONObject rstObj = HttpUtil.httpRequest(String.format(POST_MOBILE_USERID, token), "POST",
                JsonUtil.getObjectToString(userObject));
        if (HttpUtil.isWxError(rstObj)) {
            codeFlag = false;
            errorMsg = rstObj.toString();
        } else {
            userId = rstObj.getString(USERID);
        }
        retMsg.put("code", codeFlag);
        retMsg.put(ERROR, errorMsg);
        retMsg.put(USERID, userId);
        return retMsg;
    }
}
