package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductCardComponent {

    private final ElementsCollection productCards = $$(".product-item");
    private final String cardTitle = ".product-description__header";
    private final String cardDescription = ".product-description";
    private final String cardPrice = ".product-price";

    private final SelenideElement modalTitle = $(".product-card__heading");
    private final SelenideElement modalDescription = $(".product-card__wrapper");
    private final SelenideElement modalPrice = $(".product-card__button");

    private final SelenideElement selectButton = $(".web-btn.primary");
    private final SelenideElement addressModal = $(".order-address__wrapper");

    private final ElementsCollection modificationItems = $$(".add-button");
    private final SelenideElement modificationPrice = $(".price");

    @Step("Отображение заголовка, описания и цены товара в списке на странице мюню")
    public ProductCardData readFirstCardData() {
        SelenideElement firstCard = productCards.first().shouldBe(visible);
        String fullTitle = firstCard.$(cardTitle).getText();
        String title = fullTitle.split("\n")[0].trim();
        return new ProductCardData(
                title,
                firstCard.$(cardDescription).getText(),
                firstCard.$(cardPrice).getText()
        );
    }

    @Step("Нажатие на карточку товара в списке")
    public ProductCardComponent openFirstProductCard() {
        productCards.first().shouldBe(visible).click();
        return this;
    }

    @Step("Проверка соответствия заголовка, описания и цены товара в модальном окне")
    public ProductCardComponent shouldModalMatch(ProductCardData data) {
        modalTitle.shouldBe(visible).shouldHave(text(data.title()));
        modalDescription.shouldBe(visible).shouldHave(text(data.description()));
        modalPrice.shouldBe(visible).shouldHave(text(data.price()));
        return this;
    }

    @Step("Отображение кнопки 'В корзину за *** ₽' с ценой товара")
    public String getModalPriceText() {
        return modalPrice.shouldBe(visible).getText();
    }

    @Step("Добавление модификации в карточке товара")
    public ProductCardComponent clickFirstModification() {
        modificationItems.first().shouldBe(visible).click();
        return this;
    }

    @Step("Отображение стоимости модификации")
    public String getFirstModificationPriceText() {
        return modificationPrice.shouldBe(visible).getText();
    }

    @Step("Нажатие кнопки 'В корзину за *** ₽'")
    public ProductCardComponent clickSelectButton() {
        selectButton.shouldBe(visible).click(usingJavaScript());
        return this;
    }

    @Step("Отображение окна ввода адреса доставки")
    public ProductCardComponent shouldAddressModalBeVisible() {
        addressModal.shouldBe(visible);
        return this;
    }

    /**
     * DTO с данными карточки товара в списке.
     */
    public record ProductCardData(String title, String description, String price) {
    }
}
