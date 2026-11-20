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

import cn.hutool.core.map.CaseInsensitiveLinkedMap;
import java.util.Map;
import lombok.NoArgsConstructor;

/**
 * 哈希信息类，用来存储各种哈希值，例如 MD5、SHA1、SHA256等，详情{@link org.dromara.x.file.storage.core.constant.Constant.Hash}
 */
@NoArgsConstructor
public class HashInfo extends CaseInsensitiveLinkedMap<String, String> {

    /**
     * 构造方法
     */
    public HashInfo(Map<String, String> map) {
        super(map);
    }

    /**
     * 获取 MD2
     */
    public String getMd2() {
        return get(MD2);
    }

    /**
     * 获取 MD5
     */
    public String getMd5() {
        return get(MD5);
    }

    /**
     * 获取 SHA1
     */
    public String getSha1() {
        return get(SHA1);
    }

    /**
     * 获取 SHA256
     */
    public String getSha256() {
        return get(SHA256);
    }

    /**
     * 获取 SHA384
     */
    public String getSha384() {
        return get(SHA384);
    }

    /**
     * 获取 SHA512
     */
    public String getSha512() {
        return get(SHA512);
    }
}
