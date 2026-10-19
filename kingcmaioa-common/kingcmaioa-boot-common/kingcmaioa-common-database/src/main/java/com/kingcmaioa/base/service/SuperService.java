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
package com.kingcmaioa.base.service;

import com.github.yulichang.base.MPJBaseService;
import com.kingcmaioa.database.util.LogicDeleteHelper;

public interface SuperService<T> extends MPJBaseService<T> {
    
    /**
     * 调用此方法后 后续SQL操作忽略逻辑删除筛选 调用完成后需要调用clearIgnoreLogicDelete 清除标记
     *
     * @return
     */
    default SuperService<T> setIgnoreLogicDelete() {
        LogicDeleteHelper.setIgnoreLogicDelete();
        return this;
    }
    
    /**
     * 调用此方法后 后续SQL恢复逻辑删除筛选
     *
     * @return
     */
    default SuperService<T> clearIgnoreLogicDelete() {
        LogicDeleteHelper.clearIgnoreLogicDelete();
        return this;
    }
    
}
