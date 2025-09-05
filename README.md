# Java Web Scraper & Aggregator

This is a small full-stack web application built with Java and Spring Boot. The application allows a user to search for a product, and it then scrapes data from two e-commerce websites in real-time, aggregates the results, and displays them on a single, unified page.

This project demonstrates advanced scraping of dynamic, JavaScript-driven websites and professional software design principles like modular, interface-based scrapers.

## Key Features

- **Dynamic Scraping:** Uses Selenium to control a real web browser, allowing it to scrape modern websites that rely on JavaScript to load content.
- **Multi-Site Aggregation:** Designed with a `Scraper` interface to easily support scraping from multiple, different websites.
- **Database Persistence:** Scraped results are saved to an H2 in-memory database using Spring Data JPA.
- **Web Interface:** Built with Spring MVC and Thymeleaf to provide a user-friendly interface for searching and viewing results.

## Technologies Used

- **Back-End:** Java 17, Spring Boot
- **Web:** Spring Web, Thymeleaf
- **Data:** Spring Data JPA, H2 Database
- **Scraping:** Selenium, WebDriverManager, Jsoup
- **Build Tool:** Maven

## How to Run

1.  Clone the repository to your local machine.
2.  Open the project in an IDE like IntelliJ IDEA.
3.  Ensure you have Google Chrome installed.
4.  Run the `ProductAggregatorApplication.java` file.
5.  Access the application in your browser at `http://localhost:8080`.