package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ApplyJobPage;

import java.io.File;

public class ApplyJobFormTest extends BaseTest {

    private String getDummyCvPath() {
        File file = new File("src/test/resources/testdata/dummy_cv.pdf");
        return file.getAbsolutePath();
    }

    @Test
    public void submitFormWithoutJobIdInUrlShouldNotSubmit() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.fillForm(
                "Sara Ahmed",
                "sara.ahmed@test.com",
                "01012345678",
                "10000",
                getDummyCvPath()
        );

        applyJob.clickSubmit();

        Assert.assertFalse(
                applyJob.isSuccessMessageDisplayed(),
                "Application should not be submitted without jobId."
        );
    }

    @Test
    public void submitJobApplicationSuccessfully() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);

        applyJob.open(1);

        applyJob.fillForm(
                "Sara Ahmed",
                "sara.ahmed@test.com",
                "01012345678",
                "10000",
                getDummyCvPath()
        );

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isSuccessMessageDisplayed(),
                "Application should be submitted successfully."
        );
    }

    @Test
    public void submitFormWithEmptyRequiredFields() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.areAllRequiredErrorsDisplayed(),
                "All required field validation messages should be displayed."
        );
    }

    @Test
    public void submitFormWithoutUploadingCv() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("10000");

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isCvErrorDisplayed(),
                "CV validation message should be displayed."
        );

        Assert.assertFalse(
                applyJob.isSuccessMessageDisplayed(),
                "Application should not be submitted without uploading a CV."
        );
    }

    @Test
    public void submitFormWithNonNumericSalary() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("abcde");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        // فعلي الـ Assertion بعد التأكد من السلوك الحقيقي
    }

    @Test
    public void submitFormWithNegativeSalary() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("-5000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        // فعلي الـ Assertion بعد التأكد من السلوك الحقيقي
    }

    @Test
    public void bugPhoneFieldAcceptsAnyDigitCount() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open();

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("444");
        applyJob.enterExpectedSalary("10000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertFalse(
                applyJob.isSuccessMessageDisplayed(),
                "Form should not accept invalid phone numbers."
        );
    }

    @Test
    public void verifyJobIdExistsInUrl() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);

        applyJob.open(1);

        Assert.assertTrue(
                applyJob.hasJobIdInUrl(),
                "URL should contain the jobId parameter."
        );
    }

    @Test
    public void submitFormWithoutFullName() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("10000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isFullNameErrorDisplayed(),
                "Full Name validation message should be displayed."
        );

        Assert.assertFalse(applyJob.isSuccessMessageDisplayed());
    }

    @Test
    public void submitFormWithoutEmail() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("10000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isEmailErrorDisplayed(),
                "Email validation message should be displayed."
        );

        Assert.assertFalse(applyJob.isSuccessMessageDisplayed());
    }

    @Test
    public void submitFormWithoutPhone() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterExpectedSalary("10000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isPhoneErrorDisplayed(),
                "Phone validation message should be displayed."
        );

        Assert.assertFalse(applyJob.isSuccessMessageDisplayed());
    }

    @Test
    public void submitFormWithoutSalary() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara.ahmed@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertTrue(
                applyJob.isSalaryErrorDisplayed(),
                "Expected Salary validation message should be displayed."
        );

        Assert.assertFalse(applyJob.isSuccessMessageDisplayed());
    }

    @Test
    public void submitFormWithInvalidEmail() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.fillForm(
                "Sara Ahmed",
                "sara.com",
                "01012345678",
                "10000",
                getDummyCvPath()
        );

        applyJob.clickSubmit();

        Assert.assertFalse(
                applyJob.isSuccessMessageDisplayed(),
                "Application should not be submitted with an invalid email address."
        );
    }

    @Test
    public void submitFormWithLettersInPhone() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara@test.com");
        applyJob.enterPhone("01012ABC678");
        applyJob.enterExpectedSalary("10000");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        Assert.assertFalse(
                applyJob.isSuccessMessageDisplayed(),
                "Application should not accept letters in the phone number."
        );
    }

    @Test
    public void submitFormWithZeroSalary() {

        ApplyJobPage applyJob = new ApplyJobPage(driver);
        applyJob.open(1);

        applyJob.enterFullName("Sara Ahmed");
        applyJob.enterEmail("sara@test.com");
        applyJob.enterPhone("01012345678");
        applyJob.enterExpectedSalary("0");
        applyJob.uploadCv(getDummyCvPath());

        applyJob.clickSubmit();

        // Verify the expected behavior of zero salary.
    }
}
