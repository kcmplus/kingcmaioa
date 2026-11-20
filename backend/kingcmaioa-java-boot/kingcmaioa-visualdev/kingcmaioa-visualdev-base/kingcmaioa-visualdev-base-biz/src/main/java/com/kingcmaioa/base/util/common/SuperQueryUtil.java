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
package com.kingcmaioa.base.util.common;

import com.kingcmaioa.emnus.ModuleTypeEnum;
import com.kingcmaioa.util.XSSEscape;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

@Slf4j
public class SuperQueryUtil {
    
    SuperQueryUtil() {
    }
    
    public static void createJsFile(String data, String path, String jsFileType) {
        path = XSSEscape.escapePath(path);
        String content = "const " + jsFileType + " = " + data;
        File jsFile = new File(path);
        try (Writer writer = new FileWriter(jsFile)) {
            writer.write(content);
            writer.write(System.lineSeparator());
            writer.write("export default " + jsFileType);
        } catch (IOException e) {
            log.error("代码生成创建js文件失败：{}", e.getMessage(), e);
        }
    }
    
    public static void createFlowFormJsonFile(String data, String path) {
        try {
            File file = new File(XSSEscape.escapePath(
                    path + File.separator + "returnForm." + ModuleTypeEnum.VISUAL_DEV.getTableName()));
            boolean b = file.createNewFile();
            if (b) {
                @Cleanup Writer out = new FileWriter(file);
                out.write(data);
                out.close();
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }
    
}
