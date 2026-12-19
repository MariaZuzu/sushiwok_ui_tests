package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.components.ProductCardComponent;

import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class SushiwokPage {

    private final SelenideElement searchInput = $("#mat-input-ye0");
    private final ElementsCollection searchResultItems = $$(".product-search-item");
    private final ElementsCollection notFoundMessages = $$(".product-not-found");

    private final SelenideElement navigationContainer = $(".navigation-container");
    private final ElementsCollection productHeaders = $$(".products-list__header");

//    private final ProductCardComponent productCard = new ProductCardComponent();
//
//    public ProductCardComponent productCard() {
//        return productCard;
//    }

    public SushiwokPage openPage() {
        open(baseUrl);

        return this;
    }

    @Step("Ввод значения в строку поиска")
    public SushiwokPage searchFor(String query) {
        searchInput
                .shouldBe(Condition.visible, Condition.enabled)
                .setValue(query)
                .pressEnter();
        return this;
    }

    @Step("Отображение в результатах поиска")
    public void shouldContainSearchResult(String expectedText) {
        searchResultItems
                .filterBy(Condition.text(expectedText))
                .first()
                .shouldBe(Condition.visible);
    }

    @Step("Отображение сообщения 'Ничего не найдено' в результатах поиска")
    public void shouldHaveNoNotFoundMessage() {
        notFoundMessages
                .filterBy(Condition.text("Ничего не найдено"))
                .shouldHave(com.codeborne.selenide.CollectionCondition.size(1));

    }

    public void shouldDisplayMenuItem(String expectedMenuItem) {
        navigationContainer.shouldHave(Condition.text(expectedMenuItem));
    }

    @Step("Нажатие на пункт меню в панели навигации")
    public SushiwokPage clickNavigationItem(String itemName) {
        navigationContainer.find(byText(itemName)).click();
        return this;
    }

    @Step("Скролл к заголовку на странице меню")
    public void shouldDisplayProductHeader(String expectedTitle) {
        productHeaders
                .findBy(Condition.text(expectedTitle))
                .shouldBe(Condition.visible);
    }
}