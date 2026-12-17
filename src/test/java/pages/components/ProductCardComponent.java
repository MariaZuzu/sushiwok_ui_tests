package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.ClickOptions.usingJavaScript;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductCardComponent {

    private final ElementsCollection productCards = $$(".product-item");
    private final String cardTitle = ".product-description__header";
    private final String cardWeight = ".product-units";
    private final String cardDescription = ".product-description";
    private final String cardPrice = ".product-price";

    private final SelenideElement modalTitle = $(".product-card__heading");
    private final SelenideElement modalDescription = $(".product-card__wrapper");
    private final SelenideElement modalPrice = $(".product-card__button");

    private final SelenideElement selectButton = $(".web-btn.primary");
    private final SelenideElement addressModal = $(".order-address__wrapper");

    private final ElementsCollection modificationItems = $$(".add-button");
    private final SelenideElement modificationPrice = $(".price");

    public ProductCardData readFirstCardData() {
        SelenideElement firstCard = productCards.first().shouldBe(visible);
        String fullTitle = firstCard.$(cardTitle).getText(); // "Хочу! набор\n572 г"
        String title = fullTitle.split("\n")[0].trim();      // "Хочу! набор"
        return new ProductCardData(
                title,
                firstCard.$(cardDescription).getText(),
                firstCard.$(cardPrice).getText()
        );
    }

    public ProductCardComponent openFirstProductCard() {
        productCards.first().shouldBe(visible).click();
        return this;
    }

    public ProductCardComponent shouldModalMatch(ProductCardData data) {
        modalTitle.shouldBe(visible).shouldHave(text(data.title()));
        modalDescription.shouldBe(visible).shouldHave(text(data.description()));
        modalPrice.shouldBe(visible).shouldHave(text(data.price()));
        return this;
    }

    public String getModalPriceText() {
        return modalPrice.shouldBe(visible).getText();
    }

    public ProductCardComponent shouldModalPriceEqual(String expectedPrice) {
        modalPrice.shouldBe(visible).shouldHave(text(expectedPrice));
        return this;
    }

    public ProductCardComponent shouldModalPriceNotEqual(String unexpectedPrice) {
        modalPrice.shouldBe(visible).shouldNotHave(text(unexpectedPrice));
        return this;
    }

    public ProductCardComponent clickFirstModification() {
        modificationItems.first().shouldBe(visible).click();
        return this;
    }

    public String getFirstModificationPriceText() {
        return modificationPrice.shouldBe(visible).getText();
    }

    public ProductCardComponent clickSelectButton() {
        selectButton.shouldBe(visible).click(usingJavaScript());
        return this;
    }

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
