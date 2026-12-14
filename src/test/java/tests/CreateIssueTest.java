package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class CreateIssueTest extends BaseTest {

    @ParameterizedTest(name = "Создание задачи: {0}")
    @MethodSource("helpers.DataProvider#createIssueData")
    @DisplayName("Проверка создания новой задачи")
    public void createIssueTest(String summary, String description) {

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
                .checkDescription(description);
    }
}