package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// @Service marks this class as a Spring-managed business logic bean
@Service
public class ProductService {

    // Depend on the ProductRepository interface rather than a concrete storage class (Dependency Inversion)
    // final ensures the injected dependency cannot be reassigned after construction
    private final ProductRepository repository;

    // Single constructor lets Spring automatically inject the ProductRepository bean without @Autowired
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Delegates retrieving all products to the repository layer
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Delegates finding a product by ID to the repository layer, returning Optional<Product>
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    // Delegates saving (creating or updating) a product to the repository and returns the saved product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Delegates deleting a product by ID to the repository layer
    public void deleteProduct(Long id) {
        repository.delete(id);
    }

    // Filters products from the repository matching the given name substring (case-insensitive)
    public List<Product> findByName(String name) {
        String query = name.toLowerCase();
        return repository.findAll().stream()
                .filter(product -> product.getName() != null && product.getName().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }
}