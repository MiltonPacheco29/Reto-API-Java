package co.com.bancolombia.inmemory.shared.application;

import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.gateway.SessionGateway;
import co.com.bancolombia.model.signin.model.Session;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySessionAdapter implements SessionGateway {

    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    @Override
    public Mono<Void> save(Command<Session, ContextData> command) {
        var session = command.getPayload();
        return Mono.fromRunnable(() ->
                sessions.put(
                        session.getSessionId().getValue().toString(),
                        session
                )
        );
    }
}
