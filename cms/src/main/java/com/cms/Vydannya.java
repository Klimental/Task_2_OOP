package com.cms;

import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє видання.
 */
public class Vydannya {

    private String nazva;
    private List<Material> materialy;

    // Залежність від сервісу збереження матеріалів
    private final MaterialService materialService;

    /**
     * Конструктор із впровадженням залежності через Google Guice.
     *
     * @param materialService сервіс для збереження об’єктів Material у БД
     */
    @Inject
    public Vydannya(MaterialService materialService) {
        this.materialService = materialService;
        this.materialy = new ArrayList<>();
    }

    /**
     * Другий конструктор (для зручності), якщо потрібно створювати видання з назвою.
     * При використанні Guice краще використовувати тільки @Inject-конструктор.
     */
    public Vydannya(String nazva, MaterialService materialService) {
        this.nazva = nazva;
        this.materialService = materialService;
        this.materialy = new ArrayList<>();
    }

    /**
     * Метод для додавання матеріалу до видання.
     * Після додавання матеріал зберігається у базу даних.
     */
    public void dodatyMaterial(Material material) {
        materialy.add(material);

        System.out.println("До видання '" + nazva +
                "' додано матеріал: " + material.getNazva());

        // Збереження матеріалу у БД
        materialService.saveMaterial(material);
    }

    // Геттери та сеттери

    public String getNazva() {
        return nazva;
    }

    public void setNazva(String nazva) {
        this.nazva = nazva;
    }

    public List<Material> getMaterialy() {
        return materialy;
    }
}
