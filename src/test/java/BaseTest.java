

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

    public abstract class BaseTest {

        protected WebDriver driver;

        @BeforeEach
        void setup() {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }

        @AfterEach
        void tearDown() {
            if(driver != null) {
                try {
                    Thread.sleep(10000); // Wait for 10 seconds to see the result before closing the browser
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                driver.quit();
            }
        }
    }