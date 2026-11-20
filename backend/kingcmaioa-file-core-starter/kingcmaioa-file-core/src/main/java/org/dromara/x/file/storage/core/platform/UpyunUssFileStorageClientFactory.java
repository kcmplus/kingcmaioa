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
package org.dromara.x.file.storage.core.platform;

import com.upyun.RestManager;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.dromara.x.file.storage.core.FileStorageProperties.UpyunUssConfig;

/**
 * 又拍云 USS 存储平台的 Client 工厂
 */
@Getter
@Setter
@NoArgsConstructor
public class UpyunUssFileStorageClientFactory implements FileStorageClientFactory<RestManager> {
    private String platform;
    private String username;
    private String password;
    private String bucketName;
    private volatile RestManager client;

    public UpyunUssFileStorageClientFactory(UpyunUssConfig config) {
        platform = config.getPlatform();
        username = config.getUsername();
        password = config.getPassword();
        bucketName = config.getBucketName();
    }

    @Override
    public RestManager getClient() {
        if (client == null) {
            synchronized (this) {
                if (client == null) {
                    client = new RestManager(bucketName, username, password);
                }
            }
        }
        return client;
    }

    @Override
    public void close() {
        client = null;
    }
}
