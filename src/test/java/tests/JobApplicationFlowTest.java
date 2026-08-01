package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ApplyJobPage;
import pages.CareersPage;
import pages.JobDetailPage;

import java.io.File;

public class JobApplicationFlowTest extends BaseTest {

    private String getDummyCvPath() {
        File file = new File("src/test/resources/testdata/dummy_cv.pdf");
        return file.getAbsolutePath();
    }

    @Test
    public void navigateFromCareersToApplyJobFormWithCorrectJobId() {

        CareersPage careers = new CareersPage(driver);
        careers.open();

        Assert.assertTrue(
                careers.getJobsCount() > 0,
                "At least one job should be displayed."
        );

        careers.clickFirstJobViewDetails();

        JobDetailPage jobDetail = new JobDetailPage(driver);

        jobDetail.waitForUrlContains("/Jobs/");

        Assert.assertTrue(
                jobDetail.isCompanyNameDisplayed(),
                "Company name should be displayed."
        );

        jobDetail.clickApplyNow();

        ApplyJobPage applyJob = new ApplyJobPage(driver);

        applyJob.waitForUrlContains("applyJob");

        Assert.assertTrue(
                applyJob.hasJobIdInUrl(),
                "The URL should contain jobId."
        );
    }

}

