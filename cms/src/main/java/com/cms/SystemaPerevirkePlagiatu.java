package com.cms;
/**
 * Клас для перевірки плагіату
 */
public class SystemaPerevirkePlagiatu {
    /**
     * Метод для перевірки матеріалу на плагіат
     * @param material Матеріал для перевірки
     * @return Результат перевірки
     */
    public Boolean pereviryty(Material material) {
        System.out.println("Перевірка матеріалу '" + material.getNazva() + "' на плагіат...");
        // В імітаційному прототипі повертаємо завжди false (плагіату не виявлено)
        return false;
    }
}