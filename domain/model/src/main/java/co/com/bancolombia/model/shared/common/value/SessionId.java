package co.com.bancolombia.model.shared.common.value;

import java.util.UUID;

public class SessionId extends AbstractUUID {

    public SessionId(String value) {
        super(value);
    }

    @Override
    public UUID getValue() {
        return value;
    }
}
