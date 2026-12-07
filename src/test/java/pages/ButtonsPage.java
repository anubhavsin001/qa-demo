package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class ButtonsPage {
    private static final String URL = "https://demoqa.com/buttons";
    private static final By DOUBLE_CLICK_BUTTON = By.id("doubleClickBtn");
    private static final By RIGHT_CLICK_BUTTON = By.id("rightClickBtn");
    private static final By DYNAMIC_CLICK_BUTTON = By.xpath("//button[normalize-space()='Click Me']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ButtonsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(DOUBLE_CLICK_BUTTON));
        waitForStablePosition(DOUBLE_CLICK_BUTTON);
    }

    public String doubleClickButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(DOUBLE_CLICK_BUTTON));
        new Actions(driver).doubleClick(button).perform();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage"))).getText();
    }

    public String rightClickButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(RIGHT_CLICK_BUTTON));
        new Actions(driver).contextClick(button).perform();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage"))).getText();
    }

    public String clickDynamicButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(DYNAMIC_CLICK_BUTTON));
        button.click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dynamicClickMessage"))).getText();
    }

    private void waitForStablePosition(By locator) {
        AtomicReference<Rectangle> previousPosition = new AtomicReference<>();
        AtomicInteger stableSamples = new AtomicInteger();
        WebDriverWait layoutWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        layoutWait.pollingEvery(Duration.ofMillis(200));
        layoutWait.until(currentDriver -> {
            Rectangle currentPosition = currentDriver.findElement(locator).getRect();
            Rectangle previous = previousPosition.getAndSet(currentPosition);
            if (currentPosition.equals(previous)) {
                return stableSamples.incrementAndGet() >= 3;
            }
            stableSamples.set(0);
            return false;
        });
    }
}
