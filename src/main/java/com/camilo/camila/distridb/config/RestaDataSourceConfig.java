package com.camilo.camila.distridb.config;


import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.camilo.camila.distridb.repository.resta",
        entityManagerFactoryRef = "restaEntityManagerFactory",
        transactionManagerRef = "restaTransactionManager"
)
public class RestaDataSourceConfig {
    @Bean(name = "restaDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.resta")
    public DataSource restaDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "restaEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean restaEntityManagerFactory(
            @Qualifier("restaDataSource") DataSource dataSource,
            EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(dataSource)
                .packages("com.camilo.camila.distridb.model")
                .persistenceUnit("resta")
                .build();
    }
    @Bean(name = "restaTransactionManager")
    public PlatformTransactionManager restaTransactionManager(
            @Qualifier("restaEntityManagerFactory") LocalContainerEntityManagerFactoryBean emf) {
        EntityManagerFactory factory = emf.getObject();
        if (factory == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado");
        }
        return new JpaTransactionManager(factory);
    }
}
