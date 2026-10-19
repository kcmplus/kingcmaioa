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
/*
 * Copyright 2023-2024 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.kingcmaioa.vector;

import lombok.Data;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore.PgDistanceType;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore.PgIndexType;
import org.springframework.ai.vectorstore.properties.CommonVectorStoreProperties;

/**
 * Configuration properties for PostgreSQL Vector Store.
 *
 * @author Christian Tzolov
 * @author Muthukumaran Navaneethakrishnan
 * @author Soby Chacko
 */
public class PgVectorStoreProperties extends CommonVectorStoreProperties {
    
    public static final String CONFIG_PREFIX = "spring.ai.vectorstore.pgvector";
    
    private PgIndexType indexType = PgIndexType.HNSW;
    
    private PgDistanceType distanceType = PgDistanceType.COSINE_DISTANCE;
    
    private boolean removeExistingVectorStoreTable = false;
    
    private String schemaName = PgVectorStore.DEFAULT_SCHEMA_NAME;
    
    private PgVectorStore.PgIdType idType = PgVectorStore.PgIdType.UUID;
    
    private boolean schemaValidation = PgVectorStore.DEFAULT_SCHEMA_VALIDATION;
    
    private int maxDocumentBatchSize = PgVectorStore.MAX_DOCUMENT_BATCH_SIZE;
    
    private DataSource dataSource;
    
    public PgIndexType getIndexType() {
        return this.indexType;
    }
    
    public void setIndexType(PgIndexType createIndexMethod) {
        this.indexType = createIndexMethod;
    }
    
    public PgDistanceType getDistanceType() {
        return this.distanceType;
    }
    
    public void setDistanceType(PgDistanceType distanceType) {
        this.distanceType = distanceType;
    }
    
    public boolean isRemoveExistingVectorStoreTable() {
        return this.removeExistingVectorStoreTable;
    }
    
    public void setRemoveExistingVectorStoreTable(boolean removeExistingVectorStoreTable) {
        this.removeExistingVectorStoreTable = removeExistingVectorStoreTable;
    }
    
    public String getSchemaName() {
        return this.schemaName;
    }
    
    public void setSchemaName(String schemaName) {
        this.schemaName = schemaName;
    }
    
    public PgVectorStore.PgIdType getIdType() {
        return this.idType;
    }
    
    public void setIdType(PgVectorStore.PgIdType idType) {
        this.idType = idType;
    }
    
    public boolean isSchemaValidation() {
        return this.schemaValidation;
    }
    
    public void setSchemaValidation(boolean schemaValidation) {
        this.schemaValidation = schemaValidation;
    }
    
    public int getMaxDocumentBatchSize() {
        return this.maxDocumentBatchSize;
    }
    
    public void setMaxDocumentBatchSize(int maxDocumentBatchSize) {
        this.maxDocumentBatchSize = maxDocumentBatchSize;
    }
    
    public DataSource getDataSource() {
        return dataSource;
    }
    
    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Data
    static class DataSource {
        
        private String url;
        
        private String userName;
        
        private String password;
        
        private String driverClass = "org.postgresql.Driver";
    }
    
}
