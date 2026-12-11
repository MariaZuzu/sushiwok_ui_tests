import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import pages.SushiwokPage;

import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;


@DisplayName("Класс с параметризованными веб-тестами")
public class SushiwokMenuTest extends TestBase {
    SushiwokPage sushiwokPage = new SushiwokPage();

    @BeforeEach void setUp() {
        sushiwokPage.openPage();
    }

    @ParameterizedTest(name = "Пункт меню {0} должен отображаться в навигации")
    @DisplayName("Отображение пунктов меню в панели навигации вверху")
    @CsvSource({
            "НОВИНКИ",
            "НАБОРЫ",
            "РОЛЛЫ",
            "ЗАПЕЧЁННЫЕ РОЛЛЫ",
            "ЗАКУСКИ",
            "КОМБО"
    })

    void displayMenuItemsTopNavbar(String expectedMenuItem) {
        $(".navigation-container").shouldHave(text(expectedMenuItem));
    }

    @ParameterizedTest(name = "Клик по {0} -> скролл к заголовку {0}")
    @DisplayName("Переход по пунктам навигации (скролл к заголовку)")
    @MethodSource("navItemsProvider")
    void navigationScrollsToCorrectHeader(NavItem navItem) {
        // Кликаем по пункту меню
        $(".navigation-container").find(byText(navItem.name)).click();

        // Проверяем, что заголовок с нужным текстом виден на странице
        $$(".products-list__header")
                .findBy(text(navItem.expectedTitle))
                .shouldBe(visible);
    }

    record NavItem(String name, String expectedTitle) {}

    static Stream<NavItem> navItemsProvider() {
        return Stream.of(
                new NavItem("НОВИНКИ", "НОВИНКИ"),
                new NavItem("НАБОРЫ", "НАБОРЫ"),
                new NavItem("РОЛЛЫ", "РОЛЛЫ"),
                new NavItem("ЗАПЕЧЁННЫЕ РОЛЛЫ", "ЗАПЕЧЁННЫЕ РОЛЛЫ"),
                new NavItem("ЗАКУСКИ", "ЗАКУСКИ")
        );
    }
}
