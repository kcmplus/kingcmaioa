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
package com.kingcmaioa;

import lombok.extern.slf4j.Slf4j;
import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 17:12
 */
@Slf4j
@SpringBootApplication(scanBasePackages = {"com.kingcmaioa"}, exclude = {DataSourceAutoConfiguration.class})
@EnableFileStorage
public class KingcmaioaAdminApplication extends SpringBootServletInitializer {
    
    public static void main(String[] args) {
        SpringApplication springApplication = new SpringApplication(KingcmaioaAdminApplication.class);
        ConfigurableApplicationContext ctx = springApplication.run(args);
        // #region agent log
        try {
            boolean classPresent = false;
            String classLoadErr = null;
            try {
                Class.forName("com.kingcmaioa.controller.KcgProductController");
                classPresent = true;
            } catch (Throwable t) {
                classLoadErr = t.getClass().getSimpleName() + ":" + t.getMessage();
            }
            String[] restBeans = ctx.getBeanNamesForAnnotation(RestController.class);
            java.util.List<String> kcgBeans = new java.util.ArrayList<>();
            for (String n : restBeans) {
                if (n.toLowerCase().contains("kcg")) {
                    kcgBeans.add(n);
                }
            }
            String cp = System.getProperty("java.class.path", "");
            boolean exampleOnCp = cp.contains("kingcmaioa-example");
            long exampleCpHits = java.util.Arrays.stream(cp.split(java.io.File.pathSeparator))
                    .filter(p -> p.contains("kingcmaioa-example")).count();
            String payload = "{\"sessionId\":\"7c8548\",\"runId\":\"pre-fix\",\"hypothesisId\":\"A\","
                    + "\"location\":\"KingcmaioaAdminApplication.java:startup\","
                    + "\"message\":\"KCG controller classpath/bean check\","
                    + "\"data\":{\"classPresent\":" + classPresent
                    + ",\"classLoadErr\":" + (classLoadErr == null ? "null" : ("\"" + classLoadErr.replace("\"", "'") + "\""))
                    + ",\"kcgBeanCount\":" + kcgBeans.size()
                    + ",\"kcgBeans\":\"" + String.join(",", kcgBeans).replace("\"", "'") + "\""
                    + ",\"exampleOnCp\":" + exampleOnCp
                    + ",\"exampleCpHits\":" + exampleCpHits
                    + ",\"restBeanTotal\":" + restBeans.length
                    + "},\"timestamp\":" + System.currentTimeMillis() + "}\n";
            java.nio.file.Files.write(
                    java.nio.file.Paths.get("d:\\AI\\kingcmaioa_java_boot_v7.0.0\\kingcmaioa_java_boot_v7.0.0\\debug-7c8548.log"),
                    payload.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND);
        } catch (Throwable ignore) {
        }
        // #endregion
        log.error("KingcmaioaAdmin启动完成");
    }
    
}
