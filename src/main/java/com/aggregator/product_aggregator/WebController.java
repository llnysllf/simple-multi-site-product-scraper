package com.aggregator.product_aggregator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class WebController {

    @Autowired // Automatically injects the ProductRepository
    private ProductRepository productRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam("searchTerm") String searchTerm, Model model) {
        // Clear old results from the database
        productRepository.deleteAll();

        List<Scraper> scrapers = new ArrayList<>();
        scrapers.add(new GenericScraper());
        scrapers.add(new PBTechScraper());

        // --- Aggregator Logic ---
        // For now, we will only use our one scraper.

        List<Product> products = new ArrayList<>();

        for(Scraper scraper : scrapers) {
            products.addAll(scraper.scrape(searchTerm));
        }

        // Save the new results to the database
        productRepository.saveAll(products);

        // Add the results to the model to be displayed
        model.addAttribute("products", products);
        model.addAttribute("searchTerm", searchTerm);

        return "results";
    }
}
