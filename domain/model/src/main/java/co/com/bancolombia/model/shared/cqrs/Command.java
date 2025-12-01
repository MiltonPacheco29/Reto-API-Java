package co.com.bancolombia.model.shared.cqrs;

import lombok.Data;

@Data
public class Command<T, C> {

    private final T payload;
    private final C contextData;

    public Command(T payload, C contextData) {
        this.payload = payload;
        this.contextData = contextData;
    }
}
