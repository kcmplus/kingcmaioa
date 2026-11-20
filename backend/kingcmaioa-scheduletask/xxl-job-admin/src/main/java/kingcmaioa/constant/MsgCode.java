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
package com.kingcmaioa.constant;

import com.kingcmaioa.base.MCode;

/**
 * 常用提示信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/12/20
 */
public interface MsgCode {
    /**
     * 编码和提示语正则提取 MCode\s+[\w\d]+\s+=\s+[\w\d]+[(]"([\w\d]+)"\s*,\s*"(.+)"[)];
     */
    
    /**
     * 执行成功：SU（success）
     */
    MCode SU000 = msg("SU000", "Success");
    MCode SU001 = msg("SU001", "新建成功");
    MCode SU003 = msg("SU003", "删除成功");
    MCode SU004 = msg("SU004", "更新成功");
    
    /**
     * 执行失败：FA（fail）
     */
    MCode FA002 = msg("FA002", "更新失败，数据不存在");
    MCode FA003 = msg("FA003", "删除失败，数据不存在");
    
    
    /********************
     * system
     ********************/
    
    static MCode msg(String code, String desc) {
        return new MCode("message", code, desc);
    }
    
    
}
