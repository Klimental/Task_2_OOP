# Клас Редактора
from py_src.team_member import PublicationTeamMember
from py_src.publication_plan import IPublicationPlan
from py_src.material import Material


class Editor(PublicationTeamMember, IPublicationPlan):
    """
    Клас редактора, який редагує та затверджує матеріали.
    Реалізує інтерфейс IPublicationPlan.
    """
    
    def __init__(self, name: str, member_id: int, level: str) -> None:
        """
        Ініціалізує редактора.
        
        Args:
            name: Імя редактора
            member_id: Унікальний ідентифікатор
            level: Рівень редактора (senior, middle, junior)
        """
        super().__init__(name, member_id)
        self._level = level
    
    @property
    def level(self) -> str:
        """Повертає рівень редактора."""
        return self._level
    
    def get_info(self) -> str:
        """
        Повертає інформацію про редактора.
        
        Returns:
            Рядок з деталями редактора
        """
        return (f"Редактор: {self._name} (ID: {self._member_id}), "
                f"Рівень: {self._level}")
    
    def make_edits(self, material: Material) -> None:
        """
        Редактор вносить правки у матеріал.
        
        Args:
            material: Матеріал для редагування
        """
        print(f"[РЕДАКТОР] {self._name} вносить правки у матеріал: '{material.title}'")
        print(f"           Статус змінено: {material.status} → editing")
        material.update_status("editing")
    
    def approve_publication(self, material: Material) -> None:
        """
        Редактор погоджує випуск матеріалу.
        
        Args:
            material: Матеріал для затвердження
        """
        print(f"[РЕДАКТОР] {self._name} погоджує випуск: '{material.title}'")
        print(f"           Статус змінено: {material.status} → approved")
        material.update_status("approved")
    
    def publish_material(self, material: Material, scheduled_date: str) -> None:
        """
        Редактор публікує матеріал з відкладеним часом.
        
        Args:
            material: Матеріал для публікації
            scheduled_date: Дата запланованої публікації
        """
        print(f"[РЕДАКТОР] {self._name} публікує матеріал: '{material.title}'")
        print(f"           Запланована дата: {scheduled_date}")
        print(f"           Статус змінено: {material.status} → published")
        material.update_status("published")
    
    def plan_publication(self, material_title: str) -> None:
        """
        Редактор планує публікацію матеріалу.
        Реалізація методу з інтерфейсу IPublicationPlan.
        
        Args:
            material_title: Назва матеріалу для публікації
        """
        print(f"[РЕДАКТОР] {self._name} планує публікацію матеріалу: '{material_title}'")
