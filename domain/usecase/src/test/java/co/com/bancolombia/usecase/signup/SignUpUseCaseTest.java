package co.com.bancolombia.usecase.signup;

import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signup.gateway.SignUpGateway;
import co.com.bancolombia.model.signup.model.SignUp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SignUpUseCaseTest {

    @Mock
    private SignUpGateway signUpGateway;

    @InjectMocks
    private SignUpUseCase signUpUseCase;

    private ContextData contextData;
    private SignUp validSignUp;

    @BeforeEach
    void setUp() {
        contextData = new ContextData(
                "11111111-1111-1111-1111-111111111111",
                "22222222-2222-2222-2222-222222222222"
        );

        validSignUp = new SignUp.Builder()
                .email("user@example.com")
                .password("StrongPass1!")
                .name("John Doe")
                .build();
    }

    @Test
    void signUp_happyPath_shouldComplete() {
        Command<SignUp, ContextData> command = new Command<>(validSignUp, contextData);

        when(signUpGateway.existsByEmail(any(), any()))
                .thenReturn(Mono.just(false));
        when(signUpGateway.registerUser(any(SignUp.class), any(ContextData.class)))
                .thenReturn(Mono.empty());

        StepVerifier.create(signUpUseCase.signUp(command))
                .verifyComplete();

        verify(signUpGateway).existsByEmail(validSignUp.getEmail(), contextData);
        verify(signUpGateway).registerUser(validSignUp, contextData);
    }

    @Test
    void signUp_emailAlreadyExists_shouldError() {
        Command<SignUp, ContextData> command = new Command<>(validSignUp, contextData);

        when(signUpGateway.existsByEmail(any(), any()))
                .thenReturn(Mono.just(true));

        StepVerifier.create(signUpUseCase.signUp(command))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(signUpGateway).existsByEmail(validSignUp.getEmail(), contextData);
        verify(signUpGateway, never()).registerUser(any(), any());
    }
}
