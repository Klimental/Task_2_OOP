# Абстрактний клас для всіх учасників редакції
from abc import ABC, abstractmethod


class PublicationTeamMember(ABC):
    """
    Абстрактний клас для всіх учасників редакційного процесу.
    Визначає базову структуру та обов'язкові методи.
    """
    
    def __init__(self, name: str, member_id: int) -> None:
        """
        Ініціалізує учасника редакції.
        
        Args:
            name: Імя учасника редакції
            member_id: Унікальний ідентифікатор учасника
        """
        self._name = name
        self._member_id = member_id
    
    @property
    def name(self) -> str:
        """Повертає імя учасника редакції."""
        return self._name
    
    @property
    def member_id(self) -> int:
        """Повертає ID учасника редакції."""
        return self._member_id
    
    @abstractmethod
    def get_info(self) -> str:
        """
        Повертає інформацію про учасника редакції.
        
        Returns:
            Рядок з інформацією про учасника
        """
        pass
    
    def action(self) -> None:
        """
        Фінальний метод для виконання базової дії учасника.
        Цей метод не може бути перевизначений в підклассах.
        """
        print(f"[{self.__class__.__name__}] {self._name} (ID: {self._member_id}) приступає до роботи")
