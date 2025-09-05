package com.aggregator.product_aggregator;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring Data repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // That's it! All the save/find/delete methods are inherited from JpaRepository.
}