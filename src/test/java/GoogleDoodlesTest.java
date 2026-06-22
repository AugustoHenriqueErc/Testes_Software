import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GoogleDoodlesTest extends BaseTest {

    @Test
    void shouldOpenGoogleDoodles() {

        try {
            driver.get("https://www.google.com");
            System.out.println("Opening Google...");

            WebElement TextArea =  driver.findElement(By.name("q"));

            System.out.println("Typing...");
            TextArea.sendKeys("Inicializando Teste Google Doodles");

            System.out.println("Done!");
            Thread.sleep(2000);
            driver.findElement(By.name("btnI")).click();
            assertEquals("Google Doodles", driver.getTitle());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}