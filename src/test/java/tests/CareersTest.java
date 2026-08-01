package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CareersPage;

public class CareersTest extends BaseTest {
    @Test
    public void openCareersPage() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        Assert.assertTrue(
                careers.getCurrentUrl().contains("/Jobs"),
                "Careers page should open successfully."
        );
    }

    @Test
    public void verifyJobsAreDisplayed() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        Assert.assertTrue(
                careers.getJobsCount() > 0,
                "At least one job should be displayed."
        );
    }
    @Test
    public void searchForJob() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        careers.searchFor("job 1");

        Assert.assertTrue(
                careers.getJobsCount() > 0,
                "Search should return matching jobs."
        );
    }

    @Test
    public void navigateToJobDetails() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        careers.clickFirstJobViewDetails();

        careers.waitForUrlContains("/Jobs/");

        Assert.assertTrue(
                careers.getCurrentUrl().contains("/Jobs/"),
                "User should navigate to Job Details page."
        );
    }

    @Test
    public void searchForNonExistingJob() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        careers.searchFor("xxxxxxxx");

        Assert.assertTrue(
                careers.isNoJobsMessageDisplayed(),
                "No Jobs Found message should be displayed."
        );
    }

    @Test
    public void returnToCareersPageAfterOpeningJobDetails() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        careers.clickFirstJobViewDetails();
        careers.waitForUrlContains("/Jobs/");

        driver.navigate().back();

        careers.waitForUrlContains("/Jobs");

        Assert.assertTrue(
                careers.getCurrentUrl().endsWith("/Jobs"),
                "User should return to the Careers page after clicking the browser Back button."
        );

        Assert.assertTrue(
                careers.getJobsCount() > 0,
                "Jobs should still be displayed after returning to the Careers page."
        );
    }
}
