package com.cms;
/**
 * Абстрактний клас для представлення учасника редакції
 */
public abstract class UchasnykRedakcii {
    private String imya;
    private int id;

    /**
     * Конструктор з параметрами
     * @param imya Ім'я учасника
     * @param id Ідентифікатор учасника
     */
    public UchasnykRedakcii(String imya, int id) {
        this.imya = imya;
        this.id = id;
    }

    /**
     * Метод для отримання інформації про учасника
     * @return Рядок з інформацією
     */
    public String getInfo() {
        return String.format("ID: %d, Ім'я: %s", id, imya);
    }

    /**
     * Фінальний метод для виконання дії
     */
    public final void diya() {
        System.out.println("Виконується дія учасником: " + imya);
    }

    // Геттери і сеттери
    public String getImya() {
        return imya;
    }

    public void setImya(String imya) {
        this.imya = imya;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}