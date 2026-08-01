package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;

public class ContactUsFormTest extends BaseTest {

    // HAPPY PATH TEST
    @Test
    public void submitValidContactForm() {

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.fillForm(
                "Sara Ahmed",
                "01012345678",
                "sara.ahmed@test.com",
                "Product Inquiry",
                "This is a test note from automation script."
        );


        contactUs.clickSend();

        Assert.assertTrue(
                contactUs.isSuccessMessageDisplayed(),
                "Success message should be displayed after submitting the form successfully."
        );
    }

    // INVALID / NEGATIVE CASES

    @Test
    public void submitFormWithInvalidEmailFormat() {

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterEmail("invalid-email-format");

        Assert.assertFalse(
                contactUs.isEmailFieldValid(),
                "Browser should consider this email invalid because it does not contain @."
        );
    }

    @Test
    public void submitFormWithEmptyRequiredFields() {

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        // Click Send without filling any fields.
        contactUs.clickSend();

        Assert.assertTrue(
                contactUs.isErrorMessageDisplayed(),
                "Required field validation messages should be displayed for empty fields."
        );
    }

    @Test
    public void submitFormWithOnlyNameFilled() {

        // Verify that the form cannot be submitted when only the name field is filled.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterFullName("Sara Ahmed");
        contactUs.clickSend();

        Assert.assertTrue(
                contactUs.isErrorMessageDisplayed(),
                "Validation messages should be displayed for remaining empty fields."
        );

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "Form should not be submitted successfully while required fields are empty."
        );
    }

    // ==========================================================
    // EDGE CASES
    // ==========================================================

    @Test
    public void submitFormWithWhitespaceOnlyInName() {

        // Verify behavior when the name contains only spaces.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.fillForm(
                "   ",
                "01012345678",
                "sara.ahmed@test.com",
                "Product Inquiry",
                "Test note"
        );

        contactUs.clickSend();

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "Form should not be submitted when the name contains only spaces."
        );
    }

    @Test
    public void submitFormWithVeryLongTextInNotes() {

        // Verify that the form handles a very long notes field without crashing.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        String longText = "A".repeat(1000);

        contactUs.fillForm(
                "Sara Ahmed",
                "01012345678",
                "sara.ahmed@test.com",
                "Product Inquiry",
                longText
        );

        contactUs.clickSend();

        Assert.assertTrue(
                contactUs.isSuccessMessageDisplayed(),
                "Form should accept long notes without errors."
        );
    }

    @Test
    public void submitFormWithEmailMissingDomain() {

        // Verify HTML5 email validation for an email without a domain.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterEmail("sara@");

        Assert.assertFalse(
                contactUs.isEmailFieldValid(),
                "Browser should consider this email invalid because the domain is missing."
        );
    }

    @Test
    public void submitFormWithOnlyNameEmpty() {

        // Observed behavior: when only the name field is empty,
        // the application displays a "Failed to send message" toast.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterPhone("01012345678");
        contactUs.enterEmail("sara.ahmed@test.com");
        contactUs.enterInquiry("Product Inquiry");
        contactUs.enterNotes("Test note");

        contactUs.clickSend();

        Assert.assertTrue(
                contactUs.isSendFailedToastDisplayed(),
                "Failed to send message toast should be displayed when name is empty."
        );

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "Form should not be submitted successfully when name is empty."
        );
    }

    @Test
    public void onlyNameAndEmailShowRequiredValidation() {

        // Verify the number of required field validation messages.
        // Current behavior: only Full Name and Email fields display required validation.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.clickSend();

        Assert.assertEquals(
                contactUs.getRequiredFieldErrorsCount(),
                2,
                "Only two required validation messages should appear (Full Name and Email)."
        );
    }

    // ==========================================================
    // BUG DOCUMENTATION TESTS
    //
    // These tests document observed issues.
    // They are expected to fail until the bugs are fixed.
    // After fixing the bugs, the assertions should be updated.
    // ==========================================================

    @Test
    public void bugPhoneFieldHasNoRequiredValidation() {

        // BUG #3:
        // Phone field does not show required validation when left empty.
        // The form can be submitted without providing a phone number.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterFullName("Sara Ahmed");
        contactUs.enterEmail("sara.ahmed@test.com");
        contactUs.enterInquiry("Product Inquiry");
        contactUs.enterNotes("Test note");

        contactUs.clickSend();

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "BUG #3: Form should not be submitted without a phone number."
        );
    }

    @Test
    public void bugNameFieldAcceptsNumbers() {

        // BUG #1:
        // Name field accepts numbers although it should accept letters only.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterFullName("12345");
        contactUs.enterPhone("01012345678");
        contactUs.enterEmail("sara.ahmed@test.com");
        contactUs.enterInquiry("Product Inquiry");
        contactUs.enterNotes("Test note");

        contactUs.clickSend();

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "BUG #1: Name field should reject numeric-only values."
        );
    }

    @Test
    public void bugPhoneFieldAcceptsAnyDigitCount() {

        // BUG #2:
        // Phone field accepts any number of digits, even invalid lengths.

        ContactUsPage contactUs = new ContactUsPage(driver);
        contactUs.open();

        contactUs.enterFullName("Sara Ahmed");
        contactUs.enterPhone("444");
        contactUs.enterEmail("sara.ahmed@test.com");
        contactUs.enterInquiry("Product Inquiry");
        contactUs.enterNotes("Test note");

        contactUs.clickSend();

        Assert.assertFalse(
                contactUs.isSuccessMessageDisplayed(),
                "BUG #2: Phone field should reject invalid phone number lengths."
        );
    }
}