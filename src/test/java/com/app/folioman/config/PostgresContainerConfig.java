package com.app.folioman.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.Network;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
@Import(AuditConfiguration.class)
public class PostgresContainerConfig {

    @Bean(destroyMethod = "close")
    Network sqlContainersNetwork() {
        return Network.newNetwork();
    }

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgreSQLContainer(Network sqlContainersNetwork) {
        return new PostgreSQLContainer(DockerImageName.parse("postgres").withTag("19.0-alpine"))
                .withCommand("postgres", "-c", "max_connections=200")
                .withNetwork(sqlContainersNetwork)
                .withNetworkAliases("postgres");
    }
}
