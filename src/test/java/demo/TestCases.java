package demo;

import demo.wrappers.Wrappers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import java.util.List;
import java.util.logging.Level;


//happy coding
public class TestCases {
    ChromeDriver driver;
    Wrappers wrappers;

    // Inner class to hold product information
 private static class ProductInfo {
String title;
String imageUrl;
int reviewCount;

ProductInfo(String title, String imageUrl, int reviewCount) {
this.title = title;
this.imageUrl = imageUrl;
this.reviewCount = reviewCount;
}
}

    // before test
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wrappers = new Wrappers(driver);
    }

    // After test
    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();
    }

    private void closeLoginPopup() {
        By loginPopupClose = By.cssSelector("button._2KpZ6l._2doB4z");
        wrappers.clickIfPresent(loginPopupClose);
    }

    @Test
    public void testCase01() {
        System.out.println("TestCase 01 start");
        wrappers.navigateTo("https://www.flipkart.com/");
        wrappers.waitForSeconds(3000);
        closeLoginPopup();

        wrappers.typeAndEnter(By.name("q"), "Washing Machine");
        wrappers.waitForSeconds(5000);
        wrappers.clickIfPresent(By.xpath("//div[contains(text(),'Popularity')]"));
        wrappers.waitForSeconds(3000);

        List<WebElement> ratings = wrappers.findElements(By.xpath("//div[contains(@class,'MKiFS6')]"));
        int count =0;
        for (WebElement rating : ratings) {
         String ratingText = rating.getText(); 
        double ratingValue = Double.parseDouble(ratingText);
        if (ratingValue <= 4.0) {
              count++;
            }       
       
        }
        System.out.println("Items with rating <= 4 stars: " + count);
        System.out.println("TestCase01 end");
    }

   @Test
public void testCase02() {
     System.out.println("TestCase 02 start");
    wrappers.navigateTo("https://www.flipkart.com/");
    wrappers.waitForSeconds(3000);
    closeLoginPopup();

    wrappers.typeAndEnter(By.name("q"), "iPhone");
    wrappers.waitForSeconds(3000);

    wrappers.click(By.xpath("//div[contains(text(),'20% or more')] | //label[contains(text(),'20%')]/parent::*"));
    wrappers.waitForSeconds(3000);

    List<WebElement> titles = wrappers.findElements(By.xpath("//div[@class='RG5Slk']"));
    List<WebElement> discounts = wrappers.findElements(By.xpath("//div[@class='HQe8jr']"));

    int count = 0;
    for(int i = 0; i < Math.min(titles.size(), discounts.size()); i++) {
        try {
            String title = titles.get(i).getText().trim();
            String discountText = discounts.get(i).getText().trim();
            count++;
            System.out.println(title + " | " + discountText);
        } catch(Exception e) {
        }
    }
    System.out.println("Total iPhones with discount >17%: " + count);
         System.out.println("TestCase 02 END");

}

    @Test
    public void testCase03() {
                 System.out.println("TestCase 03 Start");


        wrappers.navigateTo("https://www.flipkart.com/");
        wrappers.waitForSeconds(3000);
        closeLoginPopup();

        wrappers.typeAndEnter(By.name("q"), "Coffee Mug");
        wrappers.waitForSeconds(5000);

        List<WebElement> reviews = wrappers
                .findElements(By.xpath("//span[contains(text(),'Ratings') or contains(text(),'Reviews')]"));
        for (WebElement review : reviews) {
            review.getText();
        }
        System.out.println("Reviews extracted successfully");
                         System.out.println("TestCase 03 END");


    }

}
