package com.cms;

import com.cms.webserver.HttpContext;
import com.cms.webserver.WebServer;
import com.google.inject.Inject;
import java.util.List;

/**
 * Веб-інтерфейс для відображення матеріалів видання.
 * Працює в GitHub Codespaces та інших серверних середовищах.
 */
public class MaterialWebView {
    private final MaterialController controller;
    private final WebServer server;

    /**
     * Конструктор для створення веб-сервера.
     *
     * @param controller контролер для обробки даних
     * @param server вебсервер для обробки запитів
     */
    @Inject
    public MaterialWebView(MaterialController controller, WebServer server) {
        this.controller = controller;
        this.server = server;
        setupRoutes();
    }

    /**
     * Налаштування маршрутів веб-додатку.
     */
    private void setupRoutes() {
        // CORS configuration для роботи з Live Server
        server.before(context -> {
            context.header("Access-Control-Allow-Origin", "*");
            context.header("Access-Control-Allow-Methods", "GET, OPTIONS");
            context.header("Access-Control-Allow-Headers", "Content-Type");
        });

        // OPTIONS request для CORS preflight
        server.options("/*", context -> {
            context.status(200);
        });

        // API для отримання всіх матеріалів
        server.get("/api/materials", this::getAllMaterials);
    }

    /**
     * Обробник GET-запиту для отримання всіх матеріалів.
     */
    private void getAllMaterials(HttpContext context) {
        try {
            context.json(controller.getAllMaterials());
        } catch (Exception e) {
            context.status(500).result("Помилка при отриманні даних: " + e.getMessage());
        }
    }

    /**
     * Запускає веб-сервер на вказаному порту.
     *
     * @param port порт для запуску сервера
     */
    public void start(int port) {
        server.start(port);
        System.out.println("──────────────────────────────────────────────");
        System.out.println("CMS Web Server запущено!\n");
        System.out.println("REST API: http://localhost:" + port + "\n");
        System.out.println("Відкрийте src/main/resources/index.html");
        System.out.println("за допомогою Live Server (VS Code extension)\n");
        System.out.println("Endpoint:");
        System.out.println("   GET  /api/materials - перегляд матеріалів");
        System.out.println("──────────────────────────────────────────────");
    }

    /**
     * Зупиняє веб-сервер.
     */
    public void stop() {
        server.stop();
    }
}
