#!/usr/bin/env python3
"""
Головна програма для демонстрації редакційної видавничої системи.
Система демонструє взаємодію журналістів, редакторів та юристів у процесі публікації матеріалів.

Відповідає UML-діаграмам та вимогам проєкту.
"""

from py_src.journalist import Journalist
from py_src.editor import Editor
from py_src.lawyer import Lawyer
from py_src.material import Material
from py_src.version import Version
from py_src.publication import Publication
from py_src.plagiarism_system import PlagiarismCheckSystem


def print_section(title: str) -> None:
    """
    Виводить розділ з красивим форматуванням.
    
    Args:
        title: Назва розділу
    """
    print("\n" + "=" * 70)
    print(f"  {title}")
    print("=" * 70 + "\n")


def main() -> None:
    """Головна функція для демонстрації системи."""
    
    print_section("РЕДАКЦІЙНА ВИДАВНИЧА СИСТЕМА")
    
    # ============================================
    # 1. СТВОРЕННЯ УЧАСНИКІВ РЕДАКЦІЇ
    # ============================================
    print_section("1. ІНІЦІАЛІЗАЦІЯ КОМАНДИ РЕДАКЦІЇ")
    
    # Створюємо журналістів
    journalist1 = Journalist("Іван Петренко", 101, "Політика та суспільство")
    journalist2 = Journalist("Марія Сидоренко", 102, "Технологія та інновації")
    
    # Створюємо редакторів
    editor1 = Editor("Олег Бобровський", 201, "senior")
    editor2 = Editor("Анна Мазепа", 202, "middle")
    
    # Створюємо юристів
    lawyer1 = Lawyer("Дмитро Коваленко", 301, "Медійне право")
    lawyer2 = Lawyer("Софія Гордієнко", 302, "Захист авторських прав")
    
    # Виводимо інформацію про команду
    print("\n📋 ІНФОРМАЦІЯ ПРО КОМАНДУ:")
    print(f"  • {journalist1.get_info()}")
    print(f"  • {journalist2.get_info()}")
    print(f"  • {editor1.get_info()}")
    print(f"  • {editor2.get_info()}")
    print(f"  • {lawyer1.get_info()}")
    print(f"  • {lawyer2.get_info()}")
    
    # Демонструємо фінальний метод action() для кожного
    print("\n🔔 ОГОЛОШЕННЯ ПРО ПОЧАТОК РОБОТИ:")
    journalist1.action()
    editor1.action()
    lawyer1.action()
    
    # ============================================
    # 2. СТВОРЕННЯ МАТЕРІАЛІВ
    # ============================================
    print_section("2. РЕДАКЦІЙНИЙ ПРОЦЕС")
    
    # Журналіст подає пропозицію матеріалу
    material1 = journalist1.submit_proposal(
        "Вибори-2025: Аналіз результатів",
        "Детальний аналіз результатів виборів та їх впливу на політичну ситуацію"
    )
    
    material2 = journalist2.submit_proposal(
        "Штучний інтелект у медицині",
        "Дослідження ролі AI у розвитку медичних технологій"
    )
    
    # ============================================
    # 3. СИСТЕМА ПЕРЕВІРКИ ПЛАГІАТУ
    # ============================================
    print_section("3. ПЕРЕВІРКА ПЛАГІАТУ")
    
    plagiarism_system = PlagiarismCheckSystem()
    
    print(f"\n📝 Перевіряємо матеріали на плагіат:")
    plagiarism_system.check_plagiarism(material1)
    plagiarism_system.check_plagiarism(material2)
    
    # ============================================
    # 4. РЕДАГУВАННЯ МАТЕРІАЛІВ
    # ============================================
    print_section("4. РЕДАГУВАННЯ МАТЕРІАЛІВ")
    
    editor1.make_edits(material1)
    editor2.make_edits(material2)
    
    # ============================================
    # 5. ЮРИДИЧНА ПЕРЕВІРКА
    # ============================================
    print_section("5. ЮРИДИЧНА ПЕРЕВІРКА МАТЕРІАЛІВ")
    
    print(f"\n⚖️  Юридична перевірка матеріалів:")
    is_legal_material1 = lawyer1.check_risks(material1)
    is_legal_material2 = lawyer2.check_risks(material2)
    
    if is_legal_material1:
        lawyer1.provide_conclusion(
            material1,
            "Матеріал відповідає всім юридичним вимогам. Рекомендується до публікації."
        )
    
    if is_legal_material2:
        lawyer2.provide_conclusion(
            material2,
            "Матеріал містить об'єктивну інформацію. Юридичних проблем не виявлено."
        )
    
    # ============================================
    # 6. ЗАТВЕРДЖЕННЯ ПУБЛІКАЦІЇ
    # ============================================
    print_section("6. ЗАТВЕРДЖЕННЯ ПУБЛІКАЦІЇ")
    
    editor1.approve_publication(material1)
    editor2.approve_publication(material2)
    
    # ============================================
    # 7. ВІДНОВЛЕННЯ ВЕРСІЙ
    # ============================================
    print_section("7. УПРАВЛІННЯ ВЕРСІЯМИ МАТЕРІАЛІВ")
    
    # Додаємо версії до матеріалів
    version1_m1 = Version(1)
    version2_m1 = Version(2)
    version1_m2 = Version(1)
    
    material1.add_version(version1_m1)
    material1.add_version(version2_m1)
    material2.add_version(version1_m2)
    
    print(f"\n📚 Інформація про версії:")
    print(f"  Матеріал '{material1.title}':")
    for v in material1.versions:
        print(f"    • {v.get_info()}")
    
    print(f"  Матеріал '{material2.title}':")
    for v in material2.versions:
        print(f"    • {v.get_info()}")
    
    # ============================================
    # 8. ПУБЛІКАЦІЯ МАТЕРІАЛІВ
    # ============================================
    print_section("8. ПУБЛІКАЦІЯ МАТЕРІАЛІВ")
    
    editor1.publish_material(material1, "2025-12-15 10:00")
    editor2.publish_material(material2, "2025-12-16 14:30")
    
    # ============================================
    # 9. УПРАВЛІННЯ ВИДАННЯМИ
    # ============================================
    print_section("9. УПРАВЛІННЯ ВИДАННЯМИ")
    
    # Створюємо видання
    publication = Publication("Український Тижневик")
    
    # Додаємо матеріали до видання
    publication.add_material(material1)
    publication.add_material(material2)
    
    print(f"\n📰 {publication.get_info()}")
    
    # ============================================
    # 10. ПЛАНУВАННЯ ПУБЛІКАЦІЙ
    # ============================================
    print_section("10. ПЛАНУВАННЯ ПУБЛІКАЦІЙ")
    
    print(f"\n📅 Планування публікацій:")
    journalist1.plan_publication(material1.title)
    editor1.plan_publication(material1.title)
    lawyer1.plan_publication(material1.title)
    
    # ============================================
    # 11. ЗВІТИ ТА СТАТИСТИКА
    # ============================================
    print_section("11. ЗВІТИ ТА СТАТИСТИКА")
    
    print(f"\n📊 Інформація про матеріали:")
    print(f"  • {material1.get_info()}")
    print(f"  • {material2.get_info()}")
    
    print(f"\n{plagiarism_system.get_report()}")
    
    # ============================================
    # ЗАВЕРШЕННЯ
    # ============================================
    print_section("РЕДАКЦІЙНИЙ ПРОЦЕС ЗАВЕРШЕНИЙ ✓")
    
    print(f"Всього обробленo матеріалів: 2")
    print(f"Матеріалів опубліковано: 2")
    print(f"Юридичних ризиків: 0")
    print(f"Плагіату виявлено: 0")
    print("\nДякуємо за використання редакційної видавничої системи!\n")


if __name__ == "__main__":
    main()
