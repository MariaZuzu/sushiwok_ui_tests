package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.components.ProductCardComponent;

@DisplayName("Класс UI-автотестов для карточки товара")
public class SushiwokProductItemTest extends TestBase {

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

    @Disabled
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
    @DisplayName("Нажатие кнопки 'В корзину за *** ₽'  открывает окно ввода адреса доставки")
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
