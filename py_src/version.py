# Клас для представлення версії матеріалу
from datetime import datetime


class Version:
    """
    Клас для представлення версії матеріалу.
    Реалізує композицію - матеріал складається з версій.
    """
    
    def __init__(self, version_number: int) -> None:
        """
        Ініціалізує версію матеріалу.
        
        Args:
            version_number: Номер версії
        """
        self._version_number = version_number
        self._created_at = datetime.now()
        self._content = f"Content of version {version_number}"
    
    @property
    def version_number(self) -> int:
        """Повертає номер версії."""
        return self._version_number
    
    @property
    def created_at(self) -> datetime:
        """Повертає дату створення версії."""
        return self._created_at
    
    @property
    def content(self) -> str:
        """Повертає вміст версії."""
        return self._content
    
    def get_info(self) -> str:
        """
        Повертає інформацію про версію.
        
        Returns:
            Рядок з деталями версії
        """
        return (f"Версія #{self._version_number} | "
                f"Створено: {self._created_at.strftime('%Y-%m-%d %H:%M:%S')}")
