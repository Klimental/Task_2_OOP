# Імітаційний прототип редакційної системи

Цей проєкт є імітаційним прототипом редакційної системи, розробленим відповідно до UML-діаграм, і доповнений реалізацією Dependency Injection через Google Guice та збереженням даних у SQLite.

## Структура проєкту

- /docs/ — документація проєкту (UML-діаграми та вимоги)
- /cms/src/main/java/com/cms/ — вихідний код програми
  - IPlanPublikacii.java — інтерфейс планування публікації
  - UchasnykRedakcii.java — абстрактний клас учасника редакції
  - Zhurnalist.java — клас журналіста
  - Redaktor.java — клас редактора
  - Yuryst.java — клас юриста
  - Material.java — клас матеріалу
  - Versiya.java — клас версії матеріалу
  - SystemaPerevirkePlagiatu.java — клас перевірки плагіату
  - MaterialModule.java — модуль Google Guice
  - MaterialService.java — сервіс збереження у SQLite
  - Vydannya.java — клас видання з DI
  - Main.java — головний клас

## Компіляція та запуск через Maven

### 1. Збірка проєкту
```
cd cms
mvn clean install
```

### 2. Запуск програми
```
mvn exec:java -Dexec.mainClass="com.cms.Main"
```

або:
```
java -cp target/cms-1.0-SNAPSHOT.jar com.cms.Main
```

## Робота з SQLite

База даних створюється автоматично:
```
cms/target/materials.db
```

Таблиця:
```
materials (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  nazva TEXT NOT NULL,
  status TEXT NOT NULL
)
```

## Опис процесу роботи програми
1. Журналіст подає пропозицію  
2. Редактор вносить правки  
3. Система перевіряє матеріал на плагіат  
4. Юрист перевіряє ризики  
5. Редактор погоджує публікацію  
6. Планування  
7. Публікація  
8. Автоматичне збереження в SQLite

## Очікуваний результат
```
До видання 'Наше місто' додано матеріал: ...
Матеріал успішно збережено в SQLite!
```
