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
package com.kingcmaioa.message.service;

import com.alibaba.fastjson.JSONObject;
import com.lark.oapi.Client;
import com.lark.oapi.service.contact.v3.model.User;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;

import java.util.List;

public interface SynThirdLarkService {
    
    JSONObject deleteOrgSysToLark(String secretId, String secretKey, String departmentId);
    
    JSONObject synHomeToLarkOrg(String appId, String appSecret, String homeOrg) throws Exception;
    
    void synLarkOrgToHome(String appId, String appSecret, String homeOrg) throws Exception;
    
    List<com.lark.oapi.service.contact.v3.model.User> getUserListFromLark(String appId, String appSecret)
            throws Exception;
    
    void deleteUserSysToLark(List<String> userIdList) throws Exception;
    
    com.alibaba.fastjson2.JSONObject createUserSysToLark(List<String> departmentId, UserEntity userEntity,
            Client client) throws Exception;
    
    void updateUserSysToLark(List<String> departmentIds, UserEntity userEntity, Client client, String thirdUserId)
            throws Exception;
    
    void synHomeOrgToLark(String secretId, String secretKey, String departmentId) throws Exception;
    
    void createOrgToLark(String secretId, String secretKey, OrganizeEntity organizeEntity) throws Exception;
    
    void updateOrgToLark(String secretId, String secretKey, OrganizeEntity organizeEntity) throws Exception;
    
    void synLarkUserToHome(String secretId, String secretKey, String departmentId) throws Exception;
    
    void createUserLarkToSys(User user);
    
    void updateUserLarkToSys(User user);
    
    void synHomeUserToLark(String secretId, String secretKey) throws Exception;
    
    void unifyDepartmentSysToLark(OrganizeEntity entity, String creatDep);
    
    void singleUserToLark(List<UserEntity> userList, String positionId) throws Exception;
    
    void singleUserToLark(UserEntity userEntity, List<String> orgIds) throws Exception;
    
    void updateUserSysToLarkAlone(UserEntity entity) throws Exception;
}
