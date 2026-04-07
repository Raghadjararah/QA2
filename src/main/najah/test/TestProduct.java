package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Tests")
public class TestProduct {

    @Test
    @DisplayName("Test valid Product Creation")
    void testProductCreationValid() {
        Product p = new Product("Apple", 100);
        assertEquals("Apple", p.getName());
        assertEquals(100, p.getPrice());
        assertEquals(0, p.getDiscount());
    }

    @Test
    @DisplayName("Test invalid Product Creation")
    void testProductCreationInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Product("Apple", -10));
        assertEquals("Price must be non-negative", exception.getMessage());
        assertNotNull(exception);
    }

    @ParameterizedTest
    @CsvSource({"10, 90.0", "50, 50.0", "0, 100.0"})
    @DisplayName("Test applyDiscount with valid inputs")
    void testApplyDiscountValid(double discount, double expectedPrice) {
        Product p = new Product("Apple", 100);
        p.applyDiscount(discount);
        assertEquals(discount, p.getDiscount());
        assertEquals(expectedPrice, p.getFinalPrice());
    }

    @Test
    @DisplayName("Test applyDiscount with invalid inputs")
    void testApplyDiscountInvalid() {
        Product p = new Product("Apple", 100);
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(51));
    }
    
    @Test
    @DisplayName("Test timeout")
    void testTimeout() {
        assertTimeoutPreemptively(Duration.ofMillis(100), () -> {
            new Product("Banana", 10.0);
        });
    }
}
