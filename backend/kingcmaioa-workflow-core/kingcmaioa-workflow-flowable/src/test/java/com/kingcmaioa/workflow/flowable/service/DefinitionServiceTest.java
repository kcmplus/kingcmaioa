package com.kingcmaioa.workflow.flowable.service;

import com.kingcmaioa.workflow.common.exception.BizException;
import com.kingcmaioa.workflow.common.model.fo.DefinitionDeployFo;
import com.kingcmaioa.workflow.common.model.vo.DefinitionVo;
import com.zaxxer.hikari.HikariDataSource;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.ProcessEngineConfiguration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DefinitionServiceTest {
    private Connection database;
    private HikariDataSource pool;
    private ProcessEngine engine;
    private DefinitionServiceImpl service;

    @BeforeEach
    void createEngine() throws SQLException {
        String url = "jdbc:h2:mem:" + UUID.randomUUID();
        // Keep the database alive when every application connection has been retired.
        database = DriverManager.getConnection(url, "sa", "");
        pool = new HikariDataSource();
        pool.setJdbcUrl(url);
        pool.setUsername("sa");
        pool.setMinimumIdle(0);
        pool.setMaximumPoolSize(4);
        pool.setConnectionTimeout(3000);
        engine = ProcessEngineConfiguration.createStandaloneInMemProcessEngineConfiguration()
                .setDataSource(pool)
                .setDatabaseSchemaUpdate(ProcessEngineConfiguration.DB_SCHEMA_UPDATE_TRUE)
                .setAsyncExecutorActivate(false)
                .buildProcessEngine();
        service = new DefinitionServiceImpl(engine.getRepositoryService());
    }

    @AfterEach
    void closeEngine() throws SQLException {
        try {
            if (engine != null) engine.close();
        } finally {
            if (pool != null) pool.close();
            if (database != null) database.close();
        }
    }

    private DefinitionDeployFo purchaseReview() {
        DefinitionDeployFo form = new DefinitionDeployFo();
        form.setKey("purchaseReview");
        form.setName("Purchase review");
        try (Scanner xml = new Scanner(getClass().getResourceAsStream("/review.bpmn20.xml"), "UTF-8")) {
            form.setBpmnXml(xml.useDelimiter("\\A").next());
        }
        return form;
    }

    @Test
    void emptyDatabaseReturnsAnEmptyList() {
        assertTrue(service.listDefinition().isEmpty());
    }

    @Test
    void redeploymentReturnsBothVersionsWithTheirOwnIdentifiers() {
        String first = service.deployDefinition(purchaseReview()).getDeploymentId();
        String second = service.deployDefinition(purchaseReview()).getDeploymentId();
        List<DefinitionVo> definitions = service.listDefinition();
        assertEquals(2, definitions.size());
        definitions.sort(Comparator.comparing(DefinitionVo::getDefinitionVersion));
        for (int i = 0; i < definitions.size(); i++) {
            DefinitionVo definition = definitions.get(i);
            assertEquals("purchaseReview", definition.getDefinitionKey());
            assertEquals("Purchase review", definition.getDefinitionName());
            assertEquals(i + 1, definition.getDefinitionVersion().intValue());
            assertNotNull(definition.getDefinitionId());
        }
        assertNotEquals(first, second);
        assertEquals(first, definitions.get(0).getDeploymentId());
        assertEquals(second, definitions.get(1).getDeploymentId());
        assertNotEquals(definitions.get(0).getDefinitionId(), definitions.get(1).getDefinitionId());
    }

    @Test
    @Timeout(10)
    void queryReopensAnEmptyPoolAndReturnsThePublishedDefinition() {
        String deployment = service.deployDefinition(purchaseReview()).getDeploymentId();
        assertTrue(pool.getHikariPoolMXBean().getIdleConnections() > 0);
        pool.getHikariPoolMXBean().softEvictConnections();
        assertEquals(0, pool.getHikariPoolMXBean().getTotalConnections());

        List<DefinitionVo> definitions = service.listDefinition();
        assertEquals(1, definitions.size());
        assertEquals(deployment, definitions.get(0).getDeploymentId());
        assertEquals("purchaseReview", definitions.get(0).getDefinitionKey());
    }

    @Test
    void failedDeploymentPreservesThePublishedDefinition() {
        service.deployDefinition(purchaseReview());
        List<DefinitionVo> published = service.listDefinition();
        assertEquals(1, published.size());
        DefinitionDeployFo invalid = purchaseReview();
        invalid.setBpmnXml("<definitions>");
        assertThrows(BizException.class, () -> service.deployDefinition(invalid));
        assertEquals(published, service.listDefinition());
    }
}
