package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static tests.TestData.EXISTING_PRODUCT;
import static tests.TestData.NON_EXISTING_PRODUCT;

@DisplayName("Класс UI-автотестов для функции поиска")
public class SushiwokSearchTest extends TestBase {

    @Test
    @DisplayName("Позитивный поиск: поиск существующего товара, например 'Филадельфия'")
    void shouldFindExistingProduct() {
        sushiwokPage
                .searchFor(EXISTING_PRODUCT)
                .shouldContainSearchResult(EXISTING_PRODUCT);
    }

    @Test
    @DisplayName("Негативный поиск: поиск несуществующего товара, страница не должна показывать релевантные результаты")
    void shouldNotFindNonExistingProduct() {
        sushiwokPage
                .searchFor(NON_EXISTING_PRODUCT)
                .shouldHaveNoNotFoundMessage();
    }
}

