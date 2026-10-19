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

import cn.hutool.core.util.HexUtil;
import java.security.MessageDigest;
import org.dromara.x.file.storage.core.exception.FileStorageRuntimeException;

/**
 * 摘要信息哈希计算器，支持计算 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash.MessageDigest}
 */
public class MessageDigestHashCalculator implements HashCalculator {

    /**
     * 摘要信息对象
     */
    private final MessageDigest messageDigest;
    /**
     * 哈希值
     */
    private volatile String value;

    /**
     * 构造摘要信息哈希计算器
     * @param name 哈希名称，例如 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash.MessageDigest}
     */
    public MessageDigestHashCalculator(String name) {
        try {
            messageDigest = MessageDigest.getInstance(name);
        } catch (Exception e) {
            throw new FileStorageRuntimeException("创建 StandardHashCalculator 失败，暂不支持：" + name, e);
        }
    }

    /**
     * 构造摘要信息哈希计算器
     * @param messageDigest 消息摘要算法
     */
    public MessageDigestHashCalculator(MessageDigest messageDigest) {
        this.messageDigest = messageDigest;
    }

    /**
     * 获取哈希名称，例如 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash}
     */
    @Override
    public String getName() {
        return messageDigest.getAlgorithm();
    }

    /**
     * 获取哈希值，注意获取后将不能继续增量计算哈希
     */
    @Override
    public String getValue() {
        if (value == null) {
            synchronized (this) {
                if (value == null) {
                    value = HexUtil.encodeHexStr(messageDigest.digest());
                }
            }
        }
        return value;
    }

    /**
     * 增量计算哈希
     */
    @Override
    public void update(byte[] bytes) {
        messageDigest.update(bytes);
    }
}
