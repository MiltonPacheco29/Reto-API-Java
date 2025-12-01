package co.com.bancolombia.api.signup.application;

import co.com.bancolombia.api.shared.application.validation.HeadersValidator;
import co.com.bancolombia.api.signup.infra.TransformRequest;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signup.model.SignUp;
import co.com.bancolombia.usecase.signup.SignUpUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SignUpHandler {

    private final SignUpUseCase signUpUseCase;

    public Mono<ServerResponse> signUp(ServerRequest request) {
        return HeadersValidator.validateHeaders(request)
                .flatMap(contextData ->
                        TransformRequest.fromRequest(request, contextData)
                                .flatMap(signUp -> callUseCase(signUp, contextData)))
                .then(ServerResponse.status(HttpStatus.CREATED).build());
    }

    private Mono<Void> callUseCase(SignUp signUp, ContextData contextData) {
        var command = new Command<>(signUp, contextData);
        return signUpUseCase.signUp(command);
    }
}
