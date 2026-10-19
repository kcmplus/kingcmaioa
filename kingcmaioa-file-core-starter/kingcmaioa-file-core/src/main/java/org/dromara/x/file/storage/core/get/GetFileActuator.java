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

import java.util.HashMap;
import java.util.List;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.aspect.FileStorageAspect;
import org.dromara.x.file.storage.core.aspect.GetFileAspectChain;
import org.dromara.x.file.storage.core.exception.Check;
import org.dromara.x.file.storage.core.platform.FileStorage;

/**
 * 获取文件执行器
 */
public class GetFileActuator {
    private final FileStorageService fileStorageService;
    private final GetFilePretreatment pre;

    public GetFileActuator(GetFilePretreatment pre) {
        this.pre = pre;
        this.fileStorageService = pre.getFileStorageService();
    }

    /**
     * 执行获取文件
     */
    public RemoteFileInfo execute() {
        return execute(fileStorageService.getFileStorageVerify(pre.getPlatform()), fileStorageService.getAspectList());
    }

    /**
     * 执行获取文件
     */
    public RemoteFileInfo execute(FileStorage fileStorage, List<FileStorageAspect> aspectList) {
        Check.getFile(pre);
        return new GetFileAspectChain(aspectList, (_pre, _fileStorage) -> {
                    RemoteFileInfo info = _fileStorage.getFile(_pre);
                    if (info != null) {
                        if (info.getMetadata() == null) info.setMetadata(new HashMap<>());
                        if (info.getUserMetadata() == null) info.setUserMetadata(new HashMap<>());
                    }
                    return info;
                })
                .next(pre, fileStorage);
    }
}
