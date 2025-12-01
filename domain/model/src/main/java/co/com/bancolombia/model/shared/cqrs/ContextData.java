package co.com.bancolombia.model.shared.cqrs;

import co.com.bancolombia.model.shared.common.value.MessageId;
import co.com.bancolombia.model.shared.common.value.XRequestId;
import lombok.Data;

@Data
public class ContextData {
    private final MessageId messageId;
    private final XRequestId xRequestId;

    public ContextData(String messageId, String xRequestId) {
        this.messageId = new MessageId(messageId);
        this.xRequestId = new XRequestId(xRequestId);
    }
}
