# Клас для представлення видання
from py_src.material import Material


class Publication:
    """
    Клас для представлення видання (журналу або газети).
    Реалізує агрегацію - видання містить матеріали.
    """
    
    def __init__(self, publication_name: str) -> None:
        """
        Ініціалізує видання.
        
        Args:
            publication_name: Назва видання
        """
        self._publication_name = publication_name
        self._materials = []  # Агрегація: видання містить матеріали
    
    @property
    def publication_name(self) -> str:
        """Повертає назву видання."""
        return self._publication_name
    
    @property
    def materials(self) -> list:
        """Повертає список матеріалів у виданні."""
        return self._materials
    
    def add_material(self, material: Material) -> None:
        """
        Додає матеріал до видання.
        
        Args:
            material: Матеріал для додавання
        """
        if material not in self._materials:
            self._materials.append(material)
            print(f"[ВИДАННЯ] Матеріал '{material.title}' додано до видання '{self._publication_name}'")
    
    def remove_material(self, material: Material) -> None:
        """
        Видаляє матеріал з видання.
        
        Args:
            material: Матеріал для видалення
        """
        if material in self._materials:
            self._materials.remove(material)
            print(f"[ВИДАННЯ] Матеріал '{material.title}' видалено з видання '{self._publication_name}'")
    
    def get_info(self) -> str:
        """
        Повертає інформацію про видання.
        
        Returns:
            Рядок з деталями видання
        """
        materials_count = len(self._materials)
        materials_list = ", ".join([m.title for m in self._materials]) if self._materials else "немає"
        return (f"Видання: '{self._publication_name}' | "
                f"Матеріалів: {materials_count} | "
                f"Матеріали: [{materials_list}]")
