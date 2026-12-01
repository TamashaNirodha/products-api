package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Isolates ProductService business logic using a Mockito mock of ProductRepository
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor = new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts() {
        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductWhenFoundById() {
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Optional<Product> result = service.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals("E-book", result.get().getName());
    }

    @Test
    void shouldSaveNewProduct() {
        DigitalProduct notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        when(repository.save(notes)).thenReturn(notes);

        Product saved = service.addProduct(notes);

        verify(repository).save(notes);
        assertEquals("Course notes", saved.getName());
    }

    @Test
    void shouldDeleteProduct() {
        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenIgnoringMissingProduct() {
        verify(repository, never()).delete(any());
    }
}