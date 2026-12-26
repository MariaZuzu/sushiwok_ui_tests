package tests;

import com.codeborne.selenide.Configuration;
import helpers.Attach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import pages.SushiwokPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {

        @BeforeAll static void beforeAll() {
            Configuration.browser = System.getProperty("browser", "chrome");
            Configuration.browserVersion = System.getProperty("browserVersion", "160.0");
            Configuration.browserSize = System.getProperty("windowSize", "1920x1080");
            Configuration.baseUrl = System.getProperty("baseUrl", "https://spb.sushiwok.ru/");
            Configuration.remote = System.getProperty("remote");
            Configuration.timeout = 10000;
           Configuration.remote = "https://selenoid.qa.guru/wd/hub";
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
        Attach.addVideo();
        closeWebDriver();
    }
}
