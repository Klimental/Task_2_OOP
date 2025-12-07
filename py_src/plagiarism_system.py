# Система перевірки плагіату
from py_src.material import Material


class PlagiarismCheckSystem:
    """
    Клас системи перевірки плагіату.
    Реалізує залежність - матеріал залежить від цієї системи для перевірки.
    """
    
    def __init__(self) -> None:
        """Ініціалізує систему перевірки плагіату."""
        self._checked_materials = []
    
    @property
    def checked_materials(self) -> list:
        """Повертає список перевірених матеріалів."""
        return self._checked_materials
    
    def check_plagiarism(self, material: Material) -> bool:
        """
        Перевіряє матеріал на плагіат.
        
        Args:
            material: Матеріал для перевірки
            
        Returns:
            True, якщо матеріал оригінальний, False - якщо виявлено плагіат
        """
        print(f"[СИСТЕМА ПЕРЕВІРКИ] Перевіряю матеріал '{material.title}' на плагіат...")
        
        # Імітація перевірки плагіату (у простій версії - завжди оригінальний)
        is_plagiarism = any(word in material.title.lower() for word in ["copy", "fake", "stolen"])
        
        self._checked_materials.append({
            "material_title": material.title,
            "is_original": not is_plagiarism,
            "similarity_score": 5.2 if not is_plagiarism else 92.7  # Відсоток подібності
        })
        
        if is_plagiarism:
            print(f"                      ⚠️  ВИЯВЛЕНО ПЛАГІАТ! Подібність: 92.7%")
            return False
        else:
            print(f"                      ✓ Матеріал оригінальний (подібність: 5.2%)")
            return True
    
    def get_report(self) -> str:
        """
        Повертає звіт про всі перевірки.
        
        Returns:
            Рядок зі звітом про перевірки
        """
        if not self._checked_materials:
            return "[СИСТЕМА ПЕРЕВІРКИ] Немає перевірених матеріалів"
        
        report = "[СИСТЕМА ПЕРЕВІРКИ] Звіт про перевірки плагіату:\n"
        for check in self._checked_materials:
            status = "✓ Оригінал" if check["is_original"] else "⚠️  Плагіат"
            report += (f"  - {check['material_title']}: {status} "
                      f"(подібність: {check['similarity_score']}%)\n")
        return report
