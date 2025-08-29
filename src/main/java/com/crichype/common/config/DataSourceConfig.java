package com.crichype.common.config;

import com.crichype.common.constants.Constants;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.modelmapper.internal.util.Assert;


import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Value(Constants.DATASOURCE_DRIVER_CLASS_NAME)
    private String driverClassName;

    @Value(Constants.DATASOURCE_URL)
    private String jdbcURL;

    @Value(Constants.DATASOURCE_USERNAME)
    private String username;

    @Value(Constants.DATASOURCE_PASSWORD)
    private String password;

    @Value("${spring.datasource.hikari.maximum-pool-size:10}")
    private int maximumPoolSize;

    @Value("${spring.datasource1.url:#{null}}")
    private String secondaryJdbcUrl;

    @Value("${spring.datasource1.username:#{null}}")
    private String secondaryUsername;

    @Value("${spring.datasource1.password:#{null}}")
    private String secondaryPassword;

    @Autowired
    private VaultConfig vaultConfig;

    @Bean
    @Primary
    public DataSource getDataSource() {
        HikariConfig config = new HikariConfig();
        config.setDriverClassName(Assert.notNull(driverClassName));
        config.setJdbcUrl(jdbcURL);
        config.setUsername(vaultConfig.getVaultProperty(username));
        config.setPassword(vaultConfig.getVaultProperty(password));
        config.setMaximumPoolSize(maximumPoolSize);
        return new HikariDataSource(config);
    }

    @Bean
    @Qualifier("secondaryDataSource")
    public DataSource getDataSource1() {
        if (StringUtils.isNotEmpty(secondaryJdbcUrl)) {
            HikariConfig config = new HikariConfig();
            config.setDriverClassName(Assert.notNull(driverClassName));
            config.setJdbcUrl(secondaryJdbcUrl);
            config.setUsername(vaultConfig.getVaultProperty(secondaryUsername));
            config.setPassword(vaultConfig.getVaultProperty(secondaryPassword));
            config.setMaximumPoolSize(maximumPoolSize);
            return new HikariDataSource(config);
        }
        return null;
    }

}