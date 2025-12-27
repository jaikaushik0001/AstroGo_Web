 package org.example;

 import org.openqa.selenium.*;
 import org.openqa.selenium.chrome.ChromeDriver;
 import org.openqa.selenium.interactions.Actions;
 import org.testng.Assert;

 import java.time.Duration;
 import java.util.Set;

 //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static WebDriver driver;

    public static void main(String args[]) throws InterruptedException {

        // Creation of the browser driver
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        // Hitting the Astro Go web URL with environment authorization credentials
        driver.get("https://admin:67ZeVgqpIafw6OV@web.vr.ctrp-stag.stgbpkastro.com");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

        // Entering as a Guest
        WebElement guest = driver.findElement(By.xpath("//*[text()='Continue As Guest']"));
        Thread.sleep(5000);
        guest.click();

        // Clicking on the homepage rail card to get to details page
        WebElement card = driver.findElement(By.id("dcc645ab-bd69-402f-952a-0a4fe6494439-68b9668e88fe1741912318e6"));
        card.click();

        // Hovering over Add to watchlist button
        WebElement addtoWatchlist = driver.findElement(By.xpath("//div[contains(@class, 'hasBuyButton')]/div[3]/div[1]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(addtoWatchlist).perform();

        // Add to Watchlist tooltip text
        WebElement hover_atw = driver.findElement(By.xpath("//div[contains(@class, 'hasBuyButton')]/div[3]/div[2]"));
        String hoverTextAtw = hover_atw.getText();

        Thread.sleep(2000);

        // Trying to add to watchlist
        addtoWatchlist.click();
        Thread.sleep(2000);

        // Closing the login popup
        WebElement cross = driver.findElement(By.xpath("//div[contains(@class, 'modals-main display-block')]/div[1]/div[1]"));
        cross.click();

        // Opening more details on details page
        WebElement more = driver.findElement(By.xpath("//div[contains(@class, 'contentDetails-module__midSection--RqNIL')]/div[3]"));
        more.click();

        Thread.sleep(2000);;
        // Closing the more details page
        WebElement close_more = driver.findElement(By.xpath("//div[contains(@class, 'detailPageSynopsisModal-module__closeContainer--uNP2r')]"));
        close_more.click();

        // Clicking on the share button
        WebElement share = driver.findElement(By.xpath("//div[contains(@class, 'hasBuyButton')]/div[4]"));
        actions.moveToElement(share).perform();

        // Add to Watchlist tooltip text
        WebElement hover_share = driver.findElement(By.xpath("//div[contains(@class, 'hasBuyButton')]/div[4]/div[2]"));
        String hoverTextShare = hover_share.getText();
        share.click();

        // Clicking on twitter icon to share
        WebElement twitter = driver.findElement(By.xpath("//div[contains(@class, 'platform-list')]/button[2]"));
        twitter.click();

        // Waiting for the new window to get fully rendered
        try {
            // Adding a small sleep to allow redirection, this can be replaced with WebDriverWait
            Thread.sleep(3000); // Wait for 3 seconds (Adjust as needed)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Taking control to the newly opened window
        String originalWindow = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();

        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        String newTabUrl = driver.getCurrentUrl();

        // Test Case 1:
        try {
            Assert.assertTrue(newTabUrl.contains("x.com"));
            System.out.println("Test Case 1 Passed: Redirected URL is correct.");
        } catch (AssertionError e) {
            System.out.println("Test Case 1 Failed: Redirected URL is incorrect.");
        }

        // Test Case 2:
        try {
            Assert.assertEquals(hoverTextAtw,"Add To Watchlist");
            System.out.println("Test Case 2 Passed: Add to Watchlist tooltip text matches the expected");
        } catch (AssertionError e) {
            System.out.println("Test Case 2 Failed: Add to Watchlist tooltip text doesn't match the expected");
        }

        // Test Case 3:
        try {
            Assert.assertEquals(hoverTextShare,"Share");
            System.out.println("Test Case 3 Passed: Share button tooltip text matches the expected");
        } catch (AssertionError e) {
            System.out.println("Test Case 3 Failed: Share button tooltip text doesn't match the expected");
        }

        try {
            Assert.assertEquals(hoverTextShare,"Share");
            System.out.println("Test Case 3 Passed: Share button tooltip text matches the expected");
        } catch (AssertionError e) {
            System.out.println("Test Case 3 Failed: Share button tooltip text doesn't match the expected");
        }

        try {
            Assert.assertEquals(hoverTextAtw,"Add To Watchlist");
            System.out.println("Test Case 2 Passed: Add to Watchlist tooltip text matches the expected");
        } catch (AssertionError e) {
            System.out.println("Test Case 2 Failed: Add to Watchlist tooltip text doesn't match the expected");
        }

        driver.quit();
    }
}