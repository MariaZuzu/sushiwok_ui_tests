package tests;

import com.codeborne.selenide.Configuration;
import helpers.Attach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;
import pages.SushiwokPage;

import java.util.Map;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {

        @BeforeAll static void beforeAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://spb.sushiwok.ru/";
//        Configuration.remote = "https://selenoid.qa.guru/wd/hub";
//        Configuration.remote = "https://user1:1234@selenoid.qa.guru/wd/hub";
        Configuration.timeout = 10000;
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("selenoid:options", Map.<String, Object>of(
                    "enableVNC", true,
                    "enableVideo", true
            ));
            Configuration.browserCapabilities = capabilities;
            Configuration.remote = "https://" +
                    System.getProperty("remoteBrowserUrlLogin") +
                    ":" +
                    System.getProperty("remoteBrowserUrlPassword") +
                    "@" +
                    System.getProperty("remoteBrowserUrl", "selenoid.qa.guru/wd/hub");
        }

    SushiwokPage sushiwokPage = new SushiwokPage();

    @BeforeEach
    void setUp() {
        sushiwokPage.openPage();
    }

@AfterEach
void addAttachments() {
    Attach.screenshotAs("Last screenshot");
    Attach.pageSource();
    Attach.browserConsoleLogs();
    Attach.addVideo();
    closeWebDriver();
}
}
