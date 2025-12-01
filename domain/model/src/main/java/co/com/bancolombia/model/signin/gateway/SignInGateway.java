package co.com.bancolombia.model.signin.gateway;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signin.model.Session;
import co.com.bancolombia.model.signup.model.SignUp;
import reactor.core.publisher.Mono;

public interface SignInGateway {

    Mono<SignUp> findUserByEmail(Email email, ContextData contextData);

    Mono<Void> saveSession(Session session, ContextData contextData);
}
