package mts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MtsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By blockTitle = By.xpath("//div[@class='pay__wrapper']/h2");
    private final By logos = By.xpath("//div[@class='pay__partners']//img");
    private final By moreInfoLink = By.linkText("Подробнее о сервисе");

    private final By dropdown = By.className("select__header");
    private final String tabXpath = "//ul[@class='select__list']//li[contains(.,'%s')]";

    public final By phoneInput = By.id("connection-phone");
    public final By internetInput = By.id("internet-phone");
    public final By instalmentInput = By.id("score-instalment"); // Исправлено на 1 'l'
    public final By arrearsInput = By.id("score-arrears");

    public MtsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getBlockTitleText() {
        return driver.findElement(blockTitle).getText().replace("\n", " ").trim();
    }

    public int getLogosCount() {
        return driver.findElements(logos).size();
    }

    public void clickMoreInfo() {
        driver.findElement(moreInfoLink).click();
    }

    public void selectTab(String tabName) {
        driver.findElement(dropdown).click();
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(String.format(tabXpath, tabName))));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    public String getPlaceholder(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("placeholder");
    }

    public void fillPhoneAndSum(String phone, String sum) {
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(By.id("connection-sum")).sendKeys(sum);
        driver.findElement(By.cssSelector("#pay-connection button[type='submit']")).click();
    }
}
