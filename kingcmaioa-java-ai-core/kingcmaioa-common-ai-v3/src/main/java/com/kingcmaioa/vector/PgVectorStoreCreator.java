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
import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.jdbc.core.JdbcTemplate;

@RequiredArgsConstructor
public class PgVectorStoreCreator implements VectorStoreCreator {
    
    private final PgVectorStoreProperties properties;
    
    private final JdbcTemplate jdbcTemplate;
    
    @Override
    public VectorStore createVectorStore(EmbeddingModel embeddingModel) {
        return createVectorStore(embeddingModel, PgVectorStore.INVALID_EMBEDDING_DIMENSION);
    }
    
    @Override
    public VectorStore createVectorStore(EmbeddingModel embeddingModel, int dimensions) {
        var initializeSchema = properties.isInitializeSchema();
        PgVectorStore pgVectorStore = PgVectorStore.builder(jdbcTemplate, embeddingModel)
                .schemaName(properties.getSchemaName())
                .idType(properties.getIdType())
                .vectorTableName(VectorConst.VECTOR_TABLE_NAME + dimensions)
                .vectorTableValidationsEnabled(properties.isSchemaValidation())
                .dimensions(dimensions)
                .distanceType(properties.getDistanceType())
                .removeExistingVectorStoreTable(properties.isRemoveExistingVectorStoreTable())
                .indexType(properties.getIndexType())
                .initializeSchema(initializeSchema)
                .maxDocumentBatchSize(properties.getMaxDocumentBatchSize())
                .build();
        pgVectorStore.afterPropertiesSet();
        return pgVectorStore;
    }
}
