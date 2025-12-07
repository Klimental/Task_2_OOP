# Інтерфейс для планування публікацій
from abc import ABC, abstractmethod


class IPublicationPlan(ABC):
    """
    Інтерфейс для об'єктів, які планують публікацію матеріалу.
    """
    
    @abstractmethod
    def plan_publication(self, material_title: str) -> None:
        """
        Планує публікацію матеріалу.
        
        Args:
            material_title: Назва матеріалу для публікації
        """
        pass
