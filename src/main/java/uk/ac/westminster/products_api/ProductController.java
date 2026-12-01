package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;
import java.util.List;

// @RestController marks this class as a web layer bean that handles HTTP requests and returns JSON
@RestController
@RequestMapping("/products")
public class ProductController {

    // final means this reference is assigned once during construction and cannot be reassigned
    private final ProductService productService;

    // Spring sees a single constructor and injects the ProductService bean automatically (no @Autowired needed)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /products - Delegates fetching all products to the service layer
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET /products/{id} - Reads {id} from the URL path and asks the service for one product
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id).orElse(null);
    }

    // POST /products - Converts incoming JSON into a Product object and passes it to the service
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    // DELETE /products/{id} - Asks the service to remove the product matching id
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    // GET /products/search?name=... - Reads the "name" query parameter after '?'
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}