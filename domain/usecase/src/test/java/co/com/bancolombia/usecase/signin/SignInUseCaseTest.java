package co.com.bancolombia.usecase.signin;

import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.signin.gateway.SignInGateway;
import co.com.bancolombia.model.signin.model.Session;
import co.com.bancolombia.model.signin.model.SignIn;
import co.com.bancolombia.model.signup.model.SignUp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SignInUseCaseTest {

    @Mock
    private SignInGateway signInGateway;

    @InjectMocks
    private SignInUseCase signInUseCase;

    private ContextData contextData;
    private SignIn signIn;
    private SignUp storedUser;

    @BeforeEach
    void setUp() {
        contextData = new ContextData(
                "11111111-1111-1111-1111-111111111111",
                "22222222-2222-2222-2222-222222222222"
        );

        signIn = new SignIn.Builder()
                .email("user@example.com")
                .password("StrongPass1!")
                .build();

        storedUser = new SignUp.Builder()
                .email("user@example.com")
                .password("StrongPass1!")
                .name("John Doe")
                .build();
    }

    @Test
    void signIn_happyPath_shouldReturnSessionId() {
        Query<SignIn, ContextData> query = new Query<>(signIn, contextData);

        when(signInGateway.findUserByEmail(any(), any()))
                .thenReturn(Mono.just(storedUser));
        when(signInGateway.saveSession(any(Session.class), any(ContextData.class)))
                .thenReturn(Mono.empty());

        StepVerifier.create(signInUseCase.signIn(query))
                .assertNext(sessionId -> {
                    UUID.fromString(sessionId); // valida formato UUID
                })
                .verifyComplete();

        verify(signInGateway).findUserByEmail(signIn.getEmail(), contextData);

        ArgumentCaptor<Session> sessionCaptor = ArgumentCaptor.forClass(Session.class);
        verify(signInGateway).saveSession(sessionCaptor.capture(), eq(contextData));

        Session saved = sessionCaptor.getValue();
        assert saved.getEmail().getValue().equals("user@example.com");
    }

    @Test
    void signIn_userNotFound_shouldError() {
        Query<SignIn, ContextData> query = new Query<>(signIn, contextData);

        when(signInGateway.findUserByEmail(any(), any()))
                .thenReturn(Mono.empty());

        StepVerifier.create(signInUseCase.signIn(query))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(signInGateway).findUserByEmail(signIn.getEmail(), contextData);
        verify(signInGateway, never()).saveSession(any(), any());
    }

    @Test
    void signIn_invalidCredentials_shouldError() {
        Query<SignIn, ContextData> query = new Query<>(signIn, contextData);

        SignUp userWithOtherPassword = new SignUp.Builder()
                .email("user@example.com")
                .password("OtherPass1!")
                .name("John Doe")
                .build();

        when(signInGateway.findUserByEmail(any(), any()))
                .thenReturn(Mono.just(userWithOtherPassword));

        StepVerifier.create(signInUseCase.signIn(query))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(signInGateway).findUserByEmail(signIn.getEmail(), contextData);
        verify(signInGateway, never()).saveSession(any(), any());
    }
}
