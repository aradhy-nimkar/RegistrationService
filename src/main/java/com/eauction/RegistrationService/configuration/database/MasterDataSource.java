package com.eauction.RegistrationService.configuration.database;


import java.lang.management.ManagementFactory;
import java.sql.Connection;
import java.sql.SQLException;

import javax.management.JMX;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.eauction.RegistrationService.configuration.record.DbConfigurationModel;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class MasterDataSource {

    @Autowired
    DbConfigurationModel configData;

    private boolean initializedFlag = false;
    private static final HikariConfig config = new HikariConfig();
    private static HikariDataSource ds;

    public static MBeanServer mBeanServer = ManagementFactory.getPlatformMBeanServer();
    public static HikariPoolMXBean poolProxy;

    @Bean
    public DataSource dataSource() {
        return ds;
    }

    @PostConstruct
    public void initializeDatabase() {
        init();
        System.out.println("Initializing Master Database Connection");
    }

    public void init() {
        createMasterDataSource();
    }

    private void createMasterDataSource() {
        if (!initializedFlag) {
            initializedFlag = true;
            try {
                log.info("Initializing Master Database Source");
                config.setJdbcUrl(configData.masterDbUrl().trim());
                config.setUsername(configData.masterDbUser().trim());
                config.setPassword(configData.masterDbPassword().trim());
                config.setDriverClassName(configData.masterDbDriver().trim());
                config.addDataSourceProperty("cachePrepStmts", "true");
                config.addDataSourceProperty("prepStmtCacheSize", "250");
                config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
                config.setPoolName("Master");
                config.setMaximumPoolSize(configData.masterDbMaxConn());
                config.setMinimumIdle(configData.masterDbMinConn());
                config.setRegisterMbeans(true);
                config.setSchema("master");
                ds = new HikariDataSource(config);
                final Connection con = ds.getConnection();
                con.close();
                final ObjectName poolName = new ObjectName("com.zaxxer.hikari:type=Pool (" + ds.getPoolName() + ")");
                poolProxy = JMX.newMXBeanProxy(mBeanServer, poolName, HikariPoolMXBean.class);
            } catch (final Exception e) {
                e.printStackTrace();
                log.error("Exception in DB Connection Exception:" + e.getMessage());
            }
        }
    }

    public Connection getMasterDBConnection() throws Exception {
        log.info("Before Getting Database Connection :: Active : " + poolProxy.getActiveConnections() + " Waiting : "
                + poolProxy.getThreadsAwaitingConnection() + " Total : " + poolProxy.getTotalConnections());
        Connection conn = ds.getConnection();
        log.info("After Getting Database Connection :: Active : " + poolProxy.getActiveConnections() + " Waiting : "
                + poolProxy.getThreadsAwaitingConnection() + " Total : " + poolProxy.getTotalConnections());
        return conn;
    }

    public void closeConnection(@NotNull Connection con) {
        if (con != null) {
            log.info("Inside closeConnection");
            try {
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
                log.error("Error in closeRsPstmtConn " + e.getMessage());
            }
        }
    }

}

