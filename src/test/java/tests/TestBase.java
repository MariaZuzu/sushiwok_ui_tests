package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import pages.SushiwokPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {

        @BeforeAll static void beforeAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://spb.sushiwok.ru/";
//        Configuration.remote = "https://selenoid.qa.guru/wd/hub";
        Configuration.remote = "https://user1:1234@selenoid.qa.guru/wd/hub";
        Configuration.timeout = 10000;
    }
    SushiwokPage sushiwokPage = new SushiwokPage();

    @BeforeEach
    void setUp() {
        sushiwokPage.openPage();
    }

    @AfterEach
    void afterEach() {
        closeWebDriver();
    }
}
