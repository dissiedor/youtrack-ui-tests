package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class EditIssueTest extends BaseTest {

    @ParameterizedTest(name = "Редактирование задачи: {0}")
    @MethodSource("helpers.DataProvider#editIssueData")
    @DisplayName("Проверка редактирования задачи")
    public void editIssueTest(
            String summary,
            String description,
            String newSummary,
            String newDescription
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
                .clickEditButton()
                .editSummary(newSummary)
                .editDescription(newDescription)
                .saveChanges()
                .checkSummary(newSummary)
                .checkDescription(newDescription)
                .refreshPage()
                .checkPage()
                .checkSummary(newSummary)
                .checkDescription(newDescription);
    }
}
