package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.visible;

public class ProjectPage extends BasePage {

    private final SelenideElement createButton = $x("//button[@aria-haspopup='true' and normalize-space(.)='Создать']");

    private final SelenideElement newIssueButton = $x("//a[text()='Новая задача']");

    private final SelenideElement issuesButton = $x("//span[@data-test='issues-title']");

    @Step("Проверить открытие страницы проекта")
    public ProjectPage checkPage() {
        createButton.shouldBe(visible);
        return this;
    }

    @Step("Открыть меню создания")
    public ProjectPage clickCreateButton() {
        createButton.click();
        return this;
    }

    @Step("Выбрать создание новой задачи")
    public CreateIssuePage clickNewIssue() {
        newIssueButton.click();
        return new CreateIssuePage();
    }

    @Step("Перейти к списку задач")
    public IssuesPage goToIssues() {
        issuesButton.click();
        return new IssuesPage();
    }
}