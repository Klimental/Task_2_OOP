package com.cms;
import com.cms.webserver.JavalinWebServer;
import com.cms.webserver.WebServer;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.name.Names;

public class MaterialModule extends AbstractModule {

    @Override
    protected void configure() {
        // Прив'язуємо JDBC URL для БД SQLite
        bind(String.class)
            .annotatedWith(Names.named("JDBC_URL"))
            .toInstance("jdbc:sqlite:target/materials.db");
    }

    @Provides
    @Singleton
    Connection provideConnection(@Named("JDBC_URL") String url) {
        try {
            Connection connection = DriverManager.getConnection(url);
            createTablesIfNotExists(connection);
            return connection;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create SQLite connection", e);
        }
    }

    // Створює таблиці для класу Material
    private void createTablesIfNotExists(Connection connection) {
        String createMaterialTableSQL =
                "CREATE TABLE IF NOT EXISTS materials (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nazva TEXT NOT NULL, " +
                "status TEXT NOT NULL" +
                ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createMaterialTableSQL);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create table 'materials'", e);
        }
    }

    @Provides
    @Singleton
    WebServer provideWebServer() {
        return new JavalinWebServer();
    }
}