package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserService Tests")
@Execution(ExecutionMode.CONCURRENT)
public class TestUserService {

    private final UserService userService = new UserService();

    @Test
    @DisplayName("Test isValidEmail with valid email")
    void testIsValidEmailValid() {
        boolean valid = userService.isValidEmail("test@example.com");
        assertTrue(valid);
        assertNotNull(valid);
    }

    @ParameterizedTest
    @ValueSource(strings = {"invalid email", "test.com", "test@", "@test.com"})
    @DisplayName("Test isValidEmail with invalid email")
    void testIsValidEmailInvalid(String email) {
        assertFalse(userService.isValidEmail(email));
    }

    @Test
    @DisplayName("Test isValidEmail with null")
    void testIsValidEmailNull() {
        assertFalse(userService.isValidEmail(null));
    }

    @Test
    @DisplayName("Test authenticate with valid credentials")
    void testAuthenticateValid() {
        boolean result = userService.authenticate("admin", "1234");
        assertTrue(result);
        assertEquals(true, result);
    }

    @Test
    @DisplayName("Test authenticate with invalid credentials")
    void testAuthenticateInvalid() {
        assertFalse(userService.authenticate("admin", "wrong"));
        assertFalse(userService.authenticate("user", "1234"));
        assertFalse(userService.authenticate(null, null));
    }
    
    @Test
    @DisplayName("Test timeout")
    void testTimeout() {
        assertTimeoutPreemptively(Duration.ofMillis(100), () -> {
            userService.isValidEmail("a@b.com");
        });
    }
}
