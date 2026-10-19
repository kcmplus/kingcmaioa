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
package org.dromara.x.file.storage.core.hash;

import cn.hutool.core.util.StrUtil;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Getter;
import org.dromara.x.file.storage.core.exception.FileStorageRuntimeException;

/**
 * 哈希计算器管理器
 */
public class HashCalculatorManager implements HashCalculatorSetter<HashCalculatorManager> {
    @Getter
    private final List<HashCalculator> hashCalculatorList = new CopyOnWriteArrayList<>();

    private volatile HashInfo hashInfo;

    /**
     * 添加一个哈希计算器
     * @param hashCalculator 哈希计算器
     * @return 哈希计算器管理器
     */
    public HashCalculatorManager setHashCalculator(HashCalculator hashCalculator) {
        hashCalculatorList.add(hashCalculator);
        return this;
    }

    /**
     * 增量计算哈希
     * @param bytes 字节数组
     * @return 哈希计算器管理器
     */
    public HashCalculatorManager update(byte[] bytes) {
        if (hashInfo != null) {
            throw new FileStorageRuntimeException(
                    StrUtil.format("当前 HashCalculatorManager 已调用 getHashInfo() 方法获取了哈希信息，无法再次进行增量计算"));
        }
        for (HashCalculator hashCalculator : hashCalculatorList) {
            hashCalculator.update(bytes);
        }
        return this;
    }

    /**
     * 获取哈希信息，注意：此方法一旦调用过后，将无法再次增量计算哈希
     * @return 哈希信息
     */
    public HashInfo getHashInfo() {
        if (hashInfo == null) {
            synchronized (this) {
                if (hashInfo == null) {
                    hashInfo = new HashInfo();
                    for (HashCalculator hashCalculator : hashCalculatorList) {
                        hashInfo.put(hashCalculator.getName(), hashCalculator.getValue());
                    }
                }
            }
        }
        return hashInfo;
    }
}
