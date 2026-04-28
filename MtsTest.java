package aston.mts;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setupDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeEach
    void openPage() {
        driver.get("https://www.mts.by/");
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("cookie-agree")));
            cookieBtn.click();
        } catch (Exception e) {
        }
    }

    @Test
    void checkBlockTitle() {
        WebElement title = driver.findElement(By.xpath("//div[@class='pay__wrapper']/h2"));
        String actualTitle = title.getText().replace("\n", " ").trim();
        assertEquals("Онлайн пополнение без комиссии", actualTitle);
    }

    @Test
    void checkLogos() {
        List<WebElement> logos = driver.findElements(By.xpath("//div[@class='pay__partners']//img"));
        assertTrue(logos.size() > 0, "Логотипы не найдены");
    }

    @Test
    void checkLinkMoreInfo() {
        WebElement link = driver.findElement(By.linkText("Подробнее о сервисе"));
        link.click();
        assertTrue(driver.getCurrentUrl().contains("poryadok-oplaty-i-bezopasnost"));
    }

    @Test
    void checkFormAndButton() {
        driver.findElement(By.id("connection-phone")).sendKeys("297777777");
        driver.findElement(By.id("connection-sum")).sendKeys("10");

        WebElement button = driver.findElement(By.xpath("//button[text()='Продолжить']"));
        assertTrue(button.isDisplayed());
        button.click();
    }

    @AfterAll
    public static void quit() {
        if (driver != null) {
            driver.quit();
        }
    }
}