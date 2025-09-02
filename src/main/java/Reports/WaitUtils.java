package Reports;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitUtils {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public WaitUtils(AppiumDriver driver, Duration duration) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(110)); // default timeout
    }

    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.presenceOfElementLocated((By) element));
    }

    public WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));

    }
   
    public boolean waitForInvisibility(SearchContext element) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated((By) element));
    }

    public boolean waitForTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

	
}



