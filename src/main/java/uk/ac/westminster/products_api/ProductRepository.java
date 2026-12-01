package uk.ac.westminster.products_api;

import java.util.List;
import java.util.Optional;

// Repository interface defining what storage must do, independent of how data is stored
public interface ProductRepository {

    // Return all stored products
    List<Product> findAll();

    // Return a matching product wrapped in Optional, or empty if not found
    Optional<Product> findById(Long id);

    // Save a new or existing product and return the saved instance
    Product save(Product product);

    // Delete a product by ID if present
    void delete(Long id);
}
