# Імітаційний прототип редакційної системи

Цей проєкт є імітаційним прототипом редакційної системи, розробленим з використанням архітектурного шаблону **Модель-Вигляд-Контролер (MVC)**, Dependency Injection через Google Guice та збереженням даних у SQLite.

## Архітектура MVC

Програма реалізує класичну архітектуру MVC для відображення матеріалів видання через веб-інтерфейс:

### Модель (Model)
- **Material** — сутність матеріалу з атрибутами (назва, статус)
- **Vydannya** — видання, яке містить колекцію матеріалів
- **MaterialService** — сервіс доступу до даних (Data Access Layer), взаємодія з SQLite

### Контролер (Controller)
- **MaterialController** — обробляє запити від вигляду та звертається до моделі для отримання даних

### Вигляд (View)
- **MaterialWebView** — REST API контролер, обслуговує HTTP запити на `/api/materials`
- **WebServer** (абстрактний) — абстракція для веб-сервера
- **JavalinWebServer** — реалізація вебсервера на базі Javalin та Jetty
- HTML/CSS/JavaScript — веб-інтерфейс для відображення матеріалів

## Структура проєкту

```
cms/
├── docs/
│   ├── mvc.class.puml          — UML-діаграма архітектури MVC
│   ├── class.puml              — UML-діаграма основних класів
│   ├── sequence.puml           — діаграма послідовності
│   └── usecase.puml            — діаграма вживання
├── src/main/java/com/cms/
│   ├── Material.java           — модель матеріалу
│   ├── Vydannya.java           — модель видання
│   ├── MaterialService.java    — сервіс доступу до БД
│   ├── MaterialController.java — контролер
│   ├── MaterialWebView.java    — вигляд (REST API)
│   ├── MaterialModule.java     — модуль Google Guice
│   ├── Main.java               — точка входу програми
│   ├── webserver/
│   │   ├── WebServer.java      — абстракція сервера
│   │   ├── JavalinWebServer.java — реалізація на Javalin
│   │   ├── HttpContext.java    — контекст HTTP запиту
│   │   └── JavalinHttpContext.java
│   ├── IPlanPublikacii.java    — інтерфейс планування
│   ├── UchasnykRedakcii.java   — учасник редакції
│   ├── Zhurnalist.java         — журналіст
│   ├── Redaktor.java           — редактор
│   ├── Yuryst.java             — юрист
│   └── SystemaPerevirkePlagiatu.java
└── src/main/resources/
    ├── index.html              — веб-сторінка
    ├── script.js               — JavaScript для вибірки даних
    └── style.css               — CSS стилі
```

## Компіляція та запуск через Maven

### 1. Збірка проєкту
```bash
cd cms
mvn clean install
```

### 2. Запуск програми з REST сервером
```bash
mvn exec:java -Dexec.mainClass="com.cms.Main"
```

Сервер запуститься на `http://localhost:8080` з такими endpoints:
- `GET /api/materials` — отримати список матеріалів у JSON форматі

### 3. Відкриття веб-інтерфейсу
1. Встановіть розширення **Live Server** у VS Code
2. Клацніть правою кнопкою на `src/main/resources/index.html`
3. Виберіть **"Open with Live Server"**

## Робота з SQLite

База даних створюється автоматично:
```
cms/materials.db
```

Таблиця:
```sql
CREATE TABLE IF NOT EXISTS materials (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  nazva TEXT NOT NULL,
  status TEXT NOT NULL
)
```

## Залежності проєкту

- **Google Guice** — Dependency Injection
- **Javalin** — веб-фреймворк
- **Jetty** — сервер додатків
- **SQLite JDBC** — драйвер для БД

## REST API

### GET /api/materials
Отримати список всіх матеріалів

**Приклад відповіді:**
```json
[
  {
    "nazva": "Розвиток міського транспорту",
    "status": "Опубліковано"
  },
  {
    "nazva": "Розвиток міського транспорту",
    "status": "Опубліковано"
  }
]
```

## Опис процесу роботи програми

1. Журналіст подає пропозицію теми
2. Редактор вносить правки до матеріалу
3. Система перевіряє матеріал на плагіат
4. Юрист перевіряє ризики
5. Редактор погоджує публікацію
6. Планування публікації
7. Публікація матеріалу
8. Автоматичне збереження в SQLite базі даних

## Очікуваний результат

При запуску програми:
1. Демонстраційно виконується редакційний процес
2. REST сервер запускається на порту 8080
3. Матеріали доступні через HTTP API
4. Вебсторінка відображає матеріали із бази даних

```
──────────────────────────────────────────────
CMS Web Server запущено!

REST API: http://localhost:8080

Відкрийте src/main/resources/index.html
за допомогою Live Server (VS Code extension)

Endpoint:
   GET  /api/materials - перегляд матеріалів
──────────────────────────────────────────────
```
