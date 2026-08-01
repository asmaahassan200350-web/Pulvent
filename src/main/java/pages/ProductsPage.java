package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en/products";

    private final By searchInput = By.cssSelector("input[placeholder='Search']");

    // Cancel buttons for each filter section (Package Size / Categories / Product Type)
    private final By cancelPackageSizeBtn = By.xpath("//h4[normalize-space(text())='Package Size']/following-sibling::button[normalize-space(text())='Cancel']");
    private final By cancelCategoriesBtn = By.xpath("//h4[normalize-space(text())='Categories']/following-sibling::button[normalize-space(text())='Cancel']");
    private final By cancelProductTypeBtn = By.xpath("//h4[normalize-space(text())='Product Type']/following-sibling::button[normalize-space(text())='Cancel']");
    private final By clearAllBtn = By.xpath("//button[normalize-space(text())='Clear All']");
    private final By productCards = By.xpath("//a[contains(@href,'/products/')]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
    }

    public void searchFor(String keyword) {
        typeText(searchInput, keyword);
    }

    // Returns the locator for a checkbox based on its displayed label
    private By checkboxByLabel(String labelText) {
        return By.xpath("//label[.//span[normalize-space(text())='" + labelText + "']]//input[@type='checkbox']");
    }

    public void checkPackageSize(String size) {
        // Available values: "Up to 1 kg/L", "1 to 5 kg/L", "5 to 20 kg/L", "Over 20 kg/L"
        click(checkboxByLabel(size));
    }

    public void checkCategory(String category) {
        // Current available value: "Category 1"
        click(checkboxByLabel(category));
    }

    public void checkProductType(String type) {
        // Available values: "Granular", "Liquid"
        click(checkboxByLabel(type));
    }

    public boolean isCheckboxSelected(String labelText) {
        return find(checkboxByLabel(labelText)).isSelected();
    }

    public void cancelPackageSizeFilter() {
        click(cancelPackageSizeBtn);
    }

    public void cancelCategoriesFilter() {
        click(cancelCategoriesBtn);
    }

    public void cancelProductTypeFilter() {
        click(cancelProductTypeBtn);
    }

    public void clickClearAll() {
        click(clearAllBtn);
    }

    public int getProductsCount() {
        return findAll(productCards).size();
    }
}
