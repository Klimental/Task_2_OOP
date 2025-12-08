stateDiagram-v2
    direction LR

    [*] --> Submitted: Матеріал створено

    Submitted --> Editing: Редактор вносить правки

    Editing --> CheckPlagiarism: Потрібна перевірка плагіату

    CheckPlagiarism --> CheckRisks: Плагіату не виявлено

    CheckRisks --> Approved: Юрист схвалив матеріал

    Approved --> Published: Редактор публікує матеріал

    Published --> VersionManagement: Створення версій

    VersionManagement --> InPublication: Додавання до видання

    InPublication --> [*]: Матеріал у виданні

    note right of Submitted
        Статус: "submitted"
        Journalist.submit_proposal()
    end note

    note right of Editing
        Статус: "editing"
        Editor.make_edits()
    end note

    note right of CheckPlagiarism
        PlagiarismCheckSystem.check_plagiarism()
        Повертає: True/False
    end note

    note right of CheckRisks
        Статус: залежить від результату
        Lawyer.check_risks()
        Повертає: True/False
    end note

    note right of Approved
        Статус: "approved"
        Editor.approve_publication()
    end note

    note right of Published
        Статус: "published"
        Editor.publish_material()
    end note

    note right of VersionManagement
        Version.__init__()
        Material.add_version()
    end note

    note right of InPublication
        Publication.add_material()
    end note
    