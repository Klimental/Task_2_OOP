package com.cms;

import com.google.inject.Inject;
import java.util.List;

/**
 * Контролер для управління матеріалами.
 * Обробляє запити від вигляду (WebView) і звертається до служби (MaterialService)
 * для отримання даних.
 */
public class MaterialController {

    private final Vydannya vydannya;

    /**
     * Конструктор з впровадженням залежності від Vydannya.
     *
     * @param vydannya об'єкт видання
     */
    @Inject
    public MaterialController(Vydannya vydannya) {
        this.vydannya = vydannya;
    }

    /**
     * Отримує список всіх матеріалів через видання.
     *
     * @return список матеріалів
     */
    public List<Material> getAllMaterials() {
        return vydannya.getAllMaterials();
    }
}
