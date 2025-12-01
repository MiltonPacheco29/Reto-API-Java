package co.com.bancolombia.api.signin.infra;

import co.com.bancolombia.api.signin.domain.SignInRequest;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signin.model.SignIn; // 👈 OJO AQUÍ
import lombok.experimental.UtilityClass;
import org.springframework.web.reactive.function.server.ServerRequest;
import reactor.core.publisher.Mono;

@UtilityClass
public class TransformRequest {

    public static Mono<SignIn> fromRequest(ServerRequest request, ContextData contextData) {
        return request.bodyToMono(SignInRequest.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("MALFORMED_REQUEST - 400")))
                .map(TransformRequest::mapperToModel);
    }

    private static SignIn mapperToModel(SignInRequest request) {
        var email = request.getEmail();
        var password = request.getPassword();

        return new SignIn.Builder()
                .email(email)
                .password(password)
                .build();
    }
}
