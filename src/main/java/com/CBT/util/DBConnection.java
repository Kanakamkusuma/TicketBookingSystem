package com.CBT.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;

public class DBConnection {
    private static final String dbUrl= "jdbc:mysql://localhost:3306/ticketbookingsystem";
    private static final String user = "root";
    private static final String password = "Kusuma@777";

    public static <HikariConfig> DataSource getConnection() {

        HikariConfig config = new HikariConfig();
e         config.setJdbcUrl(dbUrl);
        config.setUsername(user);
        config.setPassword(password);

        //config connection pool
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);

        HikariDataSource ds = new HikariDataSource(config);

        return ds;
}



}
