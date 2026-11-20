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
package com.kingcmaioa.message.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.ShortLinkEntity;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Random;

import static com.kingcmaioa.message.util.EncryptionUtil.shortUrl;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Mapper
public interface ShortLInkMapper extends SuperMapper<ShortLinkEntity> {
    
    Random RANDOM = new Random();
    
    default ShortLinkEntity getInfoByLink(String link) {
        QueryWrapper<ShortLinkEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ShortLinkEntity::getShortLink, link);
        return this.selectOne(queryWrapper);
    }
    
    default String shortLink(String link) {
        String shortUrl = null;
        if (StringUtils.isNotBlank(link)) {
            //将产生4组6位字符串
            String[] aResult = shortUrl(link);
            // 打印出结果
            //产成4以内随机数
            int j = RANDOM.nextInt(4);
            shortUrl = aResult[j];
            if (StringUtils.isNotBlank(shortUrl)) {
                QueryWrapper<ShortLinkEntity> queryWrapper = new QueryWrapper<>();
                if (StringUtils.isNotEmpty(shortUrl)) {
                    queryWrapper.lambda().eq(ShortLinkEntity::getShortLink, shortUrl);
                }
                if (this.selectList(queryWrapper) != null && !this.selectList(queryWrapper).isEmpty()) {
                    shortUrl = shortUrl + j;
                }
            }
        }
        return shortUrl;
    }
}
