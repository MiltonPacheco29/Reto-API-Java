package co.com.bancolombia.model.shared.common.value;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {

    @Test
    void shouldCreateStrongPassword() {
        Password password = new Password("StrongPass1!");
        assertEquals("StrongPass1!", password.getValue());
    }

    @Test
    void shouldThrowExceptionForWeakPassword() {
        assertThrows(IllegalArgumentException.class, () -> new Password("abc"));
    }

    @Test
    void shouldThrowExceptionForBlankPassword() {
        assertThrows(IllegalArgumentException.class, () -> new Password(" "));
    }
}
