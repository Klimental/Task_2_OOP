# Клас Юриста
from py_src.team_member import PublicationTeamMember
from py_src.publication_plan import IPublicationPlan
from py_src.material import Material


class Lawyer(PublicationTeamMember, IPublicationPlan):
    """
    Клас юриста, який перевіряє ризики в матеріалах.
    Реалізує інтерфейс IPublicationPlan.
    """
    
    def __init__(self, name: str, member_id: int, field: str) -> None:
        """
        Ініціалізує юриста.
        
        Args:
            name: Імя юриста
            member_id: Унікальний ідентифікатор
            field: Сфера спеціалізації юриста
        """
        super().__init__(name, member_id)
        self._field = field
    
    @property
    def field(self) -> str:
        """Повертає сферу спеціалізації юриста."""
        return self._field
    
    def get_info(self) -> str:
        """
        Повертає інформацію про юриста.
        
        Returns:
            Рядок з деталями юриста
        """
        return (f"Юрист: {self._name} (ID: {self._member_id}), "
                f"Сфера: {self._field}")
    
    def check_risks(self, material: Material) -> bool:
        """
        Юрист перевіряє матеріал на юридичні ризики.
        
        Args:
            material: Матеріал для перевірки
            
        Returns:
            True, якщо матеріал схвалено, False - якщо есть ризики
        """
        print(f"[ЮРИСТ] {self._name} перевіряє матеріал: '{material.title}'")
        print(f"         Сфера спеціалізації: {self._field}")
        
        # Імітація перевірки ризиків (у простій версії - завжди схвалено)
        has_risks = "legal" in material.title.lower() or "contract" in material.title.lower()
        
        if has_risks:
            print(f"         ⚠️  ВИЯВЛЕНІ ЮРИДИЧНІ РИЗИКИ!")
            return False
        else:
            print(f"         ✓ Матеріал схвалено - ризиків не виявлено")
            return True
    
    def provide_conclusion(self, material: Material, conclusion: str) -> None:
        """
        Юрист надає висновок щодо матеріалу.
        
        Args:
            material: Матеріал, щодо якого надається висновок
            conclusion: Висновок юриста
        """
        print(f"[ЮРИСТ] {self._name} надає висновок по '{material.title}':")
        print(f"         {conclusion}")
    
    def plan_publication(self, material_title: str) -> None:
        """
        Юрист планує публікацію матеріалу.
        Реалізація методу з інтерфейсу IPublicationPlan.
        
        Args:
            material_title: Назва матеріалу для публікації
        """
        print(f"[ЮРИСТ] {self._name} планує публікацію матеріалу: '{material_title}'")
