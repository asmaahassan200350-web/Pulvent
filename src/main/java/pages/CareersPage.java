package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class CareersPage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en/Jobs";

    private final By searchInput = By.cssSelector("input[placeholder='Search']");
    private final By searchButton = By.xpath("//button[normalize-space(text())='Search']");

    // Job category filter tabs
    private final By allJobsTab = By.xpath("//*[normalize-space(text())='All Jobs']");
    private final By adminSupportTab = By.xpath("//*[normalize-space(text())='Admin & support']");
    private final By manufacturingTab = By.xpath("//*[normalize-space(text())='Manufacturing & production']");
    private final By marketingTab = By.xpath("//*[normalize-space(text())='Marketing & development']");
    private final By agriculturalTab = By.xpath("//*[normalize-space(text())='Agricultural engineering']");
    private final By salesTab = By.xpath("//*[normalize-space(text())='Sales & supply']");

    // Job cards and View Details buttons
    private final By jobCards = By.xpath("//button[normalize-space(text())='View Details']/ancestor::div[contains(@class,'flex') or contains(@class,'card')][1]");

    private final By viewDetailsButtons =
            By.xpath("//a[contains(@href,'/Jobs/') and normalize-space()='View Details']");

    // Available jobs heading
    private final By jobsCountHeading =
            By.xpath("//*[contains(text(),'Available Jobs')]");

    // Message displayed when no jobs match the search criteria
    private final By noJobsMessage =
            By.xpath("//div[normalize-space()='No Jobs Found']");

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
    }

    public void searchFor(String keyword) {
        typeText(searchInput, keyword);
        click(searchButton);
    }

    public void filterByAllJobs() {
        click(allJobsTab);
    }

    public void filterByAdminSupport() {
        click(adminSupportTab);
    }

    public void filterByManufacturing() {
        click(manufacturingTab);
    }

    public void filterByMarketing() {
        click(marketingTab);
    }

    public void filterByAgricultural() {
        click(agriculturalTab);
    }

    public void filterBySales() {
        click(salesTab);
    }

    public int getJobsCount() {
        return findAll(viewDetailsButtons).size();
    }

    public void clickFirstJobViewDetails() {
        findAll(viewDetailsButtons).get(0).click();
    }

    public String getJobsCountHeadingText() {
        return getText(jobsCountHeading);
    }

    public boolean isNoJobsMessageDisplayed() {
        return isDisplayed(noJobsMessage);
    }
}
