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
package org.dromara.x.file.storage.core.file;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import org.dromara.x.file.storage.core.IOExceptionConsumer;
import org.dromara.x.file.storage.core.IOExceptionFunction;
import org.dromara.x.file.storage.core.exception.FileStorageRuntimeException;

/**
 * 文件包装接口
 */
public interface FileWrapper {
    /**
     * 获取文件名称
     */
    String getName();

    /**
     * 设置文件名称
     */
    void setName(String name);

    /**
     * 获取文件的 MIME 类型
     */
    String getContentType();

    /**
     * 设置文件的 MIME 类型
     */
    void setContentType(String contentType);

    /**
     * 获取文件的 InputStream
     */
    InputStream getInputStream() throws IOException;

    /**
     * 获取文件的 InputStream 并读取，会自动标记和重置流的位置
     */
    default void getInputStreamMaskReset(IOExceptionConsumer<InputStream> consumer) throws IOException {
        getInputStreamMaskResetReturn(in -> {
            consumer.accept(in);
            return null;
        });
    }

    /**
     * 获取文件的 InputStream 并读取，会自动标记和重置流的位置
     */
    default <R> R getInputStreamMaskResetReturn(IOExceptionFunction<InputStream, R> function) throws IOException {
        InputStream in = getInputStream();
        in.mark(Integer.MAX_VALUE);
        try {
            return function.apply(in);
        } finally {
            in.reset();
        }
    }

    /**
     * 获取文件大小
     */
    Long getSize();

    /**
     * 设置文件大小
     */
    void setSize(Long size);

    /**
     * 移动文件
     */
    default void transferTo(File dest) {
        throw new FileStorageRuntimeException("当前 FileWrapper 不支持 transferTo 方法");
    }

    /**
     * 是否支持移动文件
     */
    default boolean supportTransfer() {
        return false;
    }
}
