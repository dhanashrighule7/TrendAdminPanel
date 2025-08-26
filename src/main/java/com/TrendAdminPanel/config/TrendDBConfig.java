package com.TrendAdminPanel.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.TrendAdminPanel.repository",  // TrendAdminPanel repo
        entityManagerFactoryRef = "trendEntityManagerFactory",
        transactionManagerRef = "trendTransactionManager"
)
public class TrendDBConfig {

    @Primary
    @Bean(name = "trendDataSource")
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource trendDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Primary
    @Bean(name = "trendEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean trendEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("trendDataSource") DataSource dataSource) {

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.show_sql", true);
        properties.put("hibernate.format_sql", true);
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");

        return builder
                .dataSource(dataSource)
                .packages("com.TrendAdminPanel.entity")  // Trend entities
                .persistenceUnit("trend")
                .properties(properties)
                .build();
    }

    @Primary
    @Bean(name = "trendTransactionManager")
    public PlatformTransactionManager trendTransactionManager(
            @Qualifier("trendEntityManagerFactory") LocalContainerEntityManagerFactoryBean trendEntityManagerFactory) {
        return new JpaTransactionManager(trendEntityManagerFactory.getObject());
    }
}
