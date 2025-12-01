package co.com.bancolombia.api.signup.infra;

import co.com.bancolombia.api.signup.domain.SignUpRequest;
import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;
import co.com.bancolombia.model.signup.model.SignUp;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import lombok.experimental.UtilityClass;
import org.springframework.web.reactive.function.server.ServerRequest;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Objects;

@UtilityClass
public class TransformRequest {

    public static Mono<SignUp> fromRequest(ServerRequest serverRequest, ContextData contextData) {
        return serverRequest.bodyToMono(SignUpRequest.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("MALFORMED_REQUEST - 400")))
                .map(TransformRequest::mapperToModel);
    }

    private static SignUp mapperToModel(SignUpRequest request) {
        var email = request.getEmail();
        var password = request.getPassword();
        var name = request.getName();

        if (isNull(email, password, name)) {
            throwMissingRequiredFieldsException();
        }

        return new SignUp.Builder()
                .email(email)
                .password(password)
                .name(name)
                .build();
    }

    private static Boolean isNull(Object... values) {
        return Arrays.stream(values).anyMatch(Objects::isNull);
    }

    private static void throwMissingRequiredFieldsException() {
        throw new IllegalArgumentException("MALFORMED_REQUEST - 400");
    }

}
