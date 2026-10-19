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
package com.kingcmaioa.util;

import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.support.MyStandardMultipartFile;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.core.ApplicationPart;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.tomcat.util.http.fileupload.FileItem;
import org.apache.tomcat.util.http.fileupload.FileItemFactory;
import org.apache.tomcat.util.http.fileupload.disk.DiskFileItemFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Slf4j
public class FileUtil {
    
    private FileUtil() {
    }
    
    /**
     * 遍历文件夹下当前文件
     *
     * @param file 地址
     */
    public static List<File> getFile(File file) {
        List<File> list = new ArrayList<>();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return list;
        } else {
            for (File f : fileArray) {
                if (f.isFile()) {
                    list.add(0, f);
                }
            }
        }
        return list;
    }
    
    /**
     * 遍历文件夹下所有文件
     *
     * @param file 地址
     */
    public static List<File> getFile(File file, List<File> list) {
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return list;
        } else {
            for (File f : fileArray) {
                if (f.isFile()) {
                    list.add(0, f);
                } else {
                    getFile(f, list);
                }
            }
        }
        return list;
    }
    
    /**
     * 上传文件
     *
     * @param file     文件
     * @param filePath 保存路径
     * @param fileName 保存名称
     */
    public static void upFile(MultipartFile file, String filePath, String fileName) {
        try {
            // 输出的文件流保存到本地文件
            File tempFile = new File(XSSEscape.escapePath(filePath));
            tempFile.mkdirs();
            File f = new File(filePath, fileName);
            //将上传的文件存储到指定位置
            file.transferTo(f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 创建文件
     *
     * @param filePath 文件地址
     * @param fileName 文件名
     * @return
     */
    public static boolean createFile(String filePath, String fileName) {
        String strFilePath = XSSEscape.escapePath(filePath + fileName);
        File file = new File(XSSEscape.escapePath(filePath));
        file.mkdirs();
        File subfile = new File(XSSEscape.escapePath(strFilePath));
        if (!subfile.exists()) {
            try {
                return subfile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            return true;
        }
        return false;
    }
    
    /**
     * 删除tmp文件
     *
     * @param multipartFile
     * @return
     */
    public static boolean deleteTmp(MultipartFile multipartFile) {
        try {
            ((MyStandardMultipartFile) multipartFile).getPart().delete();
            return true;
        } catch (Exception e) {
            log.error("删除tmp文件失败,错误：" + e.getMessage());
            return false;
        }
    }
    
    /**
     * 判断文件是否存在
     *
     * @param filePath
     * @return
     */
    public static boolean fileIsFile(String filePath) {
        File f = new File(XSSEscape.escapePath(filePath));
        return f.isFile();
    }
    
    public static void zipDirectory(File directory, File zipFile) throws IOException {
        if (!directory.exists() || !directory.isDirectory()) {
            throw new IllegalArgumentException("Provided file is not a valid directory");
        }
        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zipFile.toPath()))) {
            zipFilesAndDirectories(directory, directory, zos);
        }
    }
    
    private static void zipFilesAndDirectories(File baseDir, File currentDir, ZipOutputStream zos) throws IOException {
        File[] files = currentDir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    // Recursively zip directories
                    zipFilesAndDirectories(baseDir, file, zos);
                } else {
                    // Zip files directly
                    zipFile(baseDir, file, zos);
                }
            }
        }
    }
    
    private static void zipFile(File baseDir, File file, ZipOutputStream zos) throws IOException {
        Path filePath = file.toPath();
        // Get relative path to base directory
        Path relativePath = baseDir.toPath().relativize(filePath);
        ZipEntry zipEntry = new ZipEntry(relativePath.toString());
        zos.putNextEntry(zipEntry);
        try (FileInputStream fis = new FileInputStream(file)) {
            IOUtils.copy(fis, zos);
        } finally {
            zos.closeEntry();
        }
    }
    
    /**
     * 删除单个文件
     *
     * @param filePath 文件路径
     */
    public static void deleteFile(String filePath) {
        File file = new File(XSSEscape.escapePath(filePath));
        if (file.exists() && file.isFile()) {
            deleteFileAll(file);
        }
    }
    
    /**
     * 压缩文件夹
     *
     * @param srcDir           压缩文件夹路径
     * @param outDir           压缩文件路径
     * @param keepDirStructure 是否保留原来的目录结构, true:保留目录结构; false:所有文件跑到压缩包根目录下(注意：不保留目录结构可能会出现同名文件,会压缩失败)
     * @throws RuntimeException 压缩失败会抛出运行时异常
     */
    public static void toZip(String outDir, boolean keepDirStructure, String... srcDir) {
        try {
            @Cleanup OutputStream out = Files.newOutputStream(Paths.get(XSSEscape.escapePath(outDir)));
            @Cleanup ZipOutputStream zos = new ZipOutputStream(out);
            List<File> sourceFileList = new ArrayList<>();
            for (String dir : srcDir) {
                File sourceFile = new File(XSSEscape.escapePath(dir));
                sourceFileList.add(sourceFile);
            }
            compress(sourceFileList, zos, keepDirStructure);
        } catch (Exception e) {
            log.error("压缩失败:{}", e.getMessage());
        }
    }
    
    private static void compress(List<File> sourceFileList, ZipOutputStream zos, boolean keepDirStructure)
            throws Exception {
        byte[] buf = new byte[2048];
        for (File sourceFile : sourceFileList) {
            String name = sourceFile.getName();
            if (sourceFile.isFile()) {
                zos.putNextEntry(new ZipEntry(name));
                int len;
                @Cleanup FileInputStream in = new FileInputStream(sourceFile);
                while ((len = in.read(buf)) != -1) {
                    zos.write(buf, 0, len);
                }
                zos.closeEntry();
                in.close();
            } else {
                File[] listFiles = sourceFile.listFiles();
                if (listFiles == null || listFiles.length == 0) {
                    if (keepDirStructure) {
                        zos.putNextEntry(new ZipEntry(name + "/"));
                        zos.closeEntry();
                    }
                } else {
                    for (File file : listFiles) {
                        if (keepDirStructure) {
                            compress(file, zos, name + "/" + file.getName(), keepDirStructure);
                        } else {
                            compress(file, zos, file.getName(), keepDirStructure);
                        }
                        
                    }
                }
            }
        }
    }
    
    /**
     * 递归压缩方法
     *
     * @param sourceFile       源文件
     * @param zos              zip输出流
     * @param name             压缩后的名称
     * @param keepDirStructure 是否保留原来的目录结构, true:保留目录结构; false:所有文件跑到压缩包根目录下(注意：不保留目录结构可能会出现同名文件,会压缩失败)
     * @throws Exception
     */
    private static void compress(File sourceFile, ZipOutputStream zos, String name, boolean keepDirStructure)
            throws Exception {
        byte[] buf = new byte[2048];
        if (sourceFile.isFile()) {
            zos.putNextEntry(new ZipEntry(name));
            int len;
            @Cleanup FileInputStream in = new FileInputStream(sourceFile);
            while ((len = in.read(buf)) != -1) {
                zos.write(buf, 0, len);
            }
            zos.closeEntry();
            in.close();
        } else {
            File[] listFiles = sourceFile.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                if (keepDirStructure) {
                    zos.putNextEntry(new ZipEntry(name + "/"));
                    zos.closeEntry();
                }
            } else {
                for (File file : listFiles) {
                    if (keepDirStructure) {
                        compress(file, zos, name + "/" + file.getName(), keepDirStructure);
                    } else {
                        compress(file, zos, file.getName(), keepDirStructure);
                    }
                }
            }
        }
    }
    
    /**
     * 打开目录
     *
     * @param path
     */
    public static void open(String path) {
        // 打开输出目录
        try {
            String osName = System.getProperty("os.name");
            if (osName != null) {
                if (osName.contains("Mac")) {
                    StringTokenizer st = new StringTokenizer("open " + path);
                    String[] cmdarray = new String[st.countTokens()];
                    for (int i = 0; st.hasMoreTokens(); i++) {
                        cmdarray[i] = st.nextToken();
                    }
                    Runtime.getRuntime().exec(cmdarray, null, null);
                } else if (osName.contains("Windows")) {
                    StringTokenizer st = new StringTokenizer("cmd /c start " + path);
                    String[] cmdarray = new String[st.countTokens()];
                    for (int i = 0; st.hasMoreTokens(); i++) {
                        cmdarray[i] = st.nextToken();
                    }
                    Runtime.getRuntime().exec(cmdarray, null, null);
                } else {
                    log.debug("文件输出目录:" + path);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 删除文件或文件夹以及子文件夹和子文件等 【注意】请谨慎调用该方法，避免删除重要文件
     *
     * @param file
     */
    public static void deleteFileAll(File file) {
        FileUtils.deleteQuietly(file);
    }
    
    /**
     * 获取文件类型
     */
    public static String getFileType(File file) {
        if (file.isFile()) {
            String fileName = file.getName();
            return fileName.substring(fileName.lastIndexOf(".") + 1);
        }
        return null;
    }
    
    /**
     * 获取文件类型
     */
    public static String getFileType(String fileName) {
        int lastIndexOf = fileName.lastIndexOf(".") + 1;
        //获取文件的后缀名 jpg
        return fileName.substring(lastIndexOf);
    }
    
    /**
     * 导入生成临时文件后，获取文件内容
     *
     * @param multipartFile 文件
     * @return
     */
    public static String getFileContent(MultipartFile multipartFile) {
        StringBuilder content = new StringBuilder();
        try {
            @Cleanup InputStream is = multipartFile.getInputStream();
            @Cleanup InputStreamReader isReader = new InputStreamReader(is, GlobalConst.DEFAULT_CHARSET);
            @Cleanup BufferedReader br = new BufferedReader(isReader);
            //循环逐行读取
            while (br.ready()) {
                content.append(br.readLine());
            }
        } catch (IOException e) {
            log.error(e.getMessage());
        }
        return content.toString();
    }
    
    /**
     * File转MultipartFile
     *
     * @param file
     * @return
     */
    public static MultipartFile createFileItem(File file) {
        FileItemFactory factory = new DiskFileItemFactory(16, null);
        FileItem item = factory.createItem("textField", UpUtil.getFileMIME(file), true, file.getName());
        int bytesRead = 0;
        byte[] buffer = new byte[8192];
        try {
            @Cleanup FileInputStream fis = new FileInputStream(file);
            @Cleanup OutputStream os = item.getOutputStream();
            while ((bytesRead = fis.read(buffer, 0, 8192)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.close();
            fis.close();
        } catch (IOException e) {
            log.error(e.getMessage());
        }
        return new MyStandardMultipartFile(new ApplicationPart(item, null), file.getName());
    }
    
    /**
     * 判断是否指定文件后缀
     *
     * @param file              文件
     * @param expectedExtension 预期后缀
     * @return false: 文件名正确, true: 未指定错误
     */
    public static boolean existsSuffix(MultipartFile file, String expectedExtension) {
        // 参数校验
        if (file == null || StringUtils.isBlank(expectedExtension)) {
            return false;
        }
        
        // 检查文件是否为空
        if (file.isEmpty()) {
            return false;
        }
        
        // 获取文件名并检查
        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)) {
            return false;
        }
        
        // 统一转为小写比较，避免大小写问题
        String normalizedFilename = filename.toLowerCase();
        String normalizedExtension = expectedExtension.toLowerCase().startsWith(".") ? expectedExtension.toLowerCase()
                : "." + expectedExtension.toLowerCase();
        
        // 验证文件后缀和大小
        return !(normalizedFilename.endsWith(normalizedExtension) && file.getSize() > 0);
    }
    
}
