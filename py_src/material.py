# Клас для представлення матеріалу
from datetime import datetime


class Material:
    """
    Клас для представлення матеріалу в редакційній системі.
    """
    
    def __init__(self, title: str, author: str) -> None:
        """
        Ініціалізує матеріал.
        
        Args:
            title: Назва матеріалу
            author: Автор матеріалу
        """
        self._title = title
        self._author = author
        self._status = "submitted"  # Початковий статус
        self._created_at = datetime.now()
        self._versions = []
    
    @property
    def title(self) -> str:
        """Повертає назву матеріалу."""
        return self._title
    
    @property
    def author(self) -> str:
        """Повертає автора матеріалу."""
        return self._author
    
    @property
    def status(self) -> str:
        """Повертає статус матеріалу."""
        return self._status
    
    @property
    def created_at(self) -> datetime:
        """Повертає дату створення матеріалу."""
        return self._created_at
    
    @property
    def versions(self) -> list:
        """Повертає список версій матеріалу."""
        return self._versions
    
    def update_status(self, new_status: str) -> None:
        """
        Оновлює статус матеріалу.
        
        Args:
            new_status: Новий статус матеріалу
        """
        self._status = new_status
    
    def add_version(self, version) -> None:
        """
        Додає нову версію матеріалу.
        
        Args:
            version: Об'єкт Version
        """
        self._versions.append(version)
    
    def get_info(self) -> str:
        """
        Повертає детальну інформацію про матеріал.
        
        Returns:
            Рядок з інформацією про матеріал
        """
        return (f"Матеріал: '{self._title}' | "
                f"Автор: {self._author} | "
                f"Статус: {self._status} | "
                f"Версій: {len(self._versions)}")
