package uk.ac.westminster.products_api;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// @Repository marks this class as a Spring-managed data-access bean implementing ProductRepository
@Repository
public class InMemoryProductRepository implements ProductRepository {

    // Map keyed by product ID so lookups and deletions by ID are fast
    private final Map<Long, Product> store = new HashMap<>();

    // Counter used to assign unique IDs when saving new products without an ID
    private long nextId = 1L;

    public InMemoryProductRepository() {
        // Seed initial products using concrete subclasses since Product is abstract
        // Passing null for ID lets save(...) assign the generated ID automatically
        Product p1 = new DigitalProduct(null, "E-book", 9.99, "/dl/1", 4.2);
        save(p1);

        Product p2 = new PhysicalProduct(null, "Monitor", 249.99, 5.4, "60x40");
        save(p2);
    }

    @Override
    public Product save(Product product) {
        // Assign an ID only if the product does not already have one; leave existing IDs for updates
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        // Store under the assigned/existing ID first, then return the saved product
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAll() {
        // Return a new ArrayList copy so callers cannot accidentally mutate internal map state
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        // Wrap store.get(id) in Optional so missing keys safely return Optional.empty()
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        // Remove the entry for this ID if present
        store.remove(id);
    }
}