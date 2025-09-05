package com.aggregator.product_aggregator;
import java.util.List;

public interface Scraper {
    // This is the contract: any class that is a "Scraper" MUST have this method.
    List<Product> scrape(String searchTerm);
}