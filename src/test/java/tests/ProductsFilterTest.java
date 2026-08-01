package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class ProductsFilterTest extends BaseTest {

    // ==========================================================
    // HAPPY PATH TESTS
    // ==========================================================

    @Test
    public void productsPageLoadsWithProducts() {

        ProductsPage products = new ProductsPage(driver);
        products.open();

        int productsCount = products.getProductsCount();

        Assert.assertTrue(productsCount > 0,
                "Expected products to be displayed, but no products were found.");
    }

    @Test
    public void applyPackageSizeFilter() {

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkPackageSize("Over 20 kg/L");

        Assert.assertTrue(products.isCheckboxSelected("Over 20 kg/L"),
                "The Package Size checkbox should be selected.");
    }

    @Test
    public void applyProductTypeFilter() {

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkProductType("Granular");

        Assert.assertTrue(products.isCheckboxSelected("Granular"),
                "The Product Type checkbox should be selected.");
    }

    @Test
    public void cancelSpecificFilterGroup() {

        // Verify that Cancel clears only its own filter group.

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkPackageSize("Over 20 kg/L");
        products.checkProductType("Granular");

        products.cancelPackageSizeFilter();

        Assert.assertFalse(products.isCheckboxSelected("Over 20 kg/L"),
                "Package Size filter should be cleared.");

        Assert.assertTrue(products.isCheckboxSelected("Granular"),
                "Product Type filter should remain selected.");
    }

    // ==========================================================
    // EDGE CASE TESTS
    // ==========================================================

    @Test
    public void applyMultipleFiltersTogether() {

        // Verify that multiple filters from different groups can be selected together.

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkPackageSize("Over 20 kg/L");
        products.checkCategory("Category 1");
        products.checkProductType("Granular");

        Assert.assertTrue(products.isCheckboxSelected("Over 20 kg/L"));
        Assert.assertTrue(products.isCheckboxSelected("Category 1"));
        Assert.assertTrue(products.isCheckboxSelected("Granular"));

        // TODO: Verify that the filtered products match the selected filters.
    }

    @Test
    public void searchWithNonExistentKeyword() {

        // Search using a keyword that does not exist.

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.searchFor("xyzNonExistentProduct123");

        // TODO: Verify the "No Products Found" message or zero product results.
    }

    @Test
    public void clearAllRemovesAllSelectedFilters() {

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkPackageSize("Over 20 kg/L");
        products.checkCategory("Category 1");
        products.checkProductType("Granular");

        products.clickClearAll();

        Assert.assertFalse(products.isCheckboxSelected("Over 20 kg/L"),
                "Package Size filter should be cleared.");

        Assert.assertFalse(products.isCheckboxSelected("Category 1"),
                "Category filter should be cleared.");

        Assert.assertFalse(products.isCheckboxSelected("Granular"),
                "Product Type filter should be cleared.");
    }

    @Test
    public void cancelProductTypeFilterOnly() {

        // Verify that Cancel clears only the Product Type filter.

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkPackageSize("Over 20 kg/L");
        products.checkProductType("Granular");

        products.cancelProductTypeFilter();

        Assert.assertFalse(products.isCheckboxSelected("Granular"),
                "Product Type filter should be cleared.");

        Assert.assertTrue(products.isCheckboxSelected("Over 20 kg/L"),
                "Package Size filter should remain selected.");
    }

    @Test
    public void cancelCategoryFilterOnly() {

        // Verify that Cancel clears only the Category filter.

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.checkCategory("Category 1");
        products.checkProductType("Granular");

        products.cancelCategoriesFilter();

        Assert.assertFalse(products.isCheckboxSelected("Category 1"),
                "Category filter should be cleared.");

        Assert.assertTrue(products.isCheckboxSelected("Granular"),
                "Product Type filter should remain selected.");
    }

    @Test
    public void clearAllAfterSearchAndFilters() {

        ProductsPage products = new ProductsPage(driver);
        products.open();

        products.searchFor("Granular");
        products.checkPackageSize("Over 20 kg/L");
        products.checkProductType("Granular");

        products.clickClearAll();

        Assert.assertFalse(products.isCheckboxSelected("Over 20 kg/L"),
                "Package Size filter should be cleared.");

        Assert.assertFalse(products.isCheckboxSelected("Granular"),
                "Product Type filter should be cleared.");

    }
}