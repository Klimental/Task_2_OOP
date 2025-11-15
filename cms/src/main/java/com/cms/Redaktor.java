package com.cms;
import java.util.Date;

/**
 * Клас, що представляє редактора
 */
public class Redaktor extends UchasnykRedakcii implements IPlanPublikacii {
    private String riven;

    /**
     * Конструктор з параметрами
     * @param imya Ім'я редактора
     * @param id Ідентифікатор редактора
     * @param riven Рівень редактора
     */
    public Redaktor(String imya, int id, String riven) {
        super(imya, id);
        this.riven = riven;
    }

    /**
     * Метод для внесення правок до матеріалу
     * @param material Матеріал для редагування
     */
    public void vnestyPravky(Material material) {
        System.out.println("Редактор " + getImya() + " вносить правки до матеріалу: " + material.getNazva());
    }

    /**
     * Метод для погодження випуску матеріалу
     * @param material Матеріал для погодження
     */
    public void pogodytyVypusk(Material material) {
        System.out.println("Редактор " + getImya() + " погоджує випуск матеріалу: " + material.getNazva());
    }

    /**
     * Метод для публікації матеріалу
     * @param material Матеріал для публікації
     * @param data Дата публікації
     */
    public void publikuvaty(Material material, Date data) {
        System.out.println("Редактор " + getImya() + " планує публікацію матеріалу: " + material.getNazva() + " на " + data);
        material.onovytyStatus("Опубліковано");
    }

    @Override
    public void planuvatyPublikaciyu() {
        System.out.println("Редактор " + getImya() + " планує публікацію");
    }

    // Геттери і сеттери
    public String getRiven() {
        return riven;
    }

    public void setRiven(String riven) {
        this.riven = riven;
    }
}