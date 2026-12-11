package hw6.pages.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

public enum WebDriverSingleton {

    INSTANCE;

    private WebDriver driver;
    private WebDriverWait wait;

    public void createdDriver(String browserName) {
        if ("CHROME".equalsIgnoreCase(browserName)) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            driver = new ChromeDriver(options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
    }

    public WebDriver getDriver() {
        if (driver == null) {
            createdDriver("chrome");
        }
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }
}
