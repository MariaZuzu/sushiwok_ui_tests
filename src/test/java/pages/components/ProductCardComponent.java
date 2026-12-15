package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ProductCardComponent {
    // --- Карточка в списке ---
    private final ElementsCollection productCards = $$(".products-list__item, .product-card, [class*='product-item']");
    private final SelenideElement cardTitle = $(".product-card__title, [class*='title']");
    private final SelenideElement cardWeight = $(".product-card__weight, [class*='weight']");
    private final SelenideElement cardDescription = $(".product-card__description, [class*='description']");
    private final SelenideElement cardPrice = $(".product-card__price, [class*='price']");

    // --- Модальное окно карточки товара ---
    private final SelenideElement modalTitle = $(".product-modal__title, .popup__title, [class*='modal'] h2");
    private final SelenideElement modalWeight = $(".product-modal__weight, .popup__weight, [class*='weight']");
    private final SelenideElement modalDescription = $(".product-modal__description, .popup__description, [class*='description']");
    private final SelenideElement modalPrice = $(".product-modal__price, .popup__price, [class*='price']");

    // --- Кнопка «Выбрать» и окно ввода адреса ---
    private final SelenideElement selectButton = $("button, .button, [role='button']");
    private final SelenideElement addressModal = $(".address-modal, .delivery-address, [class*='address']");

    // --- Модификации ---
    private final ElementsCollection modificationItems = $$(".modification-item, .addon, [class*='modifier']");
    private final SelenideElement modificationPrice = $(".modification-item__price, .addon__price, [class*='modifier'] [class*='price']");

    // --- Данные карточки в списке ---

    public ProductCardData readFirstCardData() {
        SelenideElement firstCard = productCards.first().shouldBe(visible);
        return new ProductCardData(
                firstCard.$(cardTitle).getText(),
                firstCard.$(cardWeight).getText(),
                firstCard.$(cardDescription).getText(),
                firstCard.$(cardPrice).getText()
        );
    }

    // --- Открытие модального окна ---

    public ProductCardComponent openFirstProductCard() {
        productCards.first().shouldBe(visible).click();
        return this;
    }

    // --- Проверки модального окна ---

    public ProductCardComponent shouldModalMatch(ProductCardData data) {
        modalTitle.shouldBe(visible).shouldHave(text(data.title()));
        modalWeight.shouldBe(visible).shouldHave(text(data.weight()));
        modalDescription.shouldBe(visible).shouldHave(text(data.description()));
        modalPrice.shouldBe(visible).shouldHave(text(data.price()));
        return this;
    }

    // --- Цена ---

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

    // --- Модификации ---

    public ProductCardComponent clickFirstModification() {
        modificationItems.first().shouldBe(visible).click();
        return this;
    }

    public String getFirstModificationPriceText() {
        return modificationItems.first().shouldBe(visible).$(modificationPrice).getText();
    }

    // --- Кнопка «Выбрать» и окно адреса ---

    public ProductCardComponent clickSelectButton() {
        selectButton.shouldBe(visible, enabled).click();
        return this;
    }

    public ProductCardComponent shouldAddressModalBeVisible() {
        addressModal.shouldBe(visible);
        return this;
    }

    /**
     * DTO с данными карточки товара в списке.
     */
    public record ProductCardData(String title, String weight, String description, String price) {}
}
