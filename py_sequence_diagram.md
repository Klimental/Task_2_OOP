sequenceDiagram
    participant App as Application
    participant Jour as Журналіст
    participant Red as Редактор
    participant Plg as Система Плагіату
    participant Yur as Юрист
    participant Mat as Матеріал
    participant Ver as Версія
    participant Vyd as Видання

    App->>Jour: submit_proposal(topic, description)
    activate Jour
    Jour->>Mat: Material(title, author)
    activate Mat
    Mat-->>Jour: матеріал створено
    deactivate Mat
    Jour-->>App: повертає Material
    deactivate Jour

    App->>Red: make_edits(material)
    activate Red
    Red->>Mat: update_status("editing")
    activate Mat
    Mat-->>Red: статус оновлено
    deactivate Mat
    Red-->>App: завершено
    deactivate Red

    App->>Plg: check_plagiarism(material)
    activate Plg
    Plg->>Mat: title (для аналізу)
    activate Mat
    Mat-->>Plg: повертає title
    deactivate Mat
    Plg-->>App: результат (true/false)
    deactivate Plg

    App->>Yur: check_risks(material)
    activate Yur
    Yur->>Mat: title (для аналізу)
    activate Mat
    Mat-->>Yur: повертає title
    deactivate Mat
    Yur-->>App: результат (true/false)
    deactivate Yur

    App->>Red: approve_publication(material)
    activate Red
    Red->>Mat: update_status("approved")
    activate Mat
    Mat-->>Red: статус оновлено
    deactivate Mat
    Red-->>App: завершено
    deactivate Red

    App->>Jour: plan_publication(material.title)
    activate Jour
    Jour-->>App: планування завершено
    deactivate Jour

    App->>Red: plan_publication(material.title)
    activate Red
    Red-->>App: планування завершено
    deactivate Red

    App->>Yur: plan_publication(material.title)
    activate Yur
    Yur-->>App: планування завершено
    deactivate Yur

    App->>Red: publish_material(material, date)
    activate Red
    Red->>Mat: update_status("published")
    activate Mat
    Mat-->>Red: статус оновлено
    deactivate Mat
    Red-->>App: завершено
    deactivate Red

    App->>Ver: Version(version_number)
    activate Ver
    Ver-->>App: версія створена
    deactivate Ver

    App->>Mat: add_version(version)
    activate Mat
    Mat-->>App: версія додана
    deactivate Mat

    App->>Vyd: add_material(material)
    activate Vyd
    Vyd-->>App: матеріал додано до видання
    deactivate Vyd
