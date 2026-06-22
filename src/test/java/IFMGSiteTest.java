

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IFMGSiteTest extends BaseTest {

    @Test
    void homePageTitle() {

        driver.get("https://www.ifmg.edu.br/sabara");

        assertEquals("IFMG - Campus Sabará", driver.getTitle());
    }

    @Test
    void noticiasLinkWorks() {

        driver.get("https://www.ifmg.edu.br/sabara");

        driver.findElement(By.linkText("Notícias")).click();

        assertTrue(driver.getTitle().contains("Notícias"));
    }

    @Test
    void ensinoLinkWorks() {

        driver.get("https://www.ifmg.edu.br/sabara");

        driver.findElement(By.linkText("Ensino")).click();

        assertTrue(driver.getTitle().contains("Ensino"));
    }

    @Test
    void extensaoLinkWorks() {

        driver.get("https://www.ifmg.edu.br/sabara");

        driver.findElement(By.linkText("Extensão")).click();

        assertTrue(driver.getTitle().contains("Extensão"));
    }

    @Test
    void searchWorks() {

        driver.get("https://www.ifmg.edu.br/sabara");

        driver.findElement(By.name("SearchableText"))
                .sendKeys("Vestibular");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        assertTrue(driver.findElement(By.id("search-results")).isDisplayed());
    }
}