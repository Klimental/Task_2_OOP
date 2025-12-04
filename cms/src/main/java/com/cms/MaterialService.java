package com.cms;

import com.google.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    /**
     * Отримує список всіх матеріалів з бази даних.
     *
     * @return список матеріалів
     */
    public List<Material> getAllMaterials() {
        List<Material> materials = new ArrayList<>();
        String sql = "SELECT nazva, status FROM materials";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Material material = new Material(resultSet.getString("nazva"));
                String status = resultSet.getString("status");
                // Встановлюємо статус через метод оновлення
                if (!status.equals("Новий")) {
                    material.onovytyStatus(status);
                }
                materials.add(material);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve Materials", e);
        }

        return materials;
    }
}
