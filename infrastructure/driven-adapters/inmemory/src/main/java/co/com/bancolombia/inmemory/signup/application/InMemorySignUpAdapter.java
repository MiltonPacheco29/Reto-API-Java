package co.com.bancolombia.inmemory.signup.application;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.shared.gateway.UserGateway;
import co.com.bancolombia.model.signup.gateway.SignUpGateway;
import co.com.bancolombia.model.signup.model.SignUp;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@Repository
public class InMemorySignUpAdapter implements SignUpGateway {

    private static final Logger log = Logger.getLogger(InMemorySignUpAdapter.class.getName());

    private final UserGateway userGateway;

    public InMemorySignUpAdapter(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public Mono<Boolean> existsByEmail(Email email, ContextData contextData) {
        log.fine("Checking if email exists: " + email.getValue()
                + " | messageId=" + contextData.getMessageId().getValue()
                + " | xRequestId=" + contextData.getXRequestId().getValue());

        return userGateway.existsByEmail(new Query<>(email, contextData));
    }

    @Override
    public Mono<Void> registerUser(SignUp user, ContextData contextData) {
        log.fine("Registering user: " + user.getEmail().getValue()
                + " | messageId=" + contextData.getMessageId().getValue()
                + " | xRequestId=" + contextData.getXRequestId().getValue());

        return userGateway.save(new Command<>(user, contextData));
    }
}
