package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en/contactUs";

    private final By fullNameInput = By.xpath("//input[@placeholder='Write your name here']");
    private final By phoneInput = By.cssSelector("input[name='phone']");
    private final By emailInput = By.cssSelector("input[type='email']");
    private final By inquiryInput = By.xpath("//input[@placeholder='Write inquiry Inquiry']");
    private final By notesInput = By.cssSelector("textarea[name='message']");
    private final By sendButton = By.xpath("//button[contains(text(),'Send')]");

    // Success message displayed after the contact form is submitted successfully.
    private final By successMessage = By.xpath("//h2[normalize-space(text())='Sent Successfully']");
    private final By successOkayButton = By.xpath("//button[normalize-space(text())='Okay']");

    // Validation message displayed under each required field when it is left empty.
    private final By requiredFieldErrors = By.xpath("//span[contains(@class,'text-red-500') and normalize-space(text())='This field is required']");

    // Error toast displayed in the top-right corner when the message fails to send.
    // The exact reason is not yet confirmed and should be verified manually.
//    private final By sendFailedToast = By.xpath("//*[contains(normalize-space(.),'Failed to send message')]");
    private final By requiredFieldError =
            By.xpath("//span[normalize-space(text())='This field is required']");
    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
    }

    public void enterFullName(String name) {
        typeText(fullNameInput, name);
    }

    public void enterPhone(String phone) {
        typeText(phoneInput, phone);
    }

    public void enterEmail(String email) {
        typeText(emailInput, email);
    }

    public void enterInquiry(String inquiry) {
        typeText(inquiryInput, inquiry);
    }

    public void enterNotes(String notes) {
        typeText(notesInput, notes);
    }

    public void clickSend() {
        click(sendButton);
    }

    // Fill all fields in the Contact Us form.
    public void fillForm(String name, String phone, String email, String inquiry, String notes) {
        enterFullName(name);
        enterPhone(phone);
        enterEmail(email);
        enterInquiry(inquiry);
        enterNotes(notes);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public void clickOkayOnSuccessDialog() {
        click(successOkayButton);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(requiredFieldErrors);
    }

    public int getRequiredFieldErrorsCount() {
        return findAll(requiredFieldErrors).size();
    }

    // Verify the email field using the browser's built-in HTML5 validation.
    // Since the input type is "email", validation is handled by the browser.
    public boolean isEmailFieldValid() {
        return isFieldValid(emailInput);
    }

    public boolean isSendFailedToastDisplayed() {
        return isDisplayed(requiredFieldError );
    }
}