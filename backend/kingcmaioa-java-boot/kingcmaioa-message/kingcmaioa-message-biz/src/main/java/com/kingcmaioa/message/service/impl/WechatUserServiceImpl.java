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
package com.kingcmaioa.message.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.WechatUserEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.mapper.WechatUserMapper;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.WechatUserService;
import com.kingcmaioa.permission.entity.SocialsUserEntity;
import com.kingcmaioa.permission.service.SocialsUserService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.wxutil.mp.WXGZHWebChatUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WechatUserServiceImpl extends SuperServiceImpl<WechatUserMapper, WechatUserEntity>
        implements WechatUserService {
    
    private final AccountService accountService;
    
    private final IntgSupplierService intgSupplierService;
    
    private final SocialsUserService socialsUserService;
    
    @Override
    public WechatUserEntity getInfoByGzhId(String userId, String gzhId) {
        QueryWrapper<WechatUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WechatUserEntity::getUserId, userId);
        queryWrapper.lambda().eq(WechatUserEntity::getGzhId, gzhId);
        queryWrapper.lambda().eq(WechatUserEntity::getCloseMark, 1);
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void create(WechatUserEntity entity) {
        this.save(entity);
    }
    
    @Override
    public boolean update(String id, WechatUserEntity entity) {
        entity.setId(id);
        return this.updateById(entity);
    }
    
    @Override
    public void delete(WechatUserEntity entity) {
        if (entity != null) {
            this.removeById(entity.getId());
        }
    }
    
    @Override
    public String syncFollowersByAccountId(String accountId) {
        AccountEntity account = accountService.getInfo(accountId);
        if (account == null) {
            throw new DataException("公众号账号配置不存在");
        }
        IntgSupplierInfoVo supplier = intgSupplierService.getInfo(account.getSupplierId());
        if (supplier == null || StringUtils.isBlank(supplier.getSecretId()) || StringUtils.isBlank(
                supplier.getSecretKey())) {
            throw new DataException("公众号供应商 AppId/AppSecret 未配置");
        }
        String appId = supplier.getSecretId();
        String token = WXGZHWebChatUtil.getAccessToken(appId, supplier.getSecretKey());
        if (StringUtils.isBlank(token)) {
            throw new DataException("获取微信 access_token 失败，请检查 AppSecret 与 IP 白名单");
        }
        
        int inserted = 0;
        int updated = 0;
        int skipped = 0;
        String nextOpenId = "";
        while (true) {
            JSONObject listObj = WXGZHWebChatUtil.getUsetList(token, nextOpenId);
            if (listObj == null) {
                throw new DataException("拉取公众号粉丝列表失败");
            }
            if (listObj.containsKey("errcode") && listObj.getIntValue("errcode") != 0) {
                throw new DataException("拉取粉丝失败：" + listObj.getString("errmsg"));
            }
            int count = listObj.getIntValue("count");
            JSONObject data = listObj.getJSONObject("data");
            JSONArray openids = data == null ? null : data.getJSONArray("openid");
            if (count <= 0 || openids == null || openids.isEmpty()) {
                break;
            }
            for (int i = 0; i < openids.size(); i++) {
                String openId = openids.getString(i);
                JSONObject info = WXGZHWebChatUtil.getUsetInfo(token, openId);
                if (info == null || !info.containsKey("unionid")) {
                    skipped++;
                    continue;
                }
                String unionId = info.getString("unionid");
                SocialsUserEntity social = socialsUserService.getInfoBySocialId(unionId, "wechat_open");
                if (social == null) {
                    skipped++;
                    continue;
                }
                int closeMark = info.getIntValue("subscribe") == 1 ? 1 : 0;
                WechatUserEntity exist = getInfoByUserIdAndGzhId(social.getUserId(), appId);
                if (exist == null) {
                    bindOrUpdate(social.getUserId(), appId, openId, closeMark);
                    inserted++;
                } else {
                    bindOrUpdate(social.getUserId(), appId, openId, closeMark);
                    updated++;
                }
            }
            nextOpenId = listObj.getString("next_openid");
            if (StringUtils.isBlank(nextOpenId)) {
                break;
            }
        }
        String msg = "同步完成：新增 " + inserted + "，更新 " + updated + "，跳过 " + skipped;
        log.info("公众号粉丝同步 accountId={} {}", accountId, msg);
        return msg;
    }
    
    @Override
    public WechatUserEntity getInfoByUserIdAndGzhId(String userId, String gzhId) {
        QueryWrapper<WechatUserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WechatUserEntity::getUserId, userId);
        queryWrapper.lambda().eq(WechatUserEntity::getGzhId, gzhId);
        queryWrapper.last("LIMIT 1");
        return this.getOne(queryWrapper);
    }
    
    @Override
    public void bindOrUpdate(String userId, String gzhId, String openId, int closeMark) {
        WechatUserEntity exist = getInfoByUserIdAndGzhId(userId, gzhId);
        if (exist == null) {
            WechatUserEntity entity = new WechatUserEntity();
            entity.setId(RandomUtil.uuId());
            entity.setUserId(userId);
            entity.setGzhId(gzhId);
            entity.setOpenId(openId);
            entity.setCloseMark(closeMark);
            entity.setCreatorTime(DateUtil.getNowDate());
            this.create(entity);
        } else {
            exist.setOpenId(openId);
            exist.setCloseMark(closeMark);
            exist.setLastModifyTime(DateUtil.getNowDate());
            this.update(exist.getId(), exist);
        }
    }
    
    @Override
    public String syncFollowerByUnionId(String unionId) {
        if (StringUtils.isBlank(unionId)) {
            return "unionId 为空，跳过同步";
        }
        SocialsUserEntity social = socialsUserService.getInfoBySocialId(unionId, "wechat_open");
        if (social == null) {
            return "系统未绑定微信开放平台账号，跳过同步";
        }
        List<AccountEntity> accounts = accountService.getListByType(MessageEnum.WECHAT_MESSAGE.getCode());
        if (accounts == null || accounts.isEmpty()) {
            return "未配置可用公众号账号";
        }
        for (AccountEntity account : accounts) {
            IntgSupplierInfoVo supplier = intgSupplierService.getInfo(account.getSupplierId());
            if (supplier == null || StringUtils.isBlank(supplier.getSecretId()) || StringUtils.isBlank(
                    supplier.getSecretKey())) {
                continue;
            }
            String appId = supplier.getSecretId();
            String token = WXGZHWebChatUtil.getAccessToken(appId, supplier.getSecretKey());
            if (StringUtils.isBlank(token)) {
                log.warn("绑定后同步粉丝：获取 token 失败 appId={}", appId);
                continue;
            }
            String nextOpenId = "";
            while (true) {
                JSONObject listObj = WXGZHWebChatUtil.getUsetList(token, nextOpenId);
                if (listObj == null || (listObj.containsKey("errcode") && listObj.getIntValue("errcode") != 0)) {
                    log.warn("绑定后同步粉丝：拉取列表失败 appId={} resp={}", appId, listObj);
                    break;
                }
                int count = listObj.getIntValue("count");
                JSONObject data = listObj.getJSONObject("data");
                JSONArray openids = data == null ? null : data.getJSONArray("openid");
                if (count <= 0 || openids == null || openids.isEmpty()) {
                    break;
                }
                for (int i = 0; i < openids.size(); i++) {
                    String openId = openids.getString(i);
                    JSONObject info = WXGZHWebChatUtil.getUsetInfo(token, openId);
                    if (info == null || !unionId.equals(info.getString("unionid"))) {
                        continue;
                    }
                    int closeMark = info.getIntValue("subscribe") == 1 ? 1 : 0;
                    bindOrUpdate(social.getUserId(), appId, openId, closeMark);
                    String msg = "已按 unionId 同步公众号粉丝 userId=" + social.getUserId() + " openId=" + openId;
                    log.info(msg);
                    return msg;
                }
                nextOpenId = listObj.getString("next_openid");
                if (StringUtils.isBlank(nextOpenId)) {
                    break;
                }
            }
        }
        String miss = "未在公众号粉丝中找到该 unionId，请确认已关注公众号；关注后将由回调自动绑定";
        log.info("绑定后同步粉丝：{} unionId={}", miss, unionId);
        return miss;
    }
    
}
