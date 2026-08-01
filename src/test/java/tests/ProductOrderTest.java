package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductOrderPage;

public class ProductOrderTest extends BaseTest {
    // === HAPPY PATH ===

    @Test
    public void openOrderModalFromProductOrderPage() {
        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        Assert.assertTrue(productDetail.isModalDisplayed(),
                "A modal titled 'Complete Product Order' should appear after clicking Order Now");
    }

    @Test
    public void closeOrderModalUsingCloseButton() {
        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        Assert.assertTrue(productDetail.isModalDisplayed(),
                "The modal should be visible first");

        productDetail.closeModal();

        Assert.assertFalse(productDetail.isModalDisplayed(),
                "The modal should close completely after clicking the X button");
    }

    // TODO: still need to confirm what the success message looks like after a
    // successful Submit (modal, toast, etc.) in order to add a full Happy Path test



    // === INVALID / NEGATIVE CASES ===

    @Test
    public void submitOrderWithEmptyRequiredFields() {
        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        productDetail.clickSubmit();

        Assert.assertTrue(productDetail.areAllRequiredErrorsDisplayed(),
                "'Name is required', 'Email is required', and 'Phone is required' " +
                        "should all appear when the three fields are empty");
    }

    /**
    // === BUG DOCUMENTATION TESTS ===
    // Same approach as the other documented bugs: the test fails on purpose
    // until someone fixes the site, then the assertion should be flipped.
    **/

    /** BUG #5: the Full Name field in the order modal accepts numbers only
     (e.g. "3333") and shows a green "valid" border - same bug pattern as
     Contact Us (BUG #1), just in a different place
     */
    @Test
    public void bugNameFieldAcceptsNumbersOnly() {
        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        productDetail.enterFullName("3333");

        Assert.assertTrue(productDetail.isNameErrorDisplayed(),
                "BUG #5: the name field accepted '3333' (numbers only) with no error message, " +
                        "it should reject this and require letters only");
    }

    /**
     *  BUG #4: the Phone Number field accepts letters mixed with digits
     *         (e.g. "01012ABC678") and shows a green "valid" border despite being
     *         an invalid phone number
     */
    @Test
    public void bugPhoneFieldAcceptsLettersMixedWithNumbers() {

        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        productDetail.enterPhone("01012ABC678");

        Assert.assertTrue(productDetail.isPhoneErrorDisplayed(),
                "BUG #4: the phone field accepted '01012ABC678' (contains letters) with no error message, " +
                        "it should reject any letters and accept digits only");
    }

    /**
       BUG #6: the Phone Number field accepts fewer than 8 digits
        (e.g. "1234567" - only 7 digits) with no error message, even though
          a valid Egyptian phone number needs 11 digits
     **/

    @Test
    public void bugPhoneFieldAcceptsLessThanEightDigits() {

        ProductOrderPage productDetail = new ProductOrderPage(driver);
        productDetail.openProduct("1");
        productDetail.clickOrderNow();

        productDetail.enterPhone("1234567");

        Assert.assertTrue(productDetail.isPhoneErrorDisplayed(),
                "BUG #6: the phone field accepted '1234567' (only 7 digits) with no error message, " +
                        "it should reject phone numbers shorter than a valid length");
    }
}
