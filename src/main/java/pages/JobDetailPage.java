package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobDetailPage extends BasePage{


        private final By companyName = By.xpath("//h1");
        private final By applyNowButton =
                By.xpath("//a[normalize-space()='Apply Now']");

        public JobDetailPage(WebDriver driver) {
            super(driver);
        }

        public boolean isCompanyNameDisplayed() {
            return isDisplayed(companyName);
        }

        public void clickApplyNow() {
            click(applyNowButton);
        }
    }

