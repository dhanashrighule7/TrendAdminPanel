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
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(basePackages = "com.TrendAdminPanel.adportal.repository", // AdPortal repos are also here
		entityManagerFactoryRef = "adportalEntityManagerFactory", transactionManagerRef = "adportalTransactionManager")
public class AdPortalDBConfig {

	@Bean(name = "adportalDataSource")
	@ConfigurationProperties(prefix = "adportal.datasource")
	public DataSource adportalDataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean(name = "adportalEntityManagerFactory")
	public LocalContainerEntityManagerFactoryBean adportalEntityManagerFactory(EntityManagerFactoryBuilder builder,
			@Qualifier("adportalDataSource") DataSource dataSource) {

		Map<String, Object> properties = new HashMap<>();
		properties.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		properties.put("hibernate.hbm2ddl.auto", "update"); // keep update if you want CRUD + table auto creation
		properties.put("hibernate.show_sql", true);
		properties.put("hibernate.format_sql", true);

		return builder.dataSource(dataSource).packages("com.TrendAdminPanel.adportal.entity") // AdPortal entities also
				.persistenceUnit("adportal").properties(properties).build();
	}

	@Bean(name = "adportalTransactionManager")
	public PlatformTransactionManager adportalTransactionManager(
			@Qualifier("adportalEntityManagerFactory") LocalContainerEntityManagerFactoryBean adportalEntityManagerFactory) {
		return new JpaTransactionManager(adportalEntityManagerFactory.getObject());
	}
}
