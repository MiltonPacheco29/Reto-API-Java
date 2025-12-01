package co.com.bancolombia.model.shared.gateway;

import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.signin.model.Session;
import reactor.core.publisher.Mono;

public interface SessionGateway {

    Mono<Void> save(Command<Session, ContextData> command);
}
