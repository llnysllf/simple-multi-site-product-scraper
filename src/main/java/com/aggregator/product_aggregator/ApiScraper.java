package com.aggregator.product_aggregator;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ApiScraper {
    public static void main(String[] args) {
        // The API URL we want to access
        String apiUrl = "https://www.mightyape.co.nz/mn/shop.data?q=face+cream&_routes=product-list";

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        // We can run headless as we only need the data, not the visuals
        //options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);

        try {
            // Navigate directly to the API URL
            driver.get(apiUrl);

            // The browser will render the JSON response as plain text inside the <body>
            // We find the <body> tag and get all the text inside it.
            String jsonData = driver.findElement(By.tagName("body")).getText();

            // Print the raw JSON data
            System.out.println(jsonData);

        } finally {
            driver.quit();
        }
    }
}