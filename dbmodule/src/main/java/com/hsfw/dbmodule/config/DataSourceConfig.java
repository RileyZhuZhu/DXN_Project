package com.hsfw.dbmodule.config;

import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@Configuration
@MapperScan(basePackages = "com.hsfw.dbmodule.dao", sqlSessionFactoryRef = "SqlSessionFactory")
public class DataSourceConfig {
    @Primary
    @Bean(name = "primaryDataSource")
    @ConfigurationProperties(prefix = "dualdatasource.primary")
    public DataSource getDateSourcePrimary() {
        return DataSourceBuilder.create().build();
    }
    @Bean(name = "slaveDataSource")
    @ConfigurationProperties(prefix = "dualdatasource.slave")
    public DataSource getDateSourceSlave() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "customerDataSource")
    @ConfigurationProperties(prefix = "dualdatasource.customer")
    public DataSource getDateSourceCustomer() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "dynamicDataSource")
    public DynamicDualDataSource DataSource(@Qualifier("primaryDataSource") DataSource primaryDataSource,
                                        @Qualifier("slaveDataSource") DataSource slaveDataSource,
                                        @Qualifier("customerDataSource") DataSource customerDataSource) {
        Map<Object, Object> targetDataSource = new HashMap<>();
        targetDataSource.put(DataSourceType.DataBaseType.PRIMARY, primaryDataSource);
        targetDataSource.put(DataSourceType.DataBaseType.SLAVE, slaveDataSource);
        targetDataSource.put(DataSourceType.DataBaseType.CUSTOMER, customerDataSource);
        DynamicDualDataSource dataSource = new DynamicDualDataSource();
        dataSource.setTargetDataSources(targetDataSource);
        dataSource.setDefaultTargetDataSource(primaryDataSource);
        return dataSource;
    }

    @Bean
    public DatabaseIdProvider databaseIdProvider(){
        DatabaseIdProvider databaseIdProvider = new VendorDatabaseIdProvider();
        Properties p = new Properties();
        p.setProperty("DM DBMS","dm");
        p.setProperty("MySQL","mysql");
        databaseIdProvider.setProperties(p);
        return databaseIdProvider;
    }
    @Bean(name = "SqlSessionFactory")
    public SqlSessionFactory mysqlSqlSessionFactory(@Qualifier("dynamicDataSource") DataSource dynamicDataSource)
            throws Exception {
        SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
        org.apache.ibatis.session.Configuration configuration = new org.apache.ibatis.session.Configuration();
        configuration.setCallSettersOnNulls(true);
        bean.setConfiguration(configuration);
        bean.setDataSource(dynamicDataSource);
        bean.setDatabaseIdProvider(databaseIdProvider());
        bean.setMapperLocations(
                new PathMatchingResourcePatternResolver().getResources("classpath*:mapper/**/*.xml"));
        return bean.getObject();
    }

}
