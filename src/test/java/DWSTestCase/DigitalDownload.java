package DWSTestCase;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class DigitalDownload  extends baseClass{
	

	@Test(priority = 0, groups = "digitalDownload")
	public void digitalDownload() throws InterruptedException {

        driver.findElement(By.linkText("Digital downloads")).click();

        List<WebElement> allAddToCartButtons =
                driver.findElements(By.xpath("//input[@value='Add to cart']"));

        for (WebElement addBtn : allAddToCartButtons) {
            addBtn.click();
            Thread.sleep(1000);
        }
        List<WebElement> products = driver.findElements(By.xpath("//div[@class='product-item']"));

        double highestPrice = 0;
        String highestPriceProduct = "";
        for (WebElement product : products) {
            String productName = product.findElement(By.xpath(".//h2[@class='product-title']/a")).getText();

            String priceText = product.findElement(By.xpath(".//span[@class='price actual-price']")).getText();
            double price = Double.parseDouble(priceText);
            if (price > highestPrice) {
                highestPrice = price;
                highestPriceProduct = productName;
            }
        }        
        driver.findElement(By.linkText("Shopping cart")).click();
        List<WebElement> cartProducts =
                driver.findElements(By.xpath("//td[@class='product']/a"));
        for (int i = 0; i < cartProducts.size(); i++) {
            String cartProductName = cartProducts.get(i).getText();
            if (cartProductName.equals(highestPriceProduct)) {
                List<WebElement> removeCheckboxes = driver.findElements(By.name("removefromcart"));
                removeCheckboxes.get(i).click();
                break;
            }
        }
        driver.findElement(By.name("updatecart")).click();
        Thread.sleep(2000);
        List<WebElement> updatedProducts = driver.findElements(By.xpath("//td[@class='product']/a"));
        boolean productRemoved = true;
        for (WebElement updatedProduct : updatedProducts) {
            if (updatedProduct.getText().equals(highestPriceProduct)) {
                break;
            }
        }
        if (productRemoved) {
            System.out.println("Product removed successfully");
        } else {
            System.out.println("Product removal failed");
        }
    }

	
	@Test(priority = 1, groups = "hello")
	public void digitalDownloadDropDown() throws InterruptedException{

        driver.findElement(By.linkText("Digital downloads")).click();
        WebElement sortByDropdown = driver.findElement(By.id("products-orderby"));

        if (sortByDropdown.isEnabled()) {
            System.out.println("Sort By dropdown is enabled");
        } else {
            System.out.println("Sort By dropdown is disabled");
        }
        Select sortSelect = new Select(sortByDropdown);
        int sortCount = sortSelect.getOptions().size();
        for (int i = 0; i < sortCount; i++) {
        	sortByDropdown = driver.findElement(By.id("products-orderby"));
            sortSelect = new Select(sortByDropdown);
            String text = sortSelect.getOptions().get(i).getText();
            System.out.println("Sort By Option : " + text);
            sortSelect.selectByIndex(i);
        }
        WebElement viewAsDropdown = driver.findElement(By.id("products-viewmode"));
        if (viewAsDropdown.isEnabled()) {
            System.out.println("View As dropdown is enabled");
        } else {
            System.out.println("View As dropdown is disabled");
        }
        Select viewSelect = new Select(viewAsDropdown);
        List<WebElement> viewOptions = viewSelect.getOptions();
        for (int i = 0; i < viewOptions.size(); i++) {
            String text = viewOptions.get(i).getText();
            
            System.out.println("View As Option : " + text);
            viewSelect.selectByIndex(i);
        }
        WebElement displayDropdown = driver.findElement(By.id("products-pagesize"));
        if (displayDropdown.isEnabled()) {
            System.out.println("Display dropdown is enabled");
        } else {
            System.out.println("Display dropdown is disabled");
        }
        Select displaySelect = new Select(displayDropdown);
        int displayCount = displaySelect.getOptions().size();
        for (int i = 0; i < displayCount; i++) {
            displayDropdown = driver.findElement(By.id("products-pagesize"));
            displaySelect = new Select(displayDropdown);
            List<WebElement> displayOptions = displaySelect.getOptions();
            String text = displayOptions.get(i).getText();
            System.out.println("Display Option : " + text);
            displaySelect.selectByIndex(i);
        }
    }

}