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

import com.alibaba.fastjson2.JSONObject;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.kingcmaioa.message.model.message.DingTalkDeptModel;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;

import java.text.ParseException;
import java.util.List;

/**
 * 钉钉组织-部门-用户的同步业务
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/5/7 8:42
 */
public interface SynThirdDingTalkService {
    //------------------------------------本系统同步公司、部门到钉钉-------------------------------------
    
    /**
     * 本地同步单个公司或部门到钉钉(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject createDepartmentSysToDing(boolean isBatch, OrganizeEntity deptEntity, String accessToken);
    
    /**
     * 本地更新单个公司或部门到钉钉(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject updateDepartmentSysToDing(boolean isBatch, OrganizeEntity deptEntity, String accessToken);
    
    /**
     * 单条同步统一处理
     *
     * @param isBatch     是否批量
     * @param deptEntity  组织
     * @param accessToken token
     * @param choice      处理选择
     */
    JSONObject unifyDepartmentSysToDing(boolean isBatch, OrganizeEntity deptEntity, String accessToken, String choice);
    
    JSONObject unifyDepartmentSysToDing(boolean isBatch, List<OrganizeEntity> organizeEntities, String accessToken,
            String choice);
    
    /**
     * 本地删除单个公司或部门，同步到钉钉(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param id          本系统的公司或部门ID
     * @param accessToken (单条调用时为空)
     */
    JSONObject deleteDepartmentSysToDing(boolean isBatch, String id, String accessToken);
    
    //------------------------------------本系统同步用户到钉钉-------------------------------------
    
    /**
     * 本地用户创建同步到钉钉的用户(单个) 不带第三方错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject createUserSysToDing(boolean isBatch, UserEntity userEntity, String accessToken) throws ParseException;
    
    JSONObject createUserSysToDing(boolean isBatch, List<UserEntity> userEntities, String accessToken,
            String positionId) throws ParseException;
    
    JSONObject createUserSysToDing(boolean isBatch, UserEntity userEntity, String accessToken, List<String> ids)
            throws ParseException;
    
    /**
     * 本地更新用户信息或部门到钉钉的成员用户(单个) 不带第三方错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject updateUserSysToDing(boolean isBatch, UserEntity userEntity, String accessToken) throws ParseException;
    
    JSONObject updateUserSysToDing(boolean isBatch, UserEntity userEntity, String accessToken, Integer single)
            throws ParseException;
    
    /**
     * 本地删除单个用户，同步到钉钉用户 不带第三方错误定位判断的功能代码,只获取调用接口的返回信息 20210604
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param id          本系统的公司或部门ID
     * @param accessToken (单条调用时为空)
     */
    JSONObject deleteUserSysToDing(boolean isBatch, String id, String accessToken);
    
    /**
     * 给岗位删除用户可能会涉及到删除绑定，判断是否在绑定组织的岗位上
     *
     */
    JSONObject deleteUserSysToDing(boolean isBatch, List<String> ids, String accessToken, String orgIds)
            throws ParseException;
    
    JSONObject deleteUserSysToDing(boolean isBatch, UserEntity userEntity, String accessToken, List<String> orgIds)
            throws ParseException;
    
    //------------------------------------钉钉同步公司、部门到本系统20220330-------------------------------------
    
    /**
     * 钉钉同步单个公司或部门到本地(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20220331
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject createDepartmentDingToSys(boolean isBatch, DingTalkDeptModel deptEntity, String accessToken);
    
    /**
     * 本地更新单个公司或部门到钉钉(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20220331
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject updateDepartmentDingToSys(boolean isBatch, DingTalkDeptModel deptEntity, String accessToken);
    
    /**
     * 本地删除单个公司或部门，同步到钉钉(供调用) 不带错误定位判断的功能代码,只获取调用接口的返回信息 20220331
     *
     * @param isBatch 是否批量(批量不受开关限制)
     * @param id      第三方的公司或部门ID
     */
    JSONObject deleteDepartmentDingToSys(boolean isBatch, String id);
    //------------------------------------钉钉同步用户到本系统20220331-------------------------------------
    
    /**
     * 本地用户创建同步到钉钉的用户(单个) 不带第三方错误定位判断的功能代码,只获取调用接口的返回信息 20220331
     *
     * @param isBatch     是否批量(批量不受开关限制)
     * @param accessToken (单条调用时为空)
     */
    JSONObject createUserDingToSys(boolean isBatch, OapiV2UserListResponse.ListUserResponse dingUserModel,
            String accessToken);
    
    /**
     * 本地删除用户、中间表 不带第三方错误定位判断的功能代码,只获取调用接口的返回信息 20220331
     *
     * @param isBatch 是否批量(批量不受开关限制)
     * @param id      钉钉的用户ID
     */
    JSONObject deleteUserDingToSys(boolean isBatch, String id);
    
    JSONObject updateUserDingToSystem(boolean isBatch, OapiV2UserListResponse.ListUserResponse dingUserModel);
    
}
