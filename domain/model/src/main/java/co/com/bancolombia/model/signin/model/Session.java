package co.com.bancolombia.model.signin.model;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.common.value.SessionId;
import lombok.Getter;

@Getter
public class Session {

    private final SessionId sessionId;
    private final Email email;

    public Session(SessionId sessionId, Email email) {
        this.sessionId = sessionId;
        this.email = email;
    }
}
