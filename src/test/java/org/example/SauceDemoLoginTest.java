package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class SauceDemoLoginTest {

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String VALID_USERNAME = "standard_user";
    private static final String VALID_PASSWORD = "secret_sauce";
    private static final String INVALID_PASSWORD = "wrong_password";
    private static final String INVALID_LOGIN_ERROR =
            "Epic sadface: Username and password do not match any user in this service";

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");

        driver = new ChromeDriver(options);
        driver.get(BASE_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void loginBerhasilDenganKredensialValid() {
        driver.findElement(By.id("user-name")).sendKeys(VALID_USERNAME);
        driver.findElement(By.id("password")).sendKeys(VALID_PASSWORD);
        driver.findElement(By.id("login-button")).click();

        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.findElement(By.className("title")).getText();

        Assertions.assertTrue(currentUrl.contains("inventory.html"),
                "URL harus berpindah ke halaman inventory setelah login berhasil.");
        Assertions.assertEquals("Products", pageTitle,
                "Judul halaman setelah login harus Products.");
    }

    @Test
    void loginGagalDenganKredensialTidakValid() {
        driver.findElement(By.id("user-name")).sendKeys(VALID_USERNAME);
        driver.findElement(By.id("password")).sendKeys(INVALID_PASSWORD);
        driver.findElement(By.id("login-button")).click();

        String errorMessage = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        Assertions.assertEquals(INVALID_LOGIN_ERROR, errorMessage,
                "Pesan error login tidak sesuai ekspektasi.");
    }
}
