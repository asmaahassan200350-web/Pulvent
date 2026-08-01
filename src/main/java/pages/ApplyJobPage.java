package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ApplyJobPage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en/applyJob";

    public void open(int jobId) {
        open(URL + "?jobId=" + jobId);
    }

    private final By fullNameInput = By.xpath("//input[@placeholder='Enter your full name']");
    private final By emailInput = By.cssSelector("input[type='email']");
    private final By phoneInput = By.cssSelector("input[name='phone']");
    private final By expectedSalaryInput = By.xpath("//input[@placeholder='Example: 10,000']");
    private final By submitButton = By.cssSelector("button[type='submit']");

    // Success message displayed after submitting a job application.
    // It is different from the Contact Us success message.
    private final By successMessage = By.xpath("//h2[normalize-space(text())='Application Submitted Successfully']");
    private final By backToHomeButton = By.xpath("//button[normalize-space(text())='Back to Home']");

    // Validation messages for each required field.
    // Unlike the Contact Us page, each field has its own validation message.
    private final By fullNameError = By.xpath("//*[normalize-space(text())='Full name is required']");
    private final By emailError = By.xpath("//*[normalize-space(text())='Email is required']");
    private final By phoneError = By.xpath("//*[normalize-space(text())='Phone is required']");
    private final By salaryError = By.xpath("//*[normalize-space(text())='Expected salary is required']");
    private final By cvError = By.xpath("//*[contains(normalize-space(),'cv') and contains(normalize-space(),'required')]");

    private final By uploadInput = By.cssSelector("input[type='file']");

    public ApplyJobPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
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

    public void enterExpectedSalary(String salary) {
        typeText(expectedSalaryInput, salary);
    }

    // Upload the CV file using its local file path.
    public void uploadCv(String filePath) {
        driver.findElement(uploadInput).sendKeys(filePath);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    // Fill in all required fields in the job application form.
    public void fillForm(String name,
                         String email,
                         String phone,
                         String expectedSalary,
                         String cvFilePath) {

        enterFullName(name);
        enterEmail(email);
        enterPhone(phone);
        enterExpectedSalary(expectedSalary);
        uploadCv(cvFilePath);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public void clickBackToHome() {
        click(backToHomeButton);
    }

    public boolean isFullNameErrorDisplayed() {
        return isDisplayed(fullNameError);
    }

    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError);
    }

    public boolean isPhoneErrorDisplayed() {
        return isDisplayed(phoneError);
    }

    public boolean isSalaryErrorDisplayed() {
        return isDisplayed(salaryError);
    }

    public boolean isCvErrorDisplayed() {
        return isDisplayed(cvError);
    }

    // Verify that validation messages are displayed for all required fields.
    public boolean areAllRequiredErrorsDisplayed() {
        return isFullNameErrorDisplayed()
                && isEmailErrorDisplayed()
                && isPhoneErrorDisplayed()
                && isSalaryErrorDisplayed()
                && isCvErrorDisplayed();
    }

    // Verify that the current URL contains the jobId parameter.
    public boolean hasJobIdInUrl() {
        return getCurrentUrl().contains("jobId=");
    }

    public String getCurrentPageUrl() {
        return getCurrentUrl();
    }
}