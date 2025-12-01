package co.com.bancolombia.model.signin.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SignInTest {

    @Test
    void shouldThrowMalformedRequestWhenEmailIsMissing() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SignIn.Builder()
                        .password("StrongPass1!")
                        .build()
        );
    }

    @Test
    void shouldThrowMalformedRequestWhenPasswordIsMissing() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SignIn.Builder()
                        .email("user@example.com")
                        .build()
        );
    }

    @Test
    void shouldCreateSignInWhenAllFieldsPresent() {
        new SignIn.Builder()
                .email("user@example.com")
                .password("StrongPass1!")
                .build();
    }
}
