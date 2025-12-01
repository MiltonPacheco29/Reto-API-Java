package co.com.bancolombia.model.shared.cqrs;

import lombok.Data;

@Data
public class Query<T, C> {

    private final T payload;
    private final C contextData;

    public Query(T payload, C contextData) {
        this.payload = payload;
        this.contextData = contextData;
    }
}
