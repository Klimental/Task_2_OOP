package com.cms;

import com.google.inject.Guice;
import com.google.inject.Injector;
import java.util.Date;

/**
 * Головний клас для демонстрації роботи програми
 */
public class Main {
    public static void main(String[] args) {

        // 1. Створюємо Injector з модулем, який налаштовує SQLite
        Injector injector = Guice.createInjector(new MaterialModule());

        // 2. Отримуємо екземпляр Vydannya через Google Guice (без new!)
        Vydannya vydannya = injector.getInstance(Vydannya.class);

        // Інші об’єкти, які не потребують DI, можна створювати вручну
        Zhurnalist zhurnalist = new Zhurnalist("Іван Петренко", 1, "Політика");
        Redaktor redaktor = new Redaktor("Марія Коваленко", 2, "Головний редактор");
        Yuryst yuryst = new Yuryst("Олег Сидоренко", 3, "Медіа право");

        // Система перевірки плагіату (не має залежностей → new ок)
        SystemaPerevirkePlagiatu systema = new SystemaPerevirkePlagiatu();

        System.out.println("\n=== Демонстрація робочого процесу ===\n");

        // 1. Журналіст подає пропозицію
        Material material = zhurnalist.podatyPropozyciyu("Розвиток міського транспорту");

        // 2. Редактор вносить правки
        redaktor.vnestyPravky(material);

        // 3. Перевірка на плагіат
        boolean isPlagiat = systema.pereviryty(material);
        System.out.println("Результат перевірки на плагіат: " +
                (isPlagiat ? "Виявлено плагіат" : "Плагіату не виявлено"));

        // 4. Юрист перевіряє ризики
        String vysnovok = yuryst.perevirytyRyzyky(material);
        System.out.println("Висновок юриста: " + vysnovok);

        // 5. Редактор погоджує випуск
        redaktor.pogodytyVypusk(material);

        // 6. Планування публікації
        zhurnalist.planuvatyPublikaciyu();
        redaktor.planuvatyPublikaciyu();
        yuryst.planuvatyPublikaciyu();

        // 7. Публікація матеріалу
        redaktor.publikuvaty(material, new Date());

        // 8. Додавання матеріалу до видання (автоматично → запис у SQLite)
        vydannya.dodatyMaterial(material);

        System.out.println("\nМатеріал збережено у базі даних SQLite.\n");

        // Запускаємо веб-сервер для перегляду
        runWebMode(injector);
    }

    /**
     * Запускає веб-режим для перегляду матеріалів на веб-сторінці.
     *
     * @param injector Google Guice injector
     */
    private static void runWebMode(Injector injector) {
        MaterialWebView webView = injector.getInstance(MaterialWebView.class);
        webView.start(8080);
    }
}
