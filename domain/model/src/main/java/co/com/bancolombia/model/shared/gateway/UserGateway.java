package co.com.bancolombia.model.shared.gateway;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.signup.model.SignUp;
import reactor.core.publisher.Mono;

public interface UserGateway {

    Mono<Boolean> existsByEmail(Query<Email, ContextData> query);

    Mono<Void> save(Command<SignUp, ContextData> command);

    Mono<SignUp> findByEmail(Query<Email, ContextData> query);
}
