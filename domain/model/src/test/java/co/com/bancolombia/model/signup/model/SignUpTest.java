package co.com.bancolombia.model.signup.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SignUpTest {

    @Test
    void shouldThrowMalformedRequestWhenEmailIsMissing() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SignUp.Builder()
                        .password("StrongPass1!")
                        .name("John Doe")
                        .build()
        );
    }

    @Test
    void shouldThrowMalformedRequestWhenPasswordIsMissing() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SignUp.Builder()
                        .email("user@example.com")
                        .name("John Doe")
                        .build()
        );
    }

    @Test
    void shouldCreateSignUpWhenAllFieldsPresent() {
        new SignUp.Builder()
                .email("user@example.com")
                .password("StrongPass1!")
                .name("John Doe")
                .build();
        // si no lanza excepción, la prueba pasa
    }
}
