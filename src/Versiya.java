import java.util.Date;

/**
 * Клас, що представляє версію матеріалу
 */
public class Versiya {
    private int nomer;
    private Date data;

    /**
     * Конструктор з параметрами
     * @param nomer Номер версії
     * @param data Дата створення версії
     */
    public Versiya(int nomer, Date data) {
        this.nomer = nomer;
        this.data = data;
    }

    // Геттери і сеттери
    public int getNomer() {
        return nomer;
    }

    public void setNomer(int nomer) {
        this.nomer = nomer;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }
}