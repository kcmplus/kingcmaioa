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
package com.kingcmaioa.base;

import lombok.Data;

import java.util.List;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Data
public class PageModel {
    
    /**
     * 每页行数
     */
    private int rows;
    
    /**
     * 当前页
     */
    private int page;
    
    /**
     * 总页数
     */
    private long total;
    
    /**
     * 总记录数
     */
    private long records;
    
    /**
     * 排序列
     */
    private String sidx;
    
    /**
     * 排序类型
     */
    private String sord;
    
    /**
     * 查询条件
     */
    private String queryJson;
    
    /**
     * 查询关键字
     */
    private String keyword;
    
    public <T> List<T> setData(List<T> data, long records) {
        this.records = records;
        if (this.records > 0) {
            this.total = this.records % this.rows == 0 ? this.records / this.rows : this.records / this.rows + 1;
        } else {
            this.total = 0;
        }
        return data;
    }
}
