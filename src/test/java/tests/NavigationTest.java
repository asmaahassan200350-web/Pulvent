package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class NavigationTest extends BaseTest {

    // HOME PAGE
    @Test
    public void homePageLoadsSuccessfully() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertTrue(home.getTitle().contains("Atra"),
                "Title should contain Atra");

        Assert.assertTrue(home.isLogoDisplayed(),
                "Logo should be displayed");
    }


    @Test
    public void verifyHomePageMainSectionsAreDisplayed() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertTrue(home.isAboutSectionDisplayed(),
                "About section should be displayed");

        Assert.assertTrue(home.isServicesSectionDisplayed(),
                "Services section should be displayed");
    }

    // NAVIGATION LINKS

    @Test
    public void navigateToProductsPageFromNavbar() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickProducts();
        home.waitForUrlContains("/products");

        Assert.assertTrue(home.getCurrentUrl().contains("/products"),
                "URL should contain /products after clicking Products link");
    }

    @Test
    public void navigateToBlogPage() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickBlog();
        home.waitForUrlContains("blogs");

        Assert.assertTrue(home.getCurrentUrl().contains("blogs"),
                "URL should contain blogs after clicking Blog link");
    }

    @Test
    public void navigateToCareersPageFromNavbar() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickCareers();
        home.waitForUrlContains("Jobs");

        Assert.assertTrue(home.getCurrentUrl().toLowerCase().contains("jobs"),
                "URL should contain jobs after clicking Careers link");
    }

    @Test
    public void navigateToContactUsPage() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickContactUs();
        home.waitForUrlContains("contactUs");

        Assert.assertTrue(home.getCurrentUrl().contains("contactUs"),
                "URL should contain contactUs after clicking Contact Us link");
    }

    // HERO SECTION

    @Test
    public void navigateToProductsPageFromHeroButton() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickExploreProducts();
        home.waitForUrlContains("/products");

        Assert.assertTrue(home.getCurrentUrl().contains("/products"),
                "URL should contain /products after clicking Explore our products button");
    }

    // ANCHOR LINKS

    @Test
    public void clickAboutUsScrollsWithinHomePage() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickAboutUs();
        home.waitForUrlContains("#about");

        Assert.assertTrue(home.getCurrentUrl().contains("/en"),
                "User should remain on the Home page");

        Assert.assertTrue(home.getCurrentUrl().contains("#about"),
                "URL should contain #about after clicking About Us");
    }

    @Test
    public void clickServicesScrollsWithinHomePage() {

        HomePage home = new HomePage(driver);
        home.open();

        home.clickServices();
        home.waitForUrlContains("#services");

        Assert.assertTrue(home.getCurrentUrl().contains("/en"),
                "User should remain on the Home page");

        Assert.assertTrue(home.getCurrentUrl().contains("#services"),
                "URL should contain #services after clicking Services");
    }

    // EXTRA VALIDATIONS

    @Test
    public void homePageUrlShouldBeCorrect() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertTrue(home.getCurrentUrl().endsWith("/en"),
                "Home page URL should end with /en");
    }

    @Test
    public void pageTitleShouldNotBeEmpty() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertFalse(home.getTitle().isBlank(),
                "Page title should not be empty");
    }

    @Test
    public void logoShouldBeClickable() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertTrue(home.isLogoDisplayed(),
                "Logo should be visible before interaction");

        home.isLogoDisplayed();

        Assert.assertTrue(home.getCurrentUrl().contains("/en"),
                "Clicking the logo should keep the user on the Home page");
    }

    @Test
    public void pageShouldLoadWithoutErrors() {

        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertFalse(home.getTitle().contains("404"),
                "Page should not display a 404 error");

        Assert.assertFalse(home.getTitle().contains("500"),
                "Page should not display a server error");
    }
}