package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;

public class LoginPage extends BasePage {

    private final SelenideElement usernameField = $("#username");

    private final SelenideElement passwordField = $("#password");

    private final SelenideElement loginButton = $("[data-test='login-button']");

    @Step("Авторизация пользователя")
    public ProjectPage login(String username, String password) {

        usernameField.shouldBe(visible).setValue(username);
        passwordField.shouldBe(visible).setValue(password);
        loginButton.click();

        return new ProjectPage();
    }
}