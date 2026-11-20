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
package org.dromara.x.file.storage.core.get;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 列举文件支持信息
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ListFilesSupportInfo {
    /**
     * 是否支持列举文件，正常情况下判断此参数就行了
     */
    private Boolean isSupport;

    /**
     * 每次获取的最大文件数，对象存储一般是 1000
     */
    private Integer supportMaxFiles;

    /**
     * 不支持列举文件
     */
    public static ListFilesSupportInfo notSupport() {
        return new ListFilesSupportInfo(false, null);
    }

    /**
     * 支持全部的列举文件功能
     */
    public static ListFilesSupportInfo supportAll() {
        return new ListFilesSupportInfo(true, 1000);
    }
}
