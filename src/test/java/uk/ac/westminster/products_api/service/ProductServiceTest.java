package uk.ac.westminster.products_api.service;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.ProductService;
import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

// Import ProductNotFoundException from its actual package in your project.

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");


    // Task 8
    @Test
    void shouldReturnAllProducts() {

        // Arrange
        when(repository.findAll())
                .thenReturn(List.of(ebook, monitor));

        // Act
        List<Product> result = service.getAllProducts();

        // Assert
        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }


    // Task 9 - Product exists
    @Test
    void shouldReturnProductById() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        // Act
        Optional<Product> result = service.getProductById(1L);

        // Assert
        assertEquals("E-book", result.get().getName());
        assertEquals(9.99, result.get().getPrice(), 0.001);
    }


    // Task 9 - Product does not exist
    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class,
                () -> service.getProductById(99L));
    }


    // Task 12
    @Test
    void shouldSaveNewProduct() {

        // Arrange
        Product notes =
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        when(repository.save(notes)).thenReturn(notes);

        // Act
        Product result = service.addProduct(notes);

        // Assert
        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }


    // Task 14 - Product exists
    @Test
    void shouldDeleteProductWhenFound() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        // Act
        service.deleteProduct(1L);

        // Assert
        verify(repository).delete(1L);
    }


    // Task 14 - Product does not exist
    @Test
    void shouldNotDeleteWhenProductMissing() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class,
                () -> service.deleteProduct(99L));

        verify(repository, never()).delete(any());
    }
}