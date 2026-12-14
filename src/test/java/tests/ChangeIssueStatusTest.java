package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class ChangeIssueStatusTest extends BaseTest {

    @ParameterizedTest(name = "Изменение статуса: {3}")
    @MethodSource("helpers.DataProvider#changeIssueStatusData")
    @DisplayName("Проверка изменения статуса задачи")
    public void changeIssueStatusTest(
            String summary,
            String description,
            String initialStatus,
            String newStatus
    ) {

        open(TestProperties.getProperty("project.path"), LoginPage.class)
                .login(
                        TestProperties.getProperty("user.login"),
                        TestProperties.getProperty("user.password")
                )
                .checkPage()
                .clickCreateButton()
                .clickNewIssue()
                .checkPage()
                .setSummary(summary)
                .setDescription(description)
                .submit()
                .checkPage()
                .checkSummary(summary)
                .checkDescription(description)
                .checkStatus(initialStatus)
                .clickStatusButton(initialStatus)
                .selectStatus(newStatus)
                .checkStatus(newStatus)
                .refreshPage()
                .checkPage()
                .checkStatus(newStatus);
    }
}