# Архітектура Python-версії редакційної видавничої системи

## Огляд

Цей документ описує архітектуру Python-реалізації редакційної видавничої системи.

## Структура класів

### Інтерфейси

#### `IPublicationPlan` (publication_plan.py)
- **Мета:** Визначає契約 для об'єктів, які планують публікацію
- **Методи:**
  - `plan_publication(material_title: str) -> None`: Планує публікацію матеріалу

### Абстрактні класи

#### `PublicationTeamMember` (team_member.py)
- **Мета:** Базовий клас для всіх учасників редакції
- **Атрибути:**
  - `_name: str`: Імя учасника
  - `_member_id: int`: Унікальний ідентифікатор
- **Методи:**
  - `get_info() -> str`: Повертає інформацію про учасника (абстрактний метод)
  - `action() -> None`: Фінальний метод, не може бути перевизначений

### Конкретні класи

#### `Journalist` (journalist.py)
- **Наслідує:** PublicationTeamMember, реалізує IPublicationPlan
- **Додаткові атрибути:**
  - `_specialization: str`: Спеціалізація журналіста
- **Методи:**
  - `submit_proposal(topic: str, description: str) -> Material`: Подає пропозицію матеріалу
  - `plan_publication(material_title: str)`: Планує публікацію

#### `Editor` (editor.py)
- **Наслідує:** PublicationTeamMember, реалізує IPublicationPlan
- **Додаткові атрибути:**
  - `_level: str`: Рівень редактора (senior, middle, junior)
- **Методи:**
  - `make_edits(material: Material)`: Вносить правки
  - `approve_publication(material: Material)`: Погоджує публікацію
  - `publish_material(material: Material, scheduled_date: str)`: Публікує матеріал
  - `plan_publication(material_title: str)`: Планує публікацію

#### `Lawyer` (lawyer.py)
- **Наслідує:** PublicationTeamMember, реалізує IPublicationPlan
- **Додаткові атрибути:**
  - `_field: str`: Сфера спеціалізації юриста
- **Методи:**
  - `check_risks(material: Material) -> bool`: Перевіряє матеріал на юридичні ризики
  - `provide_conclusion(material: Material, conclusion: str)`: Надає висновок
  - `plan_publication(material_title: str)`: Планує публікацію

### Допоміжні класи

#### `Material` (material.py)
- **Мета:** Представляє матеріал в системі
- **Атрибути:**
  - `_title: str`: Назва матеріалу
  - `_author: str`: Автор матеріалу
  - `_status: str`: Статус матеріалу (submitted, editing, approved, published)
  - `_created_at: datetime`: Дата створення
  - `_versions: list`: Список версій матеріалу
- **Методи:**
  - `update_status(new_status: str)`: Оновлює статус матеріалу
  - `add_version(version: Version)`: Додає версію матеріалу
  - `get_info() -> str`: Повертає інформацію про матеріал

#### `Version` (version.py)
- **Мета:** Представляє версію матеріалу
- **Атрибути:**
  - `_version_number: int`: Номер версії
  - `_created_at: datetime`: Дата створення версії
  - `_content: str`: Вміст версії
- **Методи:**
  - `get_info() -> str`: Повертає інформацію про версію

#### `Publication` (publication.py)
- **Мета:** Представляє видання (журнал/газету)
- **Атрибути:**
  - `_publication_name: str`: Назва видання
  - `_materials: list`: Список матеріалів у виданні (агрегація)
- **Методи:**
  - `add_material(material: Material)`: Додає матеріал до видання
  - `remove_material(material: Material)`: Видаляє матеріал з видання
  - `get_info() -> str`: Повертає інформацію про видання

#### `PlagiarismCheckSystem` (plagiarism_system.py)
- **Мета:** Система перевірки плагіату
- **Атрибути:**
  - `_checked_materials: list`: Список перевірених матеріалів
- **Методи:**
  - `check_plagiarism(material: Material) -> bool`: Перевіряє матеріал на плагіат
  - `get_report() -> str`: Повертає звіт про всі перевірки

## Типи зв'язків між класами

1. **Наслідування (Inheritance):**
   - Journalist, Editor, Lawyer ← PublicationTeamMember

2. **Реалізація інтерфейсу (Interface Implementation):**
   - Journalist, Editor, Lawyer → IPublicationPlan

3. **Залежність (Dependency):**
   - Material залежить від PlagiarismCheckSystem для перевірки плагіату

4. **Агрегація (Aggregation):**
   - Publication містить Materials (слабкий зв'язок, можемо видалити матеріал)

5. **Композиція (Composition):**
   - Material містить Versions (сильний зв'язок, версія існує для матеріалу)

## Потік роботи

```
Журналіст подає пропозицію матеріалу
    ↓
Система перевіряє на плагіат (PlagiarismCheckSystem)
    ↓
Редактор вносить правки (Editor.make_edits)
    ↓
Юрист перевіряє ризики (Lawyer.check_risks)
    ↓
Редактор погоджує випуск (Editor.approve_publication)
    ↓
Матеріал отримує версії (Material.add_version)
    ↓
Редактор публікує матеріал (Editor.publish_material)
    ↓
Матеріал додається до видання (Publication.add_material)
    ↓
Учасники планують публікацію (plan_publication)
```

## Запуск демонстрації

```bash
python3 main.py
```

Демонстраційна програма показує весь цикл роботи системи з детальними консольними повідомленнями.

## Використані принципи ООП

1. **Інкапсуляція:** Приватні атрибути (з `_`) та публічні властивості
2. **Наслідування:** Класи журналіста, редактора та юриста наслідують базовий клас
3. **Поліморфізм:** Кожен клас реалізує свою версію абстрактних методів
4. **Абстракція:** Абстрактний клас та інтерфейс визначають контракт
5. **Композиція/Агрегація:** Складні об'єкти складаються з простіших
