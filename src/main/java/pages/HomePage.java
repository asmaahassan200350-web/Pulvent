package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en";

    // Navigation
    private final By homeLink = By.cssSelector("a[href='/en']");
    private final By aboutUsLink = By.cssSelector("a[href='/en#about']");
    private final By servicesLink = By.cssSelector("a[href='/en#services']");
    private final By productsLink = By.xpath("//a[@href='/en/products' and normalize-space()='Products']");
    private final By blogLink = By.cssSelector("a[href='/en/blogs']");
    private final By careersLink = By.xpath("//a[@href='/en/Jobs' and normalize-space()='Careers']");
    private final By contactUsButton = By.cssSelector("a[href='/en/contactUs']");

    // Hero
    private final By logo = By.cssSelector("img[alt='ATRA']");
    private final By heroSection = By.xpath(
            "//section[.//h1[contains().,'From Trusted Sources To Your Market With Confidence')]]");
    private final By exploreProductsBtn = By.xpath(
            "//a[@href='/en/products' and normalize-space()='Explore our products']");

    // Main Sections
    private final By aboutSection = By.xpath("//h2[normalize-space()='About Us']");
    private final By servicesSection = By.id("services");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
    }

    // ================= Display =================

    public boolean isLogoDisplayed() {
        return isDisplayed(logo);
    }

    public boolean isHeroSectionDisplayed() {
        return isDisplayed(heroSection);
    }

    public boolean isAboutSectionDisplayed() {
        return isDisplayed(aboutSection);
    }

    public boolean isServicesSectionDisplayed() {
        return isDisplayed(servicesSection);
    }

    // ================= Click Actions =================

    public void clickAboutUs() {
        click(aboutUsLink);
    }

    public void clickServices() {
        click(servicesLink);
    }

    public void clickProducts() {
        click(productsLink);
    }

    public void clickBlog() {
        click(blogLink);
    }

    public void clickCareers() {
        click(careersLink);
    }

    public void clickContactUs() {
        click(contactUsButton);
    }

    public void clickExploreProducts() {
        click(exploreProductsBtn);
    }
}