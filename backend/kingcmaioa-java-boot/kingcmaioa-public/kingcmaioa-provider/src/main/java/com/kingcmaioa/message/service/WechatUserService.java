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

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.WechatUserEntity;

/**
 *
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
public interface WechatUserService extends SuperService<WechatUserEntity> {
    
    WechatUserEntity getInfoByGzhId(String userId, String gzhId);
    
    void create(WechatUserEntity entity);
    
    boolean update(String id, WechatUserEntity entity);
    
    void delete(WechatUserEntity entity);
    
    /**
     * 拉取公众号已关注粉丝，按 unionId 匹配系统社交绑定并写入 openId。
     *
     * @return 同步结果说明
     */
    String syncFollowersByAccountId(String accountId);
    
    /**
     * 按 userId + 公众号 AppId 查询绑定（不限关注状态，便于取关后重关更新）。
     */
    WechatUserEntity getInfoByUserIdAndGzhId(String userId, String gzhId);
    
    /**
     * 写入或更新公众号粉丝绑定。
     */
    void bindOrUpdate(String userId, String gzhId, String openId, int closeMark);
    
    /**
     * 社交账号绑定 wechat_open 后：按 unionId 在已配置公众号粉丝中匹配并写入 openId。
     * 适用于「先关注后绑定」；「先绑定后关注」仍由公众号 subscribe 回调写入。
     *
     * @return 同步结果说明
     */
    String syncFollowerByUnionId(String unionId);
    
}
