package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCalculator {

    private Calculator calc;

    @BeforeAll
    static void setUpAll() {
        System.out.println("TestCalculator: setup complete - @BeforeAll");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("TestCalculator: @BeforeEach");
    }

    @AfterEach
    void tearDown() {
        System.out.println("TestCalculator: @AfterEach");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("TestCalculator: @AfterAll");
    }

    @Test
    @Order(1)
    @DisplayName("Test add method with valid inputs")
    void testAddValid() {
        int result = calc.add(1, 2, 3);
        assertEquals(6, result, "1 + 2 + 3 should equal 6");
        assertTrue(result > 0);
    }

    @Test
    @Order(2)
    @DisplayName("Test divide method with valid input")
    void testDivideValid() {
        assertEquals(2, calc.divide(6, 3));
        assertEquals(0, calc.divide(0, 3));
    }

    @Test
    @Order(3)
    @DisplayName("Test divide method with invalid input (by zero)")
    void testDivideInvalid() {
        Exception exception = assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "1, 1", "4, 24", "5, 120"})
    @Order(4)
    @DisplayName("Test factorial with valid inputs")
    void testFactorialValid(int input, int expected) {
        assertEquals(expected, calc.factorial(input));
    }

    @Test
    @Order(5)
    @DisplayName("Test factorial with negative input")
    void testFactorialInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
        assertEquals("Negative input", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factorial performance (Timeout)")
    void testFactorialTimeout() {
        assertTimeoutPreemptively(Duration.ofMillis(100), () -> calc.factorial(10));
    }

    @Test
    @Order(7)
    @Disabled("Failing test, fixed in next sprint. Reason: Need to implement null checking.")
    @DisplayName("Intentionally failing test")
    void testAddNull() {
        // Fix: Update add method to handle null array inputs properly
        fail("Intentionally failed. Note: Fix add method to handle null array.");
    }
}
