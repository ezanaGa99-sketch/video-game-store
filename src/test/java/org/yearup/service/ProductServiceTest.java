package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductServiceTest
{
    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    public void setup()
    {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    public void search_shouldReturn_productsThatAreNotFeatured()
    {
        // arrange
        Product featured = new Product(1, "Zelda", new BigDecimal("59.99"), 1, "", "Adventure", 50, true, "");
        Product notFeatured = new Product(2, "Tetris", new BigDecimal("19.99"), 1, "", "Puzzle", 20, false, "");
        when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));

        // act
        List<Product> results = productService.search(null, null, null, null);

        // assert
        assertEquals(2, results.size(), "Because search should return every product when there are no filters.");
    }

    @Test
    public void search_shouldOnlyReturn_productsInPriceRange()
    {
        // arrange
        Product cheap = new Product(1, "Tetris", new BigDecimal("19.99"), 1, "", "Puzzle", 20, false, "");
        Product expensive = new Product(2, "Zelda", new BigDecimal("59.99"), 1, "", "Adventure", 50, true, "");
        when(productRepository.findAll()).thenReturn(List.of(cheap, expensive));

        // act
        List<Product> results = productService.search(null, new BigDecimal("10"), new BigDecimal("30"), null);

        // assert
        assertEquals(1, results.size());
        assertEquals("Tetris", results.get(0).getName());
    }

    @Test
    public void update_shouldSave_newStock()
    {
        // arrange
        Product existing = new Product(1, "Zelda", new BigDecimal("59.99"), 1, "", "Adventure", 50, true, "");
        Product changes = new Product(1, "Zelda", new BigDecimal("59.99"), 1, "", "Adventure", 100, true, "");
        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        when(productRepository.save(existing)).thenReturn(existing);

        // act
        Product actual = productService.update(1, changes);

        // assert
        assertEquals(100, actual.getStock(), "Because the stock should change from 50 to 100.");
    }
}