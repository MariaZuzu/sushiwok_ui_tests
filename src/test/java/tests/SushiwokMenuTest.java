package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

@DisplayName("Класс с параметризованными веб-тестами")
public class SushiwokMenuTest extends TestBase {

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
        sushiwokPage.shouldDisplayMenuItem(expectedMenuItem);
    }

    @ParameterizedTest(name = "Клик по {0} -> скролл к заголовку {0}")
    @DisplayName("Переход по пунктам навигации (скролл к заголовку)")
    @MethodSource("navItemsProvider")
    void navigationScrollsToCorrectHeader(NavItem navItem) {
        sushiwokPage
                .clickNavigationItem(navItem.name())
                .shouldDisplayProductHeader(navItem.expectedTitle());
    }

    record NavItem(String name, String expectedTitle) {
    }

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
