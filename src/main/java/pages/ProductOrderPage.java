package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductOrderPage extends BasePage  {
    private final By orderNowBtn = By.xpath("//button[normalize-space(text())='Order Now']");

    // Modal elements
    private final By modalTitle = By.xpath("//*[normalize-space(text())='Complete Product Order']");
    // The close (X) icon comes from the Lucide icon library and has a
    // distinctive class "lucide-x". We target the SVG directly and click it -
    // the click bubbles up to whatever parent element (button/div) has the
    // actual onClick handler, so we don't need to know its exact tag.
    private final By closeModalBtn = By.cssSelector("svg.lucide-x");

    private final By fullNameInput = By.xpath("//input[@placeholder='Write your full name']");
    private final By emailInput = By.xpath("//input[@placeholder='Write your email']");
    private final By phoneInput = By.xpath("//input[@placeholder='Phone Number']");
    // Product field is always disabled (auto-filled with the product name, can't be edited)
    private final By productInput = By.xpath("//input[@disabled and @value='product 1']");
    private final By quantityInput = By.cssSelector("input[type='number']");
    private final By notesInput = By.xpath("//input[@placeholder='Write your notes here']");
    private final By submitBtn = By.cssSelector("button[type='submit']");

    // Field-specific error messages - same red span pattern as Contact Us
    private final By nameError = By.xpath("//span[contains(@class,'text-red-500') and normalize-space(text())='Name is required']");
    private final By emailError = By.xpath("//span[contains(@class,'text-red-500') and normalize-space(text())='Email is required']");
    private final By phoneError = By.xpath("//span[contains(@class,'text-red-500') and normalize-space(text())='Phone is required']");

    public ProductOrderPage(WebDriver driver) {
        super(driver);
    }

    public void openProduct(String productId) {
        open("https://atra-trading.pulvent.com/en/products/" + productId);
    }

    public void clickOrderNow() {
        click(orderNowBtn);
    }

    public boolean isModalDisplayed() {
        return isDisplayed(modalTitle);
    }

    public void closeModal() {
        clickVisible(closeModalBtn);
    }

    public void enterFullName(String name) {
        typeText(fullNameInput, name);
    }

    public void enterEmail(String email) {
        typeText(emailInput, email);
    }

    public void enterPhone(String phone) {
        typeText(phoneInput, phone);
    }

    public void enterNotes(String notes) {
        typeText(notesInput, notes);
    }

    public void setQuantity(String quantity) {
        typeText(quantityInput, quantity);
    }

    public String getProductFieldValue() {
        return find(productInput).getAttribute("value");
    }

    public void clickSubmit() {
        click(submitBtn);
    }

    public void fillOrderForm(String name, String email, String phone, String notes) {
        enterFullName(name);
        enterEmail(email);
        enterPhone(phone);
        enterNotes(notes);
    }

    public boolean isNameErrorDisplayed() {
        return isDisplayed(nameError);
    }

    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError);
    }

    public boolean isPhoneErrorDisplayed() {
        return isDisplayed(phoneError);
    }

    public boolean areAllRequiredErrorsDisplayed() {
        return isNameErrorDisplayed() && isEmailErrorDisplayed() && isPhoneErrorDisplayed();
    }

    // Checks the phone field's validity the way the browser sees it (if the field is type=tel or number)
    public boolean isPhoneFieldValid() {
        return isFieldValid(phoneInput);
    }
}


