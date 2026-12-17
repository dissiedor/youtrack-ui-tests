# YouTrack UI Tests

UI-автотесты YouTrack.

Java 17, Maven, Selenide, JUnit 5, Allure, Chrome.

5 параметризованных тестов, по 3 набора данных. Запуск в 2 потока.

## PageObject

- BasePage — базовый класс страниц.
- LoginPage — авторизация.
- ProjectPage — страница проекта.
- CreateIssuePage — создание задачи.
- IssuePage — страница задачи.
- IssuesPage — список и поиск задач.

## Тесты

- BaseTest — настройка тестов.
- CreateIssueTest — создание задачи.
- EditIssueTest — редактирование задачи.
- ChangeIssueStatusTest — изменение статуса.
- SearchIssueTest — поиск задачи.
- AddCommentTest — добавление комментария.

## Вспомогательные классы

- DataProvider — тестовые данные.
- TestProperties — чтение конфигурации.
