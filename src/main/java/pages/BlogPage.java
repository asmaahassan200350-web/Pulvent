package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BlogPage extends BasePage {

    public static final String URL = "https://atra-trading.pulvent.com/en/blogs";

    private final By searchInput = By.cssSelector("input[placeholder='Search']");
    private final By searchButton = By.xpath("//button[normalize-space(text())='Search']");

    private final By allArticlesTab = By.xpath("//*[normalize-space(text())='All Articles']");
    private final By modernAgricultureTab = By.xpath("//*[normalize-space(text())='Modern agriculture']");
    private final By manufacturingPackagingTab = By.xpath("//*[normalize-space(text())='Manufacturing & packaging']");
    private final By importSupplyTab = By.xpath("//*[normalize-space(text())='Import & supply']");
    private final By tipsForFarmersTab = By.xpath("//*[normalize-space(text())='Tips for farmers']");

    private final By blogCards = By.cssSelector("article, [class*='blog-card'], [class*='BlogCard']");

    public BlogPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open(URL);
    }

    public void searchFor(String keyword) {
        typeText(searchInput, keyword);
        click(searchButton);
    }

    public void filterByAllArticles() {
        click(allArticlesTab);
    }

    public void filterByModernAgriculture() {
        click(modernAgricultureTab);
    }

    public void filterByManufacturingPackaging() {
        click(manufacturingPackagingTab);
    }

    public void filterByImportSupply() {
        click(importSupplyTab);
    }

    public void filterByTipsForFarmers() {
        click(tipsForFarmersTab);
    }

    public int getBlogPostsCount() {
        return findAll(blogCards).size();
    }
}
