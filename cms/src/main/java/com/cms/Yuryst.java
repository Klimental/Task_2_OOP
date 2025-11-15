package com.cms;
/**
 * Клас, що представляє юриста
 */
public class Yuryst extends UchasnykRedakcii implements IPlanPublikacii {
    private String sfera;

    /**
     * Конструктор з параметрами
     * @param imya Ім'я юриста
     * @param id Ідентифікатор юриста
     * @param sfera Сфера спеціалізації юриста
     */
    public Yuryst(String imya, int id, String sfera) {
        super(imya, id);
        this.sfera = sfera;
    }

    /**
     * Метод для перевірки юридичних ризиків матеріалу
     * @param material Матеріал для перевірки
     * @return Висновок щодо ризиків
     */
    public String perevirytyRyzyky(Material material) {
        System.out.println("Юрист " + getImya() + " перевіряє ризики матеріалу: " + material.getNazva());
        return "Ризиків не виявлено";
    }

    @Override
    public void planuvatyPublikaciyu() {
        System.out.println("Юрист " + getImya() + " планує публікацію");
    }

    // Геттери і сеттери
    public String getSfera() {
        return sfera;
    }

    public void setSfera(String sfera) {
        this.sfera = sfera;
    }
}