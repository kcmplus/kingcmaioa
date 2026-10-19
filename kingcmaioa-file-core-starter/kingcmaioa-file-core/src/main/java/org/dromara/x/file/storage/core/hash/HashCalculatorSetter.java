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

import static org.dromara.x.file.storage.core.constant.Constant.Hash.MessageDigest.*;

import java.security.MessageDigest;
import org.dromara.x.file.storage.core.util.Tools;

/**
 * 哈希计算器 Setter 接口
 */
public interface HashCalculatorSetter<T extends HashCalculatorSetter<?>> {

    /**
     * 添加 MD2 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorMd2(boolean flag) {
        return setHashCalculator(flag, MD2);
    }

    /**
     * 添加 MD2 哈希计算器
     */
    default T setHashCalculatorMd2() {
        return setHashCalculator(MD2);
    }

    /**
     * 添加 MD5 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorMd5(boolean flag) {
        return setHashCalculator(flag, MD5);
    }

    /**
     * 添加 MD5 哈希计算器
     */
    default T setHashCalculatorMd5() {
        return setHashCalculator(MD5);
    }

    /**
     * 添加 SHA1 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorSha1(boolean flag) {
        return setHashCalculator(flag, SHA1);
    }

    /**
     * 添加 SHA1 哈希计算器
     */
    default T setHashCalculatorSha1() {
        return setHashCalculator(SHA1);
    }

    /**
     * 添加 SHA256 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorSha256(boolean flag) {
        return setHashCalculator(flag, SHA256);
    }

    /**
     * 添加 SHA256 哈希计算器
     */
    default T setHashCalculatorSha256() {
        return setHashCalculator(SHA256);
    }

    /**
     * 添加 SHA384 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorSha384(boolean flag) {
        return setHashCalculator(flag, SHA384);
    }

    /**
     * 添加 SHA384 哈希计算器
     */
    default T setHashCalculatorSha384() {
        return setHashCalculator(SHA384);
    }

    /**
     * 添加 SHA512 哈希计算器（如果条件为 true）
     * @param flag 条件
     */
    default T setHashCalculatorSha512(boolean flag) {
        return setHashCalculator(flag, SHA512);
    }

    /**
     * 添加 SHA512 哈希计算器
     */
    default T setHashCalculatorSha512() {
        return setHashCalculator(SHA512);
    }

    /**
     * 添加哈希计算器（如果条件为 true）
     * @param flag 条件
     * @param name 哈希名称，例如 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash.MessageDigest}
     */
    default T setHashCalculator(boolean flag, String name) {
        return setHashCalculator(flag, new MessageDigestHashCalculator(name));
    }

    /**
     * 添加哈希计算器
     * @param name 哈希名称，例如 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash.MessageDigest}
     */
    default T setHashCalculator(String name) {
        return setHashCalculator(new MessageDigestHashCalculator(name));
    }

    /**
     * 添加哈希计算器
     * @param flag 条件
     * @param messageDigest 消息摘要算法
     */
    default T setHashCalculator(boolean flag, MessageDigest messageDigest) {
        return setHashCalculator(flag, new MessageDigestHashCalculator(messageDigest));
    }

    /**
     * 添加哈希计算器
     * @param messageDigest 消息摘要算法
     */
    default T setHashCalculator(MessageDigest messageDigest) {
        return setHashCalculator(new MessageDigestHashCalculator(messageDigest));
    }

    /**
     * 添加哈希计算器（如果条件为 true）
     * @param flag 条件
     * @param hashCalculator 哈希计算器
     */
    default T setHashCalculator(boolean flag, HashCalculator hashCalculator) {
        if (flag) setHashCalculator(hashCalculator);
        return Tools.cast(this);
    }

    /**
     * 添加哈希计算器
     * @param hashCalculator 哈希计算器
     */
    T setHashCalculator(HashCalculator hashCalculator);
}
