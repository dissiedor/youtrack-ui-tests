package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.*;

public class IssuesPage extends BasePage {

    private final SelenideElement searchInput =
            $x("//input[@placeholder='Поиск по тексту или добавление фильтра']");

    private final SelenideElement addFilterButton =
            $x("//button[@title='Добавить фильтр']");

    private final String filterItemXpath =
            "//span[@data-test='ring-list-item-label' and @title='%s']";

    private final String issueRowXpath =
            "//tr[@data-test='ring-table-row %s']";

    private final ElementsCollection issueRows =
            $$x("//tr[starts-with(@data-test, 'ring-table-row ')]");

    @Step("Проверить открытие списка задач")
    public IssuesPage checkPage() {
        searchInput.shouldBe(visible);
        return this;
    }

    @Step("Выполнить поиск задачи: {query}")
    public IssuesPage searchIssue(String query) {
        searchInput.shouldBe(visible).setValue(query);
        searchInput.pressEnter();
        return this;
    }

    @Step("Применить фильтр: {filterName}")
    public IssuesPage applyFilter(String filterName) {
        addFilterButton.shouldBe(visible).click();

        $x(String.format(filterItemXpath, filterName))
                .shouldBe(visible)
                .click();

        return this;
    }

    @Step("Применить фильтр {filterName} со значением {value}")
    public IssuesPage applyFilter(String filterName, String value) {
        applyFilter(filterName);

        $x(String.format(filterItemXpath, value))
                .shouldBe(visible)
                .click();

        return this;
    }

    @Step("Проверить наличие задачи {issueId} в списке")
    public IssuesPage checkIssueExists(String issueId) {
        $x(String.format(issueRowXpath, issueId))
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить заголовок задачи {issueId}")
    public IssuesPage checkIssueSummary(String issueId, String summary) {
        $x(String.format(issueRowXpath, issueId))
                .$x(".//a[@data-test='issue-link']")
                .shouldHave(exactText(summary));

        return this;
    }

    @Step("Проверить статус всех найденных задач: {status}")
    public IssuesPage checkSearchResults(String status) {

        issueRows.shouldHave(sizeGreaterThan(0));

        for (SelenideElement row : issueRows) {
            row.$x(".//td[@data-test='ring-table-cell state']")
                    .shouldHave(exactText(status));
        }

        return this;
    }

    @Step("Открыть задачу {issueId}")
    public IssuePage openIssue(String issueId) {
        $x(String.format(issueRowXpath, issueId))
                .shouldBe(visible)
                .doubleClick();

        return new IssuePage();
    }
}