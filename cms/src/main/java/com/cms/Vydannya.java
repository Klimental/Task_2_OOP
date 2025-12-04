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

    // Залежність від сервісу збереження матеріалів (НЕ final!)
    private MaterialService materialService;

    // === Конструктор із DI — закоментований згідно з пунктом 3.1 ===
    /*
    @Inject
    public Vydannya(MaterialService materialService) {
        this.materialService = materialService;
        this.materialy = new ArrayList<>();
    }
    */

    // === Звичайний конструктор без DI ===
    public Vydannya() {
        this.materialy = new ArrayList<>();
    }

    // === 3.2 Setter Injection ===
    @Inject
    public void setMaterialService(MaterialService materialService) {
        this.materialService = materialService;
    }

    /**
     * Метод для додавання матеріалу до видання.
     */
    public void dodatyMaterial(Material material) {
        materialy.add(material);

        System.out.println("До видання '" + nazva +
                "' додано матеріал: " + material.getNazva());

        // Збереження матеріалу у БД через setter-injected залежність
        if (materialService != null) {
            materialService.saveMaterial(material);
        }
    }

    /**
     * Отримує список всіх матеріалів з бази даних.
     *
     * @return список матеріалів
     */
    public List<Material> getAllMaterials() {
        if (materialService != null) {
            return materialService.getAllMaterials();
        }
        return new ArrayList<>();
    }

    // Геттери і сеттери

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
