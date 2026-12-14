package helpers;

import org.junit.jupiter.params.provider.Arguments;

import java.util.UUID;
import java.util.stream.Stream;

public class DataProvider {

    public static Stream<Arguments> createIssueData() {
        return Stream.of(
                Arguments.of(
                        "Задача " ,
                        "Задача создана тестом"
                ),
                Arguments.of(
                        "Ошибка авторизации " ,
                        "Пользователь не может войти в систему"
                ),
                Arguments.of(
                        "Ошибка загрузки страницы " ,
                        "При открытии страницы возникает ошибка"
                )
        );
    }

    public static Stream<Arguments> editIssueData() {
        return Stream.of(
                Arguments.of(
                        "Ошибка входа",
                        "Не работает авторизация",
                        "Ошибка входа исправлена",
                        "Авторизация работает"
                ),
                Arguments.of(
                        "Ошибка поиска",
                        "Поиск не возвращает результаты",
                        "Ошибка поиска исправлена",
                        "Результаты отображаются"
                ),
                Arguments.of(
                        "Ошибка загрузки",
                        "Страница не загружается",
                        "Ошибка загрузки исправлена",
                        "Страница загружается"
                )
        );
    }

    public static Stream<Arguments> changeIssueStatusData() {
        return Stream.of(
                Arguments.of(
                        "Проверка открытия задачи",
                        "Тестирование изменения статуса",
                        "Зарегистрирована",
                        "Устаревшая"
                ),
                Arguments.of(
                        "Проверка обработки задачи",
                        "Тестирование изменения статуса",
                        "Зарегистрирована",
                        "В обработке"
                ),
                Arguments.of(
                        "Проверка исправления задачи",
                        "Тестирование изменения статуса",
                        "Зарегистрирована",
                        "Исправлена"
                )
        );
    }

    public static Stream<Arguments> searchIssueData() {
        return Stream.of(
                Arguments.of(
                        "Проверка поиска ошибки",
                        "Описание ошибки",
                        "Не удается воспроизвести"
                ),
                Arguments.of(
                        "Проверка поиска задачи",
                        "Описание задачи",
                        "Зарегистрирована"
                ),
                Arguments.of(
                        "Проверка поиска дефекта",
                        "Описание дефекта",
                        "Исправлена"
                )
        );
    }

    public static Stream<Arguments> addCommentData() {
        return Stream.of(
                Arguments.of(
                        "Ошибка авторизации",
                        "Не работает вход",
                        "Ошибка подтверждена"
                ),
                Arguments.of(
                        "Ошибка поиска",
                        "Не найдены результаты",
                        "Необходимо проверить поиск"
                ),
                Arguments.of(
                        "Ошибка загрузки",
                        "Страница не загружается",
                        "Задача передана разработчику"
                )
        );
    }
}
