package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    // Test 1
    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        // Arrange
        Product notes =
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        // Act
        Product saved = repository.save(notes);

        // Assert
        assertNotNull(saved.getId());

        assertSame(notes,
                repository.findById(saved.getId()).get());
    }

    // Test 2
    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        // Act
        Optional<Product> result = repository.findById(999L);

        // Assert
        assertTrue(result.isEmpty());
    }

    // Test 3
    @Test
    void shouldDeleteProduct() {

        // Arrange
        Product notes =
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        // Act
        repository.delete(saved.getId());

        // Assert
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }
}