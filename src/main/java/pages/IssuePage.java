package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class IssuePage extends BasePage {

    private final SelenideElement summaryField =
            $x("//h1[@data-test='ticket-summary']");

    private final SelenideElement descriptionField =
            $x("//p[@data-pos='0']");

    private final SelenideElement summaryInput =
            $x("//textarea[@data-test='summary']");

    private final SelenideElement descriptionInput =
            $x("//div[@data-test='wysiwyg-editor-content']");

    private final SelenideElement saveButton =
            $x("//button[@data-test='save-button']");

    private final SelenideElement editButton =
            $x("//button[@data-test='edit-issue-button']");

    private final String statusButtonXpath =
            "//button[@role='combobox' and @aria-label='%s']";

    private final String statusItemXpath =
            "//button[.//span[@data-test='ring-list-item-label' and @title='%s']]";

    private final SelenideElement issueIdField =
            $$x("//a[starts-with(@id, 'id-link-') and @data-test='ring-link']")
                    .findBy(visible);

    private final SelenideElement issuesButton =
            $x("//span[@data-test='issues-title']");

    private final SelenideElement commentInput =
            $x("//div[@data-test='wysiwyg-editor-content' and @contenteditable='true']");

    private final SelenideElement postCommentButton =
            $x("//button[@data-test='post-comment']");

    private final ElementsCollection comments =
            $$x("//div[@data-test='comment-content']");

    @Step("Проверить открытие карточки задачи")
    public IssuePage checkPage() {
        summaryField.shouldBe(visible);
        return this;
    }

    @Step("Проверить заголовок задачи")
    public IssuePage checkSummary(String summary) {
        summaryField.shouldHave(exactText(summary));
        return this;
    }

    @Step("Проверить описание задачи")
    public IssuePage checkDescription(String description) {
        descriptionField.shouldHave(exactText(description));
        return this;
    }

    @Step("Перейти в режим редактирования задачи")
    public IssuePage clickEditButton() {
        editButton.shouldBe(visible).click();
        summaryInput.shouldBe(visible);
        descriptionInput.shouldBe(visible);
        return this;
    }

    @Step("Изменить заголовок задачи")
    public IssuePage editSummary(String summary) {

        summaryInput.shouldBe(visible).click();

        summaryInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        summaryInput.sendKeys(Keys.BACK_SPACE);

        summaryInput.shouldHave(exactValue(""));

        summaryInput.sendKeys(summary);

        summaryInput.shouldHave(exactValue(summary));

        return this;
    }

    @Step("Изменить описание задачи")
    public IssuePage editDescription(String description) {
        descriptionInput.shouldBe(visible).setValue(description);
        return this;
    }

    @Step("Сохранить изменения задачи")
    public IssuePage saveChanges() {
        saveButton.click();
        saveButton.shouldBe(disappear);
        return this;
    }

    @Step("Обновить страницу задачи")
    public IssuePage refreshPage() {
        refresh();
        return this;
    }

    @Step("Открыть список статусов задачи")
    public IssuePage clickStatusButton(String currentStatus) {
        $x(String.format(statusButtonXpath, currentStatus))
                .shouldBe(visible)
                .click();

        return this;
    }

    @Step("Выбрать статус задачи: {status}")
    public IssuePage selectStatus(String status) {
        $x(String.format(statusItemXpath, status))
                .shouldBe(visible)
                .click();

        return this;
    }

    @Step("Проверить статус задачи: {status}")
    public IssuePage checkStatus(String status) {
        $x(String.format(statusButtonXpath, status))
                .shouldBe(visible)
                .shouldHave(exactText(status));

        return this;
    }

    @Step("Получить идентификатор задачи")
    public String getIssueId() {
        return issueIdField.shouldBe(visible).getText();
    }

    @Step("Перейти к списку задач")
    public IssuesPage goToIssues() {
        issuesButton.shouldBe(visible).click();
        return new IssuesPage();
    }

    @Step("Активировать поле ввода комментария")
    public IssuePage clickCommentField() {
        commentInput.shouldBe(visible).click();
        return this;
    }

    @Step("Ввести текст комментария: {comment}")
    public IssuePage setComment(String comment) {
        commentInput.setValue(comment);
        return this;
    }

    @Step("Добавить комментарий к задаче")
    public IssuePage submitComment() {
        postCommentButton.shouldBe(enabled).click();
        return this;
    }

    @Step("Проверить наличие комментария: {comment}")
    public IssuePage checkComment(String comment) {
        comments.findBy(exactText(comment))
                .shouldBe(visible);

        return this;
    }
}