import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.SushiwokPage;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

@DisplayName("Класс UI-автотестов для функции поиска")
public class SushiwokSearchTest extends TestBase {

    SushiwokPage sushiwokPage = new SushiwokPage();

    private final String SEARCH_INPUT = "#mat-input-ye0";
    private final String EXISTING_PRODUCT = "Филадельфия";
    private final String NON_EXISTING_PRODUCT = "НесуществующийТовар12345";

    @BeforeEach
    void setUp() {
        sushiwokPage.openPage();
    }

    @Test
    @DisplayName("Позитивный поиск: поиск существующего товара, например 'Филадельфия'")
    void shouldFindExistingProduct() {
        $(SEARCH_INPUT)
                .shouldBe(visible, enabled) // или .shouldBe(interactable)
                .setValue(EXISTING_PRODUCT)
                .pressEnter();

        $$(".product-search-item").filterBy(text(EXISTING_PRODUCT)).first().shouldBe(visible);
    }

    @Test
    @DisplayName("Негативный поиск: поиск несуществующего товара, страница не должна показывать релевантные результаты")
    void shouldNotFindNonExistingProduct() {
        $(SEARCH_INPUT)
                .shouldBe(visible, enabled) // или .shouldBe(interactable)
                .setValue(NON_EXISTING_PRODUCT)
                .pressEnter();

        $$(".product-not-found ng-star-inserted").filterBy(text("Ничего не найдено")).shouldHave(size(0));
    }
}
