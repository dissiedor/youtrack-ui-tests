package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import helpers.TestProperties;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import com.codeborne.selenide.junit5.ScreenShooterExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.codeborne.selenide.Selenide.closeWebDriver;
@ExtendWith(ScreenShooterExtension.class)
public class BaseTest {

    @BeforeAll
    public static void setup() {
        Configuration.baseUrl = TestProperties.getProperty("base.url");

        Configuration.browser = TestProperties.getProperty("browser");

        Configuration.browserSize = TestProperties.getProperty("browser.size");

        Configuration.headless = Boolean.parseBoolean(
                TestProperties.getProperty("browser.headless")
        );

        Configuration.timeout = Long.parseLong(
                TestProperties.getProperty("timeout")
        );

        Configuration.pageLoadTimeout = Long.parseLong(
                TestProperties.getProperty("page.load.timeout")
        );

        Configuration.screenshots = true;
        Configuration.savePageSource = false;
        Configuration.reportsFolder = "target/screenshots";
    }

    @BeforeEach
    public void setupAllure() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(false)
        );
    }

    @AfterEach
    public void tearDown() {
        SelenideLogger.removeListener("AllureSelenide");
        closeWebDriver();
    }
}
