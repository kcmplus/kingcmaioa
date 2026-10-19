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
package org.dromara.x.file.storage.core;

import java.util.function.LongSupplier;

/**
 * 进度监听器
 */
public interface ProgressListener {

    /**
     * 开始
     */
    void start();

    /**
     * 进行中
     *
     * @param progressSize 已经进行的大小
     * @param allSize      总大小，来自 fileInfo.getSize()，未知大小的流可能会导致此参数为 null
     */
    void progress(long progressSize, Long allSize);

    /**
     * 结束
     */
    void finish();

    /**
     * 快速触发开始
     */
    static void quickStart(ProgressListener progressListener, Long size) {
        if (progressListener == null) return;
        progressListener.start();
        progressListener.progress(0, size);
    }

    /**
     * 快速触发进行中
     */
    static void quickProgress(ProgressListener progressListener, long progressSize, Long size) {
        if (progressListener == null) return;
        progressListener.progress(progressSize, size);
    }

    /**
     * 快速触发结束
     */
    static void quickFinish(ProgressListener progressListener, Long size, LongSupplier progressSizeSupplier) {
        if (progressListener == null) return;
        progressListener.progress(progressSizeSupplier.getAsLong(), size);
        progressListener.finish();
    }

    /**
     * 快速触发结束
     */
    static void quickFinish(ProgressListener progressListener, Long size) {
        if (progressListener == null) return;
        progressListener.progress(size, size);
        progressListener.finish();
    }

    /**
     * 快速触发结束
     */
    static void quickFinish(ProgressListener progressListener) {
        if (progressListener == null) return;
        progressListener.finish();
    }
}
