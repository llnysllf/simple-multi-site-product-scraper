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


public class GenericScraper implements Scraper{
    @Override
    public List<Product> scrape (String searchTerm){
        String formattedSerachTerm = searchTerm.replace(" ", "%20");
        String url = "https://jurlique.co.nz/collections/shop?q=" + formattedSerachTerm;
        List<Product> products = new ArrayList<>();

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get(url);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            By productContainerSelector = By.cssSelector("li.ss__result.ss__result--item.ss__result--product");
            wait.until(ExpectedConditions.visibilityOfElementLocated(productContainerSelector));
            // find ALL product containers
            List<WebElement> productElements = driver.findElements(productContainerSelector);
            // Loop through each product element and extract the details.
            for (WebElement productElement : productElements) {
                // Find the name and price elements within the product container
                String name = productElement.findElement(By.cssSelector("span.indiv-product-title-text.jq-text-limit")).getText();
                String price = productElement.findElement(By.cssSelector("span.money")).getText();
                products.add(new Product(name, price, "jurlique"));
            }

        } finally{
            driver.quit();
        }
        return products;

    }
}
