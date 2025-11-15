package com.cms;
/**
 * Клас, що представляє матеріал
 */
public class Material {
    private String nazva;
    private String status;

    /**
     * Конструктор з параметрами
     * @param nazva Назва матеріалу
     */
    public Material(String nazva) {
        this.nazva = nazva;
        this.status = "Новий";
    }

    /**
     * Метод для оновлення статусу матеріалу
     * @param novyiStatus Новий статус
     */
    public void onovytyStatus(String novyiStatus) {
        this.status = novyiStatus;
        System.out.println("Статус матеріалу '" + nazva + "' змінено на: " + status);
    }

    // Геттери і сеттери
    public String getNazva() {
        return nazva;
    }

    public void setNazva(String nazva) {
        this.nazva = nazva;
    }

    public String getStatus() {
        return status;
    }
}