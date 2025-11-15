package com.cms;
/**
 * Клас, що представляє журналіста
 */
public class Zhurnalist extends UchasnykRedakcii implements IPlanPublikacii {
    private String specializaciya;

    /**
     * Конструктор з параметрами
     * @param imya Ім'я журналіста
     * @param id Ідентифікатор журналіста
     * @param specializaciya Спеціалізація журналіста
     */
    public Zhurnalist(String imya, int id, String specializaciya) {
        super(imya, id);
        this.specializaciya = specializaciya;
    }

    /**
     * Метод для подання пропозиції теми
     * @param tema Тема матеріалу
     * @return Створений матеріал
     */
    public Material podatyPropozyciyu(String tema) {
        System.out.println("Журналіст " + getImya() + " подає пропозицію теми: " + tema);
        return new Material(tema);
    }

    @Override
    public void planuvatyPublikaciyu() {
        System.out.println("Журналіст " + getImya() + " планує публікацію");
    }

    // Геттери і сеттери
    public String getSpecializaciya() {
        return specializaciya;
    }

    public void setSpecializaciya(String specializaciya) {
        this.specializaciya = specializaciya;
    }
}