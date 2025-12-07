# Клас Журналіста
from py_src.team_member import PublicationTeamMember
from py_src.publication_plan import IPublicationPlan
from py_src.material import Material


class Journalist(PublicationTeamMember, IPublicationPlan):
    """
    Клас журналіста, який пропонує теми матеріалів.
    Реалізує інтерфейс IPublicationPlan.
    """
    
    def __init__(self, name: str, member_id: int, specialization: str) -> None:
        """
        Ініціалізує журналіста.
        
        Args:
            name: Імя журналіста
            member_id: Унікальний ідентифікатор
            specialization: Спеціалізація журналіста
        """
        super().__init__(name, member_id)
        self._specialization = specialization
    
    @property
    def specialization(self) -> str:
        """Повертає спеціалізацію журналіста."""
        return self._specialization
    
    def get_info(self) -> str:
        """
        Повертає інформацію про журналіста.
        
        Returns:
            Рядок з деталями журналіста
        """
        return (f"Журналіст: {self._name} (ID: {self._member_id}), "
                f"Спеціалізація: {self._specialization}")
    
    def submit_proposal(self, topic: str, description: str) -> Material:
        """
        Журналіст подає пропозицію теми матеріалу.
        
        Args:
            topic: Назва теми
            description: Опис пропозиції
            
        Returns:
            Об'єкт Material для подальшої обробки
        """
        print(f"[ЖУРНАЛІСТ] {self._name} подає пропозицію: '{topic}'")
        print(f"            Опис: {description}")
        material = Material(topic, self._name)
        return material
    
    def plan_publication(self, material_title: str) -> None:
        """
        Журналіст планує публікацію свого матеріалу.
        Реалізація методу з інтерфейсу IPublicationPlan.
        
        Args:
            material_title: Назва матеріалу для публікації
        """
        print(f"[ЖУРНАЛІСТ] {self._name} планує публікацію матеріалу: '{material_title}'")
