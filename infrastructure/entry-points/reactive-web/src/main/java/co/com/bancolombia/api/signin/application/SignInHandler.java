package co.com.bancolombia.api.signin.application;

import co.com.bancolombia.api.shared.application.validation.HeadersValidator;
import co.com.bancolombia.api.signin.domain.SignInResponse;
import co.com.bancolombia.api.signin.infra.TransformRequest;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;          // 👈 import Query
import co.com.bancolombia.model.signin.model.SignIn;
import co.com.bancolombia.usecase.signin.SignInUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SignInHandler {

    private final SignInUseCase signInUseCase;

    public Mono<ServerResponse> signIn(ServerRequest request) {
        return HeadersValidator.validateHeaders(request)
                .flatMap(contextData ->
                        TransformRequest.fromRequest(request, contextData)
                                .flatMap(signIn -> callUseCase(signIn, contextData))
                )
                .flatMap(sessionId ->
                        ServerResponse.ok().bodyValue(new SignInResponse(sessionId))
                );
    }

    private Mono<String> callUseCase(SignIn signIn, ContextData contextData) {
        var query = new Query<>(signIn, contextData);
        return signInUseCase.signIn(query);
    }
}
