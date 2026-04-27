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
        basePackages = "com.camilo.camila.distridb.repository.division",
        entityManagerFactoryRef = "divisionEntityManagerFactory",
        transactionManagerRef = "divisionTransactionManager"
)
public class DivisionDataSourceConfig {
    @Bean(name = "divisionDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.division")
    public DataSource divisionDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "divisionEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean divisionEntityManagerFactory(
            @Qualifier("divisionDataSource") DataSource dataSource,
            EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(dataSource)
                .packages("com.camilo.camila.distridb.model")
                .persistenceUnit("division")
                .build();
    }
    @Bean(name = "divisionTransactionManager")
    public PlatformTransactionManager divisionTransactionManager(
            @Qualifier("divisionEntityManagerFactory")
            LocalContainerEntityManagerFactoryBean emf) {

        EntityManagerFactory factory = emf.getObject();
        if (factory == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado");
        }
        return new JpaTransactionManager(factory);
    }
}
