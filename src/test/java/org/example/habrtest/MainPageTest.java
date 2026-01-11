package org.example.habrtest;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import java.time.Duration;

public class MainPageTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://habr.com/ru/all/");
    }

    @Test
    public void testSearchJava() {

        WebElement searchIcon = driver.findElement(By.cssSelector(".tm-header-user-menu__search"));
        searchIcon.click();

        WebElement searchInput = driver.findElement(By.cssSelector(".tm-input-text-decorated__input"));

        searchInput.sendKeys("Java");
        searchInput.sendKeys(Keys.ENTER);

        boolean hasResults = !driver.findElements(By.cssSelector("article.tm-articles-list__item")).isEmpty();
        Assertions.assertTrue(hasResults, "Ничего нет");
    }

    @AfterEach
    public void tearDown() {driver.quit();
    }
}


