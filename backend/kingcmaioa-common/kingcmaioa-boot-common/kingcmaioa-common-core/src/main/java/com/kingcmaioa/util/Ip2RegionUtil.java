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

import lombok.extern.slf4j.Slf4j;
import org.lionsoul.ip2region.xdb.LongByteArray;
import org.lionsoul.ip2region.xdb.Searcher;
import org.lionsoul.ip2region.xdb.Version;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.util.FileCopyUtils;

/**
 * IP归属地离线转换 基于Ip2region项目 需要将地址数据库ip2region.xdb放在项目资源目录下的指定位置 /ip2region/ip2region.xdb
 *
 * @author KINGCMAIOA开发平台组
 * @version V5.2.0
 * @copyright 高玥贸易有限公司
 * @date 2025/3/25 10:00
 */
@Slf4j
public class Ip2RegionUtil {
    
    private static final ResourceLoader RESOURCE_LOADER = new DefaultResourceLoader();
    
    private static final String IPREGION_FORMAT_STR = "%s%s%s %s";
    
    // 如果是 IPv4: 设置 xdb 路径为 v4 的 xdb 文件，IP版本指定为 Version.IPv4
    private static final String DB_PATH_4 = "/ip2region/ip2region_v4.xdb";
    
    private static final Version DB_VERSION_4 = Version.IPv4;
    
    private static final Searcher SEARCHER_4;
    
    // 如果是 IPv6: 设置 xdb 路径为 v6 的 xdb 文件，IP版本指定为 Version.IPv6
    private static final String DB_PATH_6 = "/ip2region/ip2region_v6.xdb";
    
    private static final Version DB_VERSION_6 = Version.IPv6;
    
    private static final Searcher SEARCHER_6;
    
    static {
        SEARCHER_4 = loadData(DB_VERSION_4, DB_PATH_4);
        SEARCHER_6 = loadData(DB_VERSION_6, DB_PATH_6);
    }
    
    private Ip2RegionUtil() {
    }
    
    private static Searcher loadData(Version version, String dbPath) {
        // 1、从 dbPath 加载整个 xdb 到内存。
        // 从这个 release 版本开始，xdb 的 buffer 使用 LongByteArray 来存储，避免 xdb 文件过大的时候 int 类型的溢出
        LongByteArray cBuff;
        try {
            Resource resource = RESOURCE_LOADER.getResource(dbPath);
            cBuff = new LongByteArray(FileCopyUtils.copyToByteArray(resource.getInputStream()));
        } catch (Exception e) {
            log.error("failed to load content from `{}`: {}", dbPath, e.getMessage());
            return null;
        }
        
        // 2、使用上述的 cBuff 创建一个完全基于内存的查询对象。
        try {
            return Searcher.newWithBuffer(version, cBuff);
        } catch (Exception e) {
            log.error("加载IP数据库[{}]失败：{}", version, e.getMessage());
            return null;
        }
    }
    
    /**
     * 获取IP地址信息
     *
     * @param ip
     * @return 中国|0|河北省|保定市|联通
     */
    public static String getIpRegion(String ip) {
        if (StringUtil.isNotEmpty(ip)) {
            if (ip.contains(".")) {
                // IPV4
                if (SEARCHER_4 != null) {
                    try {
                        return SEARCHER_4.search(ip);
                    } catch (Exception e) {
                        if (log.isInfoEnabled()) {
                            log.info("解析IP出错: {}, {}", ip, e.getMessage());
                        }
                    }
                }
            } else {
                // IPV6
                if (SEARCHER_6 != null) {
                    try {
                        return SEARCHER_6.search(ip);
                    } catch (Exception e) {
                        if (log.isInfoEnabled()) {
                            log.info("解析IP出错: {}, {}", ip, e.getMessage());
                        }
                    }
                }
            }
        }
        return null;
    }
    
    /**
     * 获取IP格式化后的地址信息
     *
     * @param ip
     * @return 河北省保定市 联通
     */
    public static String getIp2RegionStr(String ip) {
        String region = getIpRegion(ip);
        if (region != null) {
            region = region.replace("0", " ");
            String[] iparr = region.split("[|]");
            if (iparr.length == 4) {
                String country = "";
                // 国内地址节省长度不加中国前缀
                if (!"中国".equals(iparr[0])) {
                    if ("内网IP".equals(iparr[3])) {
                        return "内网IP";
                    }
                    country = iparr[0];
                }
                return String.format(IPREGION_FORMAT_STR, country.trim(), iparr[1].trim(), iparr[2].trim(),
                        iparr[3].trim());
            } else {
                region = region.replaceAll("[|]", "");
            }
        }
        return region;
    }
    
    public static void main(String[] args) {
        String ipStr = "192.168.1.100,10.0.0.50,172.16.254.1,127.0.0.1,192.0.2.1,198.51.100.25,203.0.113.42,113.105"
                + ".128.45,61.139.2.101,221.228.128.56,123.125.71.29,111.172.64.33,183.60.212.18,27.148.192.88,124"
                + ".232.160.5,125.71.128.22,112.96.0.15,182.140.128.9,60.217.128.44,222.73.0.102,219.142.64.88,121.31"
                + ".128.20,8.8.8.8,1.1.1.1,142.250.185.206,151.101.1.69,104.16.132.229,13.107.21.200,203.104.128.10,"
                + "103.2.56.11,52.74.123.45,104.244.42.1,45.33.32.156,139.162.194.88,103.245.148.24,176.58.125.39,209"
                + ".97.146.137,185.110.129.23,94.199.186.120,212.114.155.44";
        String[] ipArr = ipStr.split(",");
        for (String s : ipArr) {
            log.debug(s + ":" + getIp2RegionStr(s));
        }
    }
    
}
