package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddRemoveFromDigitalDownload {

	public static void main(String[] args) throws InterruptedException {

		// Launch browser
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open website
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		// Click on Digital downloads
		driver.findElement(By.linkText("Digital downloads")).click();
		Thread.sleep(2000);

		// Get all products
		List<WebElement> products = driver.findElements(By.xpath("//div[@class='item-box']"));

		double highestPrice = 0;
		String highestPriceProduct = "";

		// Find highest price product
		for (WebElement product : products) {

			String productName = product
					.findElement(By.xpath(".//h2[@class='product-title']/a"))
					.getText();

			String priceText = product
					.findElement(By.xpath(".//span[@class='price actual-price']"))
					.getText();

			double price = Double.parseDouble(priceText);

			if (price > highestPrice) {
				highestPrice = price;
				highestPriceProduct = productName;
			}
		}

		System.out.println("Highest Price Product : " + highestPriceProduct);
		System.out.println("Price : " + highestPrice);

		// Add highest price product to cart
		for (WebElement product : products) {

			String productName = product
					.findElement(By.xpath(".//h2[@class='product-title']/a"))
					.getText();

			if (productName.equals(highestPriceProduct)) {

				product.findElement(By.xpath(".//input[@value='Add to cart']"))
						.click();

				break;
			}
		}

		Thread.sleep(2000);

		// Open shopping cart
		driver.findElement(By.linkText("Shopping cart")).click();

		// Get cart products
		List<WebElement> cartProducts = driver.findElements(
				By.xpath("//td[@class='product']/a"));

		// Remove highest price product
		for (int i = 0; i < cartProducts.size(); i++) {

			String cartProductName = cartProducts.get(i).getText();

			if (cartProductName.equals(highestPriceProduct)) {

				List<WebElement> removeCheckboxes = driver.findElements(
						By.name("removefromcart"));

				removeCheckboxes.get(i).click();

				break;
			}
		}

		// Update cart
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);

		// Verify product removed
		List<WebElement> updatedProducts = driver.findElements(
				By.xpath("//td[@class='product']/a"));

		boolean productRemoved = true;

		for (WebElement updatedProduct : updatedProducts) {

			if (updatedProduct.getText().equals(highestPriceProduct)) {

				productRemoved = false;
				break;
			}
		}

		// Print result
		if (productRemoved) {
			System.out.println("Product removed successfully");
		} else {
			System.out.println("Product removal failed");
		}

		// Close browser
		driver.quit();
	}
}