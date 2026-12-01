package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

// Tests InMemoryProductRepository directly against real in-memory storage
class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        DigitalProduct notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertEquals(notes, repository.findById(saved.getId()).orElseThrow());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        Optional<Product> result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteSavedProduct() {
        DigitalProduct notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        Product saved = repository.save(notes);

        repository.delete(saved.getId());

        assertTrue(repository.findById(saved.getId()).isEmpty());
    }
}