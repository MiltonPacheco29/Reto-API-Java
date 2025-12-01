package co.com.bancolombia.inmemory.shared.application;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.shared.gateway.UserGateway;
import co.com.bancolombia.model.signup.model.SignUp;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import javax.naming.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserAdapter implements UserGateway {

    private final Map<String, SignUp> users = new ConcurrentHashMap<>();

    @Override
    public Mono<Boolean> existsByEmail(Query<Email, ContextData> query) {
        return Mono.fromSupplier(() -> users.containsKey(query.getPayload().getValue()));
    }

    @Override
    public Mono<Void> save(Command<SignUp, ContextData> command) {
        var user = command.getPayload();
        return Mono.fromRunnable(() ->
                users.put(user.getEmail().getValue(), user)
        );
    }

    @Override
    public Mono<SignUp> findByEmail(Query<Email, ContextData> query) {
        var email = query.getPayload();
        return Mono.justOrEmpty(users.get(email.getValue()));
    }
}
