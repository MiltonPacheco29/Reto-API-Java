package co.com.bancolombia.inmemory.signin.application;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.shared.gateway.SessionGateway;
import co.com.bancolombia.model.shared.gateway.UserGateway;
import co.com.bancolombia.model.signin.gateway.SignInGateway;
import co.com.bancolombia.model.signin.model.Session;
import co.com.bancolombia.model.signup.model.SignUp;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@Repository
public class InMemorySignInAdapter implements SignInGateway {

    private static final Logger log = Logger.getLogger(InMemorySignInAdapter.class.getName());

    private final UserGateway userGateway;
    private final SessionGateway sessionGateway;

    public InMemorySignInAdapter(UserGateway userGateway, SessionGateway sessionGateway) {
        this.userGateway = userGateway;
        this.sessionGateway = sessionGateway;
    }

    @Override
    public Mono<SignUp> findUserByEmail(Email email, ContextData contextData) {
        log.fine("Finding user by email: " + email.getValue()
                + " | messageId=" + contextData.getMessageId().getValue()
                + " | xRequestId=" + contextData.getXRequestId().getValue());

        return userGateway.findByEmail(new Query<>(email, contextData));
    }

    @Override
    public Mono<Void> saveSession(Session session, ContextData contextData) {
        log.fine("Saving session: " + session.getSessionId().getValue()
                + " for email=" + session.getEmail().getValue()
                + " | messageId=" + contextData.getMessageId().getValue()
                + " | xRequestId=" + contextData.getXRequestId().getValue());

        return sessionGateway.save(new Command<>(session, contextData));
    }
}
