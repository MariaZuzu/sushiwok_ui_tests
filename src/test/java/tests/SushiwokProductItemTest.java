package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.SushiwokPage;
import pages.components.ProductCardComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

@DisplayName("Класс UI-автотестов для карточки товара")
public class SushiwokProductItemTest extends TestBase {

    private final SushiwokPage sushiwokPage = new SushiwokPage();
    private final ProductCardComponent productCard = new ProductCardComponent();

    @Test
    @DisplayName("Соответствие данных карточки товара в списке и в окне карточки")
    void productCardDataMatchesModal() {
        ProductCardComponent.ProductCardData listData = productCard.readFirstCardData();

        productCard
                .openFirstProductCard()
                .shouldModalMatch(listData);
    }

    @Test
    @DisplayName("Добавление модификаций изменяет цену товара на стоимость модификации")
    void addingModificationChangesPrice() {
        productCard.openFirstProductCard();

        int initialPrice = parsePrice(productCard.getModalPriceText());
        int modificationPrice = parsePrice(productCard.getFirstModificationPriceText());

        productCard.clickFirstModification();

        int updatedPrice = parsePrice(productCard.getModalPriceText());
        int expectedPrice = initialPrice + modificationPrice;

        Assertions.assertEquals(
                expectedPrice,
                updatedPrice,
                "Цена товара должна увеличиться на стоимость модификации"
        );
    }

    @Test
    @DisplayName("Удаление модификаций возвращает исходную цену товара")
    void removingModificationRestoresPrice() {
        productCard.openFirstProductCard();

        String initialPrice = productCard.getModalPriceText();

        productCard.clickFirstModification();
        productCard.shouldModalPriceNotEqual(initialPrice);

        productCard.clickFirstModification();
        productCard.shouldModalPriceEqual(initialPrice);
    }

    @Test
    @DisplayName("Нажатие кнопки 'Выбрать' открывает окно ввода адреса доставки")
    void selectButtonOpensAddressModal() {
        productCard
                .openFirstProductCard()
                .clickSelectButton()
                .shouldAddressModalBeVisible();
    }

    /**
     * Парсит строку цены в целое число (убирает символы валюты, пробелы и другие нецифровые символы).
     */
    private int parsePrice(String priceText) {
        String digitsOnly = priceText.replaceAll("[^0-9]", "");
        return Integer.parseInt(digitsOnly);
    }
}
