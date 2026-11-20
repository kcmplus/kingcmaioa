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
package com.kingcmaioa.vector;

import com.kingcmaioa.constant.VectorConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.util.VectorStoreUtil;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.List;

@Configuration(proxyBeanMethods = false)
public class VectorStoreAutoConfiguration {
    
    @Bean
    public Object initVector(ObjectProvider<List<VectorStoreCreator>> vectorStoreCreatorProvider) {
        List<VectorStoreCreator> vectorStoreCreators = vectorStoreCreatorProvider.getIfAvailable();
        if (vectorStoreCreators != null && !vectorStoreCreators.isEmpty()) {
            VectorStoreUtil.init(vectorStoreCreators.get(0));
        }
        return new Object();
    }
    
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnProperty(prefix = PgVectorStoreProperties.CONFIG_PREFIX
            + ".data-source", name = "url", matchIfMissing = false)
    public static class InPgVectorStore {
        
        @Bean
        @ConditionalOnMissingBean
        @ConfigurationProperties(prefix = PgVectorStoreProperties.CONFIG_PREFIX)
        public PgVectorStoreProperties pgVectorStoreProperties() {
            return new PgVectorStoreProperties();
        }
        
        @Bean(name = VectorConst.PG_JDBC_BEAN)
        @ConditionalOnMissingBean(name = VectorConst.PG_JDBC_BEAN)
        public JdbcTemplate pgVectorJdbcTemplate(PgVectorStoreProperties pgVectorStoreProperties) throws SQLException {
            DbLinkEntity dbLinkEntity = new DbLinkEntity();
            dbLinkEntity.setDbType(DbBase.POSTGRE_SQL);
            dbLinkEntity.setUrl(pgVectorStoreProperties.getDataSource().getUrl());
            dbLinkEntity.setUserName(pgVectorStoreProperties.getDataSource().getUserName());
            dbLinkEntity.setPassword(pgVectorStoreProperties.getDataSource().getPassword());
            dbLinkEntity.setDriver(pgVectorStoreProperties.getDataSource().getDriverClass());
            DataSource dataSource = DynamicDataSourceUtil.createDataSource(dbLinkEntity);
            return new JdbcTemplate(dataSource);
        }
        
        @Bean
        @ConditionalOnMissingBean
        @Order(1)
        public PgVectorStoreCreator pgVectorStoreCreator(PgVectorStoreProperties pgVectorStoreProperties,
                @Qualifier(value = VectorConst.PG_JDBC_BEAN) JdbcTemplate pgVectorJdbcTemplate) {
            return new PgVectorStoreCreator(pgVectorStoreProperties, pgVectorJdbcTemplate);
        }
        
    }
    
}
