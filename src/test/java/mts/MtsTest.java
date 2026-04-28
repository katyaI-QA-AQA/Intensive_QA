package mts;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private MtsPage mtsPage;

    @BeforeAll
    public static void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @BeforeEach
    void open() {
        driver.get("https://www.mts.by/");
        mtsPage = new MtsPage(driver);
        try {
            driver.findElement(By.id("cookie-agree")).click();
        } catch (Exception ignored) {
        }
    }

    @Test
    void testMtsBlock() {
        assertEquals("Онлайн пополнение без комиссии", mtsPage.getBlockTitleText());
        assertTrue(mtsPage.getLogosCount() > 0, "Логотипы не найдены");

        mtsPage.clickMoreInfo();
        assertTrue(driver.getCurrentUrl().contains("poryadok-oplaty-i-bezopasnost"));
        driver.navigate().back();

        mtsPage.selectTab("Услуги связи");
        assertTrue(mtsPage.getPlaceholder(mtsPage.phoneInput).contains("Номер телефона"));

        mtsPage.selectTab("Домашний интернет");
        assertTrue(mtsPage.getPlaceholder(mtsPage.internetInput).contains("Номер абонента"));

        mtsPage.selectTab("Рассрочка");
        assertTrue(mtsPage.getPlaceholder(mtsPage.instalmentInput).contains("Номер счета на 44"));

        mtsPage.selectTab("Задолженность");
        assertTrue(mtsPage.getPlaceholder(mtsPage.arrearsInput).contains("Номер счета на 2073"));

        mtsPage.selectTab("Услуги связи");
        mtsPage.fillPhoneAndSum("297777777", "10");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("payment-widget-iframe")));

        WebElement costElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".pay-description__cost span")));
        assertTrue(costElement.getText().contains("10.00"), "Сумма 10.00 не найдена во фрейме");

        WebElement phoneElement = driver.findElement(By.cssSelector(".pay-description__text"));
        assertTrue(phoneElement.getText().contains("375297777777"), "Номер телефона неверный");

        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Номер карты')]")).isDisplayed());
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Срок действия')]")).isDisplayed());
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'CVC')]")).isDisplayed());
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Имя и фамилия')]")).isDisplayed());

        WebElement payBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='submit']")));

        String btnText = payBtn.getText();
        assertTrue(btnText.contains("10.00"), "Сумма 10.00 не найдена на кнопке. Текст кнопки: " + btnText);

        int icons = driver.findElements(By.xpath("//img[@class='ng-star-inserted'] | //div[contains(@class,'brands')]//img")).size();
        assertTrue(icons > 0, "Иконки платежных систем не найдены");

        driver.switchTo().defaultContent();
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit(); // Закрывает все окна и завершает процесс драйвера
        }
    }
}