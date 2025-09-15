import net.bytebuddy.build.Plugin;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

import javax.xml.crypto.dom.DOMCryptoContext;

public class LoginToLearningMaterial {

    WebDriver driver;

    @BeforeTest
    public void launchBrowser()
   {
       driver= new ChromeDriver();
    }

    @Test
    public void startBrowser() throws InterruptedException
    {
      driver.get("https://www.ndosiautomation.co.za/");
      driver.manage().window().maximize();
      Thread.sleep(500);
    }

    @Test(priority = 1)
    public void clickLearningMaterial() throws InterruptedException
    {
        driver.findElement(By.xpath("//button[@id='nav-btn-practice']")).click();
        Thread.sleep(500);
    }

    @Test(priority = 2)
    public void enterCredentials() throws InterruptedException
    {
     driver.findElement(By.xpath("//input[@id='login-email']")).sendKeys("ivy@gmail.com");
     driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys("ivymokoena");
     driver.findElement(By.xpath("//div[@id='login-card']/button")).click();
     Thread.sleep(5000);
    }

    @Test(priority = 3)
    public void purchaseDevice() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[contains(.,'API Testing')]"));
        driver.findElement(By.xpath("//span[contains(.,'Web Automation')]")).click();
        //Choose device
        driver.findElement(By.xpath("//select[@id='deviceType']")).click();
        driver.findElement(By.xpath("//select[@id='deviceType']")).sendKeys("Phone");
        driver.findElement(By.xpath("//select[@id='deviceType']")).click();
        //Choose brand
        driver.findElement(By.xpath("//select[@id='brand']")).click();
        driver.findElement(By.xpath("//select[@id='brand']")).sendKeys("Apple");
        driver.findElement(By.xpath("//select[@id='brand']")).click();
        //Choose storage
        driver.findElement(By.xpath("//div[@id='inventory-form-grid']/div[4]/div/label")).click();
        driver.findElement(By.xpath("//div[@id='inventory-form-grid']/div[4]/div/label")).sendKeys("64");
        driver.findElement(By.xpath("//div[@id='inventory-form-grid']/div[4]/div/label")).click();
        //Choose colour
        driver.findElement(By.xpath("//select[@id='color']")).click();
        driver.findElement(By.xpath("//select[@id='color']")).sendKeys("Gold");
        driver.findElement(By.xpath("//select[@id='color']")).click();
        //Enter quantity
        driver.findElement(By.xpath("//input[@id='quantity']")).click();
        driver.findElement(By.xpath("//input[@id='quantity']")).clear();
        driver.findElement(By.xpath("//input[@id='quantity']")).sendKeys("2");
        driver.findElement(By.xpath("//input[@id='quantity']")).click();
        //Enter delivery address
        driver.findElement(By.xpath("//input[@id='address']")).click();
        driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Kimbult");
        driver.findElement(By.xpath("//input[@id='address']")).click();
        //Click purchase
        driver.findElement(By.xpath("//button[@id='purchase-device-btn']")).click();

    }

    @Test(priority = 4)
    public void validatePurchase()
    {
        driver.findElement(By.xpath("//div[@id='purchase-success-toast']")).isDisplayed();
    }

    /* @Test(priority = 5)
    public void clearForm()
    {
        WebElement form = driver.findElement(By.id("inventory-form"));

        // Use JavaScript to reset the form
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].reset();", form);

        // Optional: small wait to observe result
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e)
        {

        }

    }

     */

    @Test(priority = 6)
    public void logout()
    {
        //scroll-up
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        jse.executeScript("window.scrollBy(0,-250)");
        //click logout
        driver.findElement(By.xpath("//button[@id='logout-button']")).click();
    }
    @AfterTest
    public void closeBrowser()
    {
       driver.close();
    }
}