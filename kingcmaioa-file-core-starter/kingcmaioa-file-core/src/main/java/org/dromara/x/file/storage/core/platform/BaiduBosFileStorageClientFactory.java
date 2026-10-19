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

import cn.hutool.core.util.StrUtil;
import com.baidubce.Protocol;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.services.bos.BosClient;
import com.baidubce.services.bos.BosClientConfiguration;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.dromara.x.file.storage.core.FileStorageProperties.BaiduBosConfig;

/**
 * 百度云 BOS 存储平台的 Client 工厂
 */
@Getter
@Setter
@NoArgsConstructor
public class BaiduBosFileStorageClientFactory implements FileStorageClientFactory<BosClient> {
    private String platform;
    private String accessKey;
    private String secretKey;
    private String endPoint;
    private volatile BosClient client;

    public BaiduBosFileStorageClientFactory(BaiduBosConfig config) {
        platform = config.getPlatform();
        accessKey = config.getAccessKey();
        secretKey = config.getSecretKey();
        endPoint = config.getEndPoint();
    }

    @Override
    public BosClient getClient() {
        if (client == null) {
            synchronized (this) {
                if (client == null) {
                    BosClientConfiguration configuration = new BosClientConfiguration();
                    configuration.setProtocol(Protocol.HTTPS);
                    configuration.setCredentials(new DefaultBceCredentials(accessKey, secretKey));
                    if (StrUtil.isNotBlank(endPoint)) {
                        configuration.setEndpoint(endPoint);
                    }
                    client = new BosClient(configuration);
                }
            }
        }
        return client;
    }

    @Override
    public void close() {
        if (client != null) {
            client.shutdown();
            client = null;
        }
    }
}
