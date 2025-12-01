package co.com.bancolombia.model.signup.gateway;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signup.model.SignUp;
import reactor.core.publisher.Mono;

public interface SignUpGateway {

    Mono<Boolean> existsByEmail(Email email, ContextData contextData);

    Mono<Void> registerUser(SignUp user, ContextData contextData);
}
