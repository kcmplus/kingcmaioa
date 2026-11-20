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
package cn.keking.utils;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;

/**
 * @author 高雄
 * 基于HttpClient 4.x（JDK8兼容）
 */
public class SslUtils {
    
    /**
     * 创建忽略SSL验证的HttpClient
     */
    public static CloseableHttpClient createHttpClientIgnoreSsl() throws Exception {
        return configureHttpClientBuilder(HttpClients.custom(), true, true).build();
    }
    
    /**
     * 配置HttpClientBuilder，支持SSL和重定向配置
     * @param builder HttpClientBuilder
     * @param ignoreSSL 是否忽略SSL验证
     * @param enableRedirect 是否启用重定向
     * @return 配置好的HttpClientBuilder
     */
    public static HttpClientBuilder configureHttpClientBuilder(HttpClientBuilder builder,
            boolean ignoreSSL,
            boolean enableRedirect) throws Exception {
        // 配置SSL
        if (ignoreSSL) {
            // 创建自定义的SSL上下文
            SSLContext sslContext = createIgnoreVerifySSL();
            
            // 使用SSLConnectionSocketFactory构建SSL连接工厂
            SSLConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(
                    sslContext, NoopHostnameVerifier.INSTANCE);
            
            // 使用连接管理器
            PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
            
            // 配置连接池参数
            connectionManager.setMaxTotal(200);
            connectionManager.setDefaultMaxPerRoute(20);
            
            builder.setConnectionManager(connectionManager);
            builder.setSSLSocketFactory(sslSocketFactory);
        }
        
        // 配置请求参数
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(10000)
                .setSocketTimeout(72000)
                .setConnectTimeout(2000)
                .setRedirectsEnabled(enableRedirect)
                .setMaxRedirects(5)
                .build();
        builder.setDefaultRequestConfig(requestConfig);
        
        if (!enableRedirect) {
            builder.disableRedirectHandling();
        }
        
        return builder;
    }
    
    /**
     * 创建忽略SSL验证的SSLContext
     * 修改为public访问权限
     */
    public static SSLContext createIgnoreVerifySSL() throws Exception {
        // 使用TLSv1.2
        SSLContext sc = SSLContext.getInstance("TLSv1.2");
        
        // 实现一个X509TrustManager，忽略所有证书验证
        X509TrustManager trustManager = new X509TrustManager() {
            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType) {
                // 信任所有客户端证书
            }
            
            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType) {
                // 信任所有服务器证书
            }
            
            @Override
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
        
        sc.init(null, new javax.net.ssl.TrustManager[]{trustManager}, new java.security.SecureRandom());
        return sc;
    }
}
