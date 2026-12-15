package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.SushiwokPage;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static tests.TestData.*;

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

