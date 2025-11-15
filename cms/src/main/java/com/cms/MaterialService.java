package com.cms;

import com.google.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Сервіс для збереження об’єктів Material у базу даних SQLite.
 */
public class MaterialService {

    private final Connection connection;

    /**
     * Конструктор з впровадженням залежності від драйвера SQLite (Google Guice).
     *
     * @param connection активне з’єднання з БД
     */
    @Inject
    public MaterialService(Connection connection) {
        this.connection = connection;
    }

    /**
     * Зберігає об’єкт Material у таблицю 'materials'.
     *
     * @param material об’єкт, який потрібно зберегти
     */
    public void saveMaterial(Material material) {
        String sql = "INSERT INTO materials (nazva, status) VALUES (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, material.getNazva());
            statement.setString(2, material.getStatus());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save Material", e);
        }
    }
}
