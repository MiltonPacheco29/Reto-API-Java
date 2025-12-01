package co.com.bancolombia.usecase.signup;

import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.labels.UseCase;
import co.com.bancolombia.model.signup.gateway.SignUpGateway;
import co.com.bancolombia.model.signup.model.SignUp;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@UseCase
@RequiredArgsConstructor
public class SignUpUseCase {

    private final SignUpGateway signUpGateway;

    public Mono<Void> signUp(Command<SignUp, ContextData> command) {
        SignUp signUp = command.getPayload();
        ContextData contextData = command.getContextData();

        return signUpGateway.existsByEmail(signUp.getEmail(), contextData)
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new IllegalArgumentException("EMAIL_ALREADY_EXISTS - 409"));
                    }
                    return signUpGateway.registerUser(signUp, contextData);
                });
    }
}
