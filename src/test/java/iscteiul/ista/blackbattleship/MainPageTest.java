package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class MainPageTest {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() throws InterruptedException{
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);

        // pausa para observar a pagina carregada
        Thread.sleep(2000);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() throws InterruptedException{
        mainPage.searchButton.click();

        WebElement searchField = driver.findElement(
                By.cssSelector("[data-test-id='search-input']")
        );
        searchField.sendKeys("Selenium");

        WebElement submitButton = driver.findElement(
                By.cssSelector("button[data-test='full-search-button']")
        );
        submitButton.click();

        WebElement searchPageField = driver.findElement(
                By.cssSelector("input[data-test-id='search-input']")
        );

        Thread.sleep(1500);
        assertEquals("Selenium", searchPageField.getAttribute("value"));
    }

    @Test
    public void toolsMenu() throws InterruptedException{
        mainPage.toolsMenu.click();

        WebElement menuPopup = driver.findElement(
                By.cssSelector("div[data-test='main-submenu']")
        );

        Thread.sleep(1500);

        assertTrue(menuPopup.isDisplayed());
    }

    @Test
    public void navigationToAllTools() throws InterruptedException{
        mainPage.seeDeveloperToolsButton.click();
        mainPage.findYourToolsButton.click();

        WebElement product = driver.findElement(
                By.xpath("//a[@href='/idea/' and normalize-space()='IntelliJ IDEA']")
        );

        Thread.sleep(1500);

        assertTrue(product.isDisplayed());

        assertEquals("All Developer Tools and Products by JetBrains",
                driver.getTitle());
    }
}