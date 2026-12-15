package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import pages.components.ProductCardComponent;

import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class SushiwokPage {

    private final SelenideElement consentPopup = $(".cookie-consent, .cookies, [class*='cookie']");
    private final SelenideElement acceptButton = consentPopup.$("button, .button, [role='button']").$(byText("Принять"));
    // --- Search ---
    private final SelenideElement searchInput = $("#mat-input-ye0");
    private final ElementsCollection searchResultItems = $$(".product-search-item");
    private final ElementsCollection notFoundMessages = $$(".product-not-found ng-star-inserted");

    // --- Navigation / menu ---
    private final SelenideElement navigationContainer = $(".navigation-container");
    private final ElementsCollection productHeaders = $$(".products-list__header");

    private final ProductCardComponent productCard = new ProductCardComponent();

    public ProductCardComponent productCard() {
        return productCard;
    }

    public SushiwokPage openPage() {
        open(baseUrl);

        return this;
    }

    public boolean isConsentPopupVisible() {
        return consentPopup.isDisplayed();
    }

    // --- Search actions ---

    public SushiwokPage searchFor(String query) {
        searchInput
                .shouldBe(Condition.visible, Condition.enabled)
                .setValue(query)
                .pressEnter();
        return this;
    }

    public void shouldContainSearchResult(String expectedText) {
        searchResultItems
                .filterBy(Condition.text(expectedText))
                .first()
                .shouldBe(Condition.visible);
    }

    public void shouldHaveNoNotFoundMessage() {
        notFoundMessages
                .filterBy(Condition.text("Ничего не найдено"))
                .shouldHave(com.codeborne.selenide.CollectionCondition.size(0));
    }

    // --- Navigation actions ---

    public void shouldDisplayMenuItem(String expectedMenuItem) {
        navigationContainer.shouldHave(Condition.text(expectedMenuItem));
    }

    public SushiwokPage clickNavigationItem(String itemName) {
        navigationContainer.find(byText(itemName)).click();
        return this;
    }

    public void shouldDisplayProductHeader(String expectedTitle) {
        productHeaders
                .findBy(Condition.text(expectedTitle))
                .shouldBe(Condition.visible);
    }
}