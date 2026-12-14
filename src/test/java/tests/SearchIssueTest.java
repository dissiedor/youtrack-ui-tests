package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.IssuePage;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class SearchIssueTest extends BaseTest {

    @ParameterizedTest(name = "Поиск задачи: {0}, статус: {2}")
    @MethodSource("helpers.DataProvider#searchIssueData")
    @DisplayName("Проверка поиска и фильтрации задач")
    public void searchIssueTest(
            String summary,
            String description,
            String status
    ) {

        IssuePage issuePage =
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
                        .checkStatus("Зарегистрирована")
                        .clickStatusButton("Зарегистрирована")
                        .selectStatus(status)
                        .checkStatus(status);

        String issueId = issuePage.getIssueId();

        issuePage.goToIssues()
                .checkPage()
                .searchIssue(summary)
                .checkIssueExists(issueId)
                .checkIssueSummary(issueId, summary)
                .applyFilter("Состояние", status)
                .checkIssueExists(issueId)
                .checkSearchResults(status)
                .openIssue(issueId)
                .checkPage()
                .checkSummary(summary)
                .checkDescription(description)
                .checkStatus(status);
    }
}