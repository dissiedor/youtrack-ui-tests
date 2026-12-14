package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

public class CreateIssuePage extends BasePage {

    private final SelenideElement summaryField =
            $x("//textarea[@data-test='summary']");

    private final SelenideElement descriptionField =
            $x("//div[@data-test='wysiwyg-editor-content']");

    private final SelenideElement submitButton =
            $x("//button[@data-test='submit-button']");

    @Step("Проверить открытие страницы создания задачи")
    public CreateIssuePage checkPage() {
        summaryField.shouldBe(visible);
        descriptionField.shouldBe(visible);
        return this;
    }

    @Step("Заполнить заголовок задачи")
    public CreateIssuePage setSummary(String summary) {
        summaryField.setValue(summary);
        return this;
    }

    @Step("Заполнить описание задачи")
    public CreateIssuePage setDescription(String description) {
        descriptionField.setValue(description);
        return this;
    }

    @Step("Создать задачу")
    public IssuePage submit() {
        submitButton.click();
        submitButton.shouldBe(disappear);
        return new IssuePage();
    }
}
