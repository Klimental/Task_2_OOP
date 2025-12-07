classDiagram
    %% Інтерфейс
    class IPublicationPlan {
        <<interface>>
        +plan_publication(material_title: str)*
    }

    %% Абстрактний клас
    class PublicationTeamMember {
        <<abstract>>
        #_name: str
        #_member_id: int
        +__init__(name: str, member_id: int)
        +name: str
        +member_id: int
        +get_info()* str
        +action(): void
    }

    %% Конкретні класи учасників
    class Journalist {
        -_specialization: str
        +__init__(name: str, member_id: int, specialization: str)
        +specialization: str
        +get_info(): str
        +submit_proposal(topic: str, description: str): Material
        +plan_publication(material_title: str): void
    }

    class Editor {
        -_level: str
        +__init__(name: str, member_id: int, level: str)
        +level: str
        +get_info(): str
        +make_edits(material: Material): void
        +approve_publication(material: Material): void
        +publish_material(material: Material, scheduled_date: str): void
        +plan_publication(material_title: str): void
    }

    class Lawyer {
        -_field: str
        +__init__(name: str, member_id: int, field: str)
        +field: str
        +get_info(): str
        +check_risks(material: Material): bool
        +provide_conclusion(material: Material, conclusion: str): void
        +plan_publication(material_title: str): void
    }

    %% Класи сутностей
    class Material {
        -_title: str
        -_author: str
        -_status: str
        -_created_at: datetime
        -_versions: list
        +__init__(title: str, author: str)
        +title: str
        +author: str
        +status: str
        +created_at: datetime
        +versions: list
        +update_status(new_status: str): void
        +add_version(version: Version): void
        +get_info(): str
    }

    class Version {
        -_version_number: int
        -_created_at: datetime
        -_content: str
        +__init__(version_number: int)
        +version_number: int
        +created_at: datetime
        +content: str
        +get_info(): str
    }

    class Publication {
        -_publication_name: str
        -_materials: list
        +__init__(publication_name: str)
        +publication_name: str
        +materials: list
        +add_material(material: Material): void
        +remove_material(material: Material): void
        +get_info(): str
    }

    class PlagiarismCheckSystem {
        -_checked_materials: list
        +__init__()
        +checked_materials: list
        +check_plagiarism(material: Material): bool
        +get_report(): str
    }

    %% Зв'язки
    PublicationTeamMember <|-- Journalist : наслідування
    PublicationTeamMember <|-- Editor : наслідування
    PublicationTeamMember <|-- Lawyer : наслідування

    IPublicationPlan <|.. Journalist : реалізація
    IPublicationPlan <|.. Editor : реалізація
    IPublicationPlan <|.. Lawyer : реалізація

    Journalist --> Material : submit_proposal()
    Editor --> Material : make_edits()
    Editor --> Material : approve_publication()
    Editor --> Material : publish_material()
    Lawyer --> Material : check_risks()

    Publication o-- Material : агрегація
    Material *-- Version : композиція
    PlagiarismCheckSystem --> Material : check_plagiarism()
