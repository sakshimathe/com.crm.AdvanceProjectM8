package TestScript;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class usingConfiration extends baseClass {

    @Test
    public void searchProduct() {

        // enter product name
        driver.findElement(By.id("small-searchterms"))
              .sendKeys("computer");

        // click search button
        driver.findElement(By.cssSelector("input.button-1.search-box-button"))
              .click();
    }
}