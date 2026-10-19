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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.dromara.x.file.storage.core.FileStorageService;
import org.dromara.x.file.storage.core.aspect.FileStorageAspect;
import org.dromara.x.file.storage.core.aspect.ListFilesAspectChain;
import org.dromara.x.file.storage.core.exception.Check;
import org.dromara.x.file.storage.core.platform.FileStorage;

/**
 * 列举文件执行器
 */
public class ListFilesActuator {
    private final FileStorageService fileStorageService;
    private final ListFilesPretreatment pre;

    public ListFilesActuator(ListFilesPretreatment pre) {
        this.pre = pre;
        this.fileStorageService = pre.getFileStorageService();
    }

    /**
     * 执行列举文件
     */
    public ListFilesResult execute() {
        return execute(fileStorageService.getFileStorageVerify(pre.getPlatform()), fileStorageService.getAspectList());
    }

    /**
     * 执行列举文件
     */
    public ListFilesResult execute(FileStorage fileStorage, List<FileStorageAspect> aspectList) {
        Check.listFiles(pre);
        return new ListFilesAspectChain(aspectList, (_pre, _fileStorage) -> {
                    _pre = new ListFilesPretreatment(_pre);
                    ListFilesSupportInfo supportInfo = fileStorageService.isSupportListFiles(_fileStorage);

                    // 获取对应存储平台每次获取的最大文件数，对象存储一般是 1000
                    Integer supportMaxFiles = supportInfo.getSupportMaxFiles();

                    // 如果超出范围则直接取最大值
                    if (_pre.getMaxFiles() == null || _pre.getMaxFiles() < 1) {
                        _pre.setMaxFiles(supportMaxFiles);
                    }
                    ListFilesResult result;
                    // 如果要返回的最大文件数量为 null 或小于等于支持的最大文件数量，则直接调用，否则分多次调用后拼接成一个结果
                    if (supportMaxFiles == null || _pre.getMaxFiles() <= supportMaxFiles) {
                        result = _fileStorage.listFiles(_pre);
                    } else {
                        result = new ListFilesResult();
                        result.setDirList(new ArrayList<>());
                        result.setFileList(new ArrayList<>());
                        result.setPlatform(_pre.getPlatform());
                        result.setPath(_pre.getPath());
                        result.setFilenamePrefix(_pre.getFilenamePrefix());
                        result.setMaxFiles(_pre.getMaxFiles());
                        result.setMarker(_pre.getMarker());

                        Integer residueFileNum = _pre.getMaxFiles();
                        String marker = _pre.getMarker();
                        while (true) {
                            ListFilesPretreatment tempPre = new ListFilesPretreatment(_pre);
                            tempPre.setMaxFiles(residueFileNum <= supportMaxFiles ? residueFileNum : supportMaxFiles);
                            tempPre.setMarker(marker);
                            ListFilesResult tempList = _fileStorage.listFiles(tempPre);
                            result.getFileList().addAll(tempList.getFileList());
                            result.getDirList().addAll(tempList.getDirList());
                            result.setBasePath(tempList.getBasePath());
                            residueFileNum = residueFileNum - supportMaxFiles;
                            marker = tempList.getNextMarker();
                            if (residueFileNum <= 0 || !tempList.getIsTruncated()) {
                                result.setNextMarker(tempList.getNextMarker());
                                result.setIsTruncated(tempList.getIsTruncated());
                                break;
                            }
                        }
                    }
                    for (RemoteFileInfo info : result.getFileList()) {
                        if (info.getMetadata() == null) info.setMetadata(new HashMap<>());
                        if (info.getUserMetadata() == null) info.setUserMetadata(new HashMap<>());
                    }
                    return result;
                })
                .next(pre, fileStorage);
    }
}
