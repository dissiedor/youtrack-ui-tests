package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class AddCommentTest extends BaseTest {

    @ParameterizedTest(name = "Добавление комментария: {2}")
    @MethodSource("helpers.DataProvider#addCommentData")
    @DisplayName("Проверка добавления комментария к задаче")
    public void addCommentTest(
            String summary,
            String description,
            String comment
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
                .clickCommentField()
                .setComment(comment)
                .submitComment()
                .checkComment(comment)
                .refreshPage()
                .checkPage()
                .checkComment(comment);
    }
}