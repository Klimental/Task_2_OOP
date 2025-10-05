import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє видання
 */
public class Vydannya {
    private String nazva;
    private List<Material> materialy;

    /**
     * Конструктор з параметрами
     * @param nazva Назва видання
     */
    public Vydannya(String nazva) {
        this.nazva = nazva;
        this.materialy = new ArrayList<>();
    }

    /**
     * Метод для додавання матеріалу до видання
     * @param material Матеріал для додавання
     */
    public void dodatyMaterial(Material material) {
        materialy.add(material);
        System.out.println("До видання '" + nazva + "' додано матеріал: " + material.getNazva());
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