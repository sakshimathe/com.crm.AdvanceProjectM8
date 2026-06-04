package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.crm.BaseClass.baseClass;

public class Sorting extends baseClass {

    @Test
    public void sort() throws InterruptedException {

        // Click Digital Downloads
        driver.findElement(By.linkText("Digital downloads")).click();

        Thread.sleep(2000);

        // SORT BY
        for (int i = 0; i < new Select(
                driver.findElement(By.id("products-orderby")))
                .getOptions().size(); i++) {

            WebElement sort = driver.findElement(
                    By.id("products-orderby"));

            Select s1 = new Select(sort);

            String text = s1.getOptions().get(i).getText();

            s1.selectByIndex(i);

            System.out.println("Sort By : " + text);

            Thread.sleep(2000);
        }

        // VIEW AS
        for (int i = 0; i < new Select(
                driver.findElement(By.id("products-viewmode")))
                .getOptions().size(); i++) {

            WebElement view = driver.findElement(
                    By.id("products-viewmode"));

            Select s2 = new Select(view);

            String text = s2.getOptions().get(i).getText();

            s2.selectByIndex(i);

            System.out.println("View As : " + text);

            Thread.sleep(2000);
        }

        // DISPLAY
        for (int i = 0; i < new Select(
                driver.findElement(By.id("products-pagesize")))
                .getOptions().size(); i++) {

            WebElement display = driver.findElement(
                    By.id("products-pagesize"));

            Select s3 = new Select(display);

            String text = s3.getOptions().get(i).getText();

            s3.selectByIndex(i);

            System.out.println("Display : " + text);

            Thread.sleep(2000);
        }
    }
}