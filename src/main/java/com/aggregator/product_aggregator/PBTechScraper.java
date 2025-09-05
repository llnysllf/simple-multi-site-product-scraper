package com.aggregator.product_aggregator;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PBTechScraper implements Scraper {

    @Override
    public List<Product> scrape(String searchTerm) {
        String url = "https://www.pbtech.co.nz/search?sf=" + searchTerm.replace(" ", "+");
        List<Product> products = new ArrayList<>();

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        // Run in headless mode to be faster and less intrusive
        //options.addArguments("--headless=new");

        options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36");

        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriver driver = new ChromeDriver(options);
        Random random = new Random();

        try {
            driver.get(url);

            // 2. Add a random delay to mimic human thinking time
            Thread.sleep(2000 + random.nextInt(3000)); // Pause for 2-5 seconds

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            //String xpath = "/html/body/div[2]/main/section[2]/div/div[2]/section/a";

            By productContainerSelector = By.cssSelector("div.js-product-card");
            wait.until(ExpectedConditions.visibilityOfElementLocated(productContainerSelector));

            List<WebElement> productElements = driver.findElements(productContainerSelector);

            // Limit to the first 5 results to keep it fast
            for (int i = 0; i < 10 && i < productElements.size(); i++) {
                WebElement productElement = productElements.get(i);
                String name = productElement.findElement(By.cssSelector("a.js-product-link.js-copy-data")).getAttribute("title");
                String dollars = productElement.findElement(By.cssSelector("div.ginc span.price-dollar")).getText() ;
                String cents = productElement.findElement(By.cssSelector("div.ginc span.price-cents.hide-plain")).getText() ;
                String price = dollars + cents;
                products.add(new Product(name, price, "PB Tech"));
            }
        } catch (Exception e) {
            // It's good practice to print errors if something goes wrong
            e.printStackTrace();
        }
        finally {
            driver.quit();
        }
        return products;
    }
}
