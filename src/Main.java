import java.util.Date;

/**
 * Головний клас для демонстрації роботи програми
 */
public class Main {
    public static void main(String[] args) {
        // Створюємо учасників редакції
        Zhurnalist zhurnalist = new Zhurnalist("Іван Петренко", 1, "Політика");
        Redaktor redaktor = new Redaktor("Марія Коваленко", 2, "Головний редактор");
        Yuryst yuryst = new Yuryst("Олег Сидоренко", 3, "Медіа право");

        // Створюємо видання
        Vydannya vydannya = new Vydannya("Наше місто");

        // Створюємо систему перевірки плагіату
        SystemaPerevirkePlagiatu systema = new SystemaPerevirkePlagiatu();

        // Симуляція робочого процесу
        System.out.println("\n=== Демонстрація робочого процесу ===\n");

        // 1. Журналіст подає пропозицію
        Material material = zhurnalist.podatyPropozyciyu("Розвиток міського транспорту");

        // 2. Редактор вносить правки
        redaktor.vnestyPravky(material);

        // 3. Перевірка на плагіат
        Boolean isPlagiat = systema.pereviryty(material);
        System.out.println("Результат перевірки на плагіат: " + 
            (isPlagiat ? "Виявлено плагіат" : "Плагіату не виявлено"));

        // 4. Юрист перевіряє ризики
        String vysnovok = yuryst.perevirytyRyzyky(material);
        System.out.println("Висновок юриста: " + vysnovok);

        // 5. Редактор погоджує випуск
        redaktor.pogodytyVypusk(material);

        // 6. Планування публікації
        zhurnalist.planuvatyPublikaciyu();
        redaktor.planuvatyPublikaciyu();
        yuryst.planuvatyPublikaciyu();

        // 7. Публікація матеріалу
        redaktor.publikuvaty(material, new Date());

        // 8. Додавання матеріалу до видання
        vydannya.dodatyMaterial(material);
    }
}