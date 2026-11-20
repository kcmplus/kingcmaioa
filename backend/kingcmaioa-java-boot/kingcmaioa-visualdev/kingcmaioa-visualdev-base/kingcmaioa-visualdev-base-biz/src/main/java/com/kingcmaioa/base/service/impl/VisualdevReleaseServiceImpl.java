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
package com.kingcmaioa.base.service.impl;

import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.mapper.VisualdevReleaseMapper;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.VisualdevReleaseService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
@Service
public class VisualdevReleaseServiceImpl extends SuperServiceImpl<VisualdevReleaseMapper, VisualdevReleaseEntity>
        implements VisualdevReleaseService {
    
    @Override
    public long beenReleased(String id) {
        return this.baseMapper.beenReleased(id);
    }
    
    @Override
    public List<VisualdevReleaseEntity> selectorList(String systemId) {
        return this.baseMapper.selectorList(systemId);
    }
    
    @Override
    public List<VisualdevReleaseEntity> selectByIds(List<String> ids, SFunction<VisualdevReleaseEntity, ?>... columns) {
        return this.baseMapper.selectByIds(ids, columns);
    }
}
