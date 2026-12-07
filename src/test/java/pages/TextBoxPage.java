package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TextBoxPage {
    private static final String URL = "https://demoqa.com/text-box";
    private static final By FULL_NAME_INPUT = By.id("userName");
    private static final By EMAIL_INPUT = By.id("userEmail");
    private static final By CURRENT_ADDRESS_INPUT = By.id("currentAddress");
    private static final By PERMANENT_ADDRESS_INPUT = By.id("permanentAddress");
    private static final By SUBMIT_BUTTON = By.id("submit");
    private static final By OUTPUT_NAME = By.id("name");
    private static final By OUTPUT_EMAIL = By.id("email");
    private static final By OUTPUT_CURRENT_ADDRESS = By.cssSelector("#output #currentAddress");
    private static final By OUTPUT_PERMANENT_ADDRESS = By.cssSelector("#output #permanentAddress");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(FULL_NAME_INPUT));
    }

    public void submitForm(String fullName, String email, String currentAddress, String permanentAddress) {
        driver.findElement(FULL_NAME_INPUT).sendKeys(fullName);
        driver.findElement(EMAIL_INPUT).sendKeys(email);
        driver.findElement(CURRENT_ADDRESS_INPUT).sendKeys(currentAddress);
        driver.findElement(PERMANENT_ADDRESS_INPUT).sendKeys(permanentAddress);

        WebElement submit = wait.until(ExpectedConditions.presenceOfElementLocated(SUBMIT_BUTTON));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest', behavior: 'instant'});", submit);
        wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(OUTPUT_NAME));
    }

    public String getSubmittedName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(OUTPUT_NAME)).getText();
    }

    public String getSubmittedEmail() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(OUTPUT_EMAIL)).getText();
    }

    public String getSubmittedCurrentAddress() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(OUTPUT_CURRENT_ADDRESS)).getText();
    }

    public String getSubmittedPermanentAddress() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(OUTPUT_PERMANENT_ADDRESS)).getText();
    }
}
