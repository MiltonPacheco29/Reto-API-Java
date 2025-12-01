package co.com.bancolombia.usecase.signin;

import co.com.bancolombia.model.shared.common.value.SessionId;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.shared.labels.UseCase;
import co.com.bancolombia.model.signin.gateway.SignInGateway;
import co.com.bancolombia.model.signin.model.Session;
import co.com.bancolombia.model.signin.model.SignIn;
import co.com.bancolombia.model.signup.model.SignUp;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class SignInUseCase {

    private final SignInGateway signInGateway;

    public Mono<String> signIn(Query<SignIn, ContextData> query) {
        SignIn signIn = query.getPayload();
        ContextData contextData = query.getContextData();

        return signInGateway.findUserByEmail(signIn.getEmail(), contextData)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("USER_NOT_FOUND - 404")))
                .flatMap(user -> validatePasswordAndCreateSession(user, signIn, contextData));
    }

    private Mono<String> validatePasswordAndCreateSession(SignUp user, SignIn signIn, ContextData contextData) {
        String rawPassword = signIn.getPassword().getValue();
        String storedPassword = user.getPassword().getValue();

        if (!storedPassword.equals(rawPassword)) {
            return Mono.error(new IllegalArgumentException("INVALID_CREDENTIALS - 401"));
        }

        SessionId sessionId = new SessionId(UUID.randomUUID().toString());
        Session session = new Session(sessionId, signIn.getEmail());

        return signInGateway.saveSession(session, contextData)
                .thenReturn(sessionId.getValue().toString());
    }
}
