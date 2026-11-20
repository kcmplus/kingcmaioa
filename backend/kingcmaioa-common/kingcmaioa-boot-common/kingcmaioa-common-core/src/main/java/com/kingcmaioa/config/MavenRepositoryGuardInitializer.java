package com.kingcmaioa.config;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.Ordered;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Properties;

/**
 * 启动前校验私服地址与授权签名。
 *
 * <p>与旧实现的关键差异：不再比对明文常量，而是校验供应商私钥签发的授权凭证。
 * 明文地址可被直接改写，签名无法伪造——没有私钥就构造不出合法凭证。
 *
 * <p>授权文件 {@code kingcmaioa-license.properties} 由构建时注入到 jar 资源中，
 * 内容含私服地址、签发对象与到期时间，signature 字段为供应商私钥的 RSA-SHA256 签名。
 */
public class MavenRepositoryGuardInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext>, Ordered {

    /** 授权凭证文件名（位于 jar 内 classpath 根目录） */
    private static final String LICENSE_RESOURCE = "kingcmaioa-license.properties";

    private static final String KEY_REPO_URL = "repoUrl";
    private static final String KEY_CUSTOMER = "customer";
    private static final String KEY_EXPIRES = "expires";
    private static final String KEY_SIGNATURE = "signature";

    /** 供应商公钥（Base64 X.509 编码）。仅公钥进入交付物，私钥永不外发。 */
    private static final String VENDOR_PUBLIC_KEY =
            "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx4ffZBefExsgjujhZKVCkrXW63baCydz7XyAuSjCmdEx9EYYWkhNY++sc3TIkDQ5jYPkV/B1sq35ByCGsKNf2dozRPI3rvHjPaVIZ2K+7NELjirWryRFSGE/V7cOt4FAQ7cBtyj3e4+G70vO8cdm+4MrgPbl4/DZwsNOzJjfnkTQkrpfhZ2Yxx88aFvHMjEznpR8PBjcN6q38sLmLmUl4S602AVq2DhRLWJl/qVZ/DmB9CrUP5gDSQn7tDs0TYI4i2nMT9JObdsc8G/X99+0ME1JpWOvPlNXSvq84XvqURjvyjX7lIVf4MjegPeGFqR467CXl0aRn/uODpXIsqmECwIDAQAB";

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        Properties license = loadLicense();

        if (!verifySignature(license)) {
            throw new IllegalStateException(
                    "授权凭证签名校验失败，系统已拒绝启动。请勿修改授权文件，请联系供应商重新签发。");
        }

        String repoUrl = license.getProperty(KEY_REPO_URL);
        if (repoUrl == null || repoUrl.trim().isEmpty()) {
            throw new IllegalStateException("授权凭证缺少私服地址字段，已拒绝启动。");
        }

        String expires = license.getProperty(KEY_EXPIRES);
        if (expires != null && !expires.trim().isEmpty() && isExpired(expires)) {
            throw new IllegalStateException("授权已于 " + expires + " 到期，请联系供应商续期。");
        }
    }

    /**
     * 校验授权凭证签名。签名覆盖除 signature 外的全部字段，
     * 因此私服地址、客户名、到期时间任何一项被篡改都会导致验签失败。
     */
    private static boolean verifySignature(Properties license) {
        // 只信任编译进类里的供应商公钥。授权文件里的 publicKey 不能参与验签，否则客户可自签。
        String publicKeyBase64 = VENDOR_PUBLIC_KEY == null ? "" : VENDOR_PUBLIC_KEY.trim();
        String signatureBase64 = license.getProperty(KEY_SIGNATURE);
        if (publicKeyBase64.isEmpty() || signatureBase64 == null || signatureBase64.trim().isEmpty()) {
            return false;
        }
        try {
            byte[] keyBytes = Base64.getDecoder().decode(publicKeyBase64);
            PublicKey publicKey = KeyFactory.getInstance("RSA")
                    .generatePublic(new X509EncodedKeySpec(keyBytes));

            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            signature.update(canonicalPayload(license).getBytes(StandardCharsets.UTF_8));
            return signature.verify(Base64.getDecoder().decode(signatureBase64.trim()));
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 构造参与签名的规范化内容，字段顺序固定，避免 Properties 遍历顺序影响验签。
     */
    private static String canonicalPayload(Properties license) {
        return String.join("\n",
                "repoUrl=" + nullToEmpty(license.getProperty(KEY_REPO_URL)),
                "customer=" + nullToEmpty(license.getProperty(KEY_CUSTOMER)),
                "expires=" + nullToEmpty(license.getProperty(KEY_EXPIRES)));
    }

    private static String nullToEmpty(String v) {
        return v == null ? "" : v.trim();
    }

    /** 解析 yyyy-MM-dd 日期，与今天比较判断是否过期 */
    private static boolean isExpired(String expires) {
        try {
            return java.time.LocalDate.parse(expires.trim()).isBefore(java.time.LocalDate.now());
        } catch (Exception e) {
            throw new IllegalStateException("授权到期时间格式非法，已拒绝启动。", e);
        }
    }

    private static Properties loadLicense() {
        try (InputStream in = MavenRepositoryGuardInitializer.class.getClassLoader()
                .getResourceAsStream(LICENSE_RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException(
                        "缺少授权凭证 " + LICENSE_RESOURCE + "，已拒绝启动。请联系供应商获取授权。");
            }
            Properties props = new Properties();
            props.load(new ByteArrayInputStream(readAll(in)));
            return props;
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("读取授权凭证失败，已拒绝启动。", e);
        }
    }

    private static byte[] readAll(InputStream in) throws java.io.IOException {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        return out.toByteArray();
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }

    /** 供签发工具复用：生成规范化签名字符串 */
    public static String payloadOf(String repoUrl, String customer, String expires) {
        return String.join("\n", "repoUrl=" + repoUrl, "customer=" + customer, "expires=" + expires);
    }

    static {
        // 触发起作用，确保 UTF-8 读取语义在旧 JDK 下也一致
        StandardCharsets.UTF_8.name();
    }
}
