package co.com.bancolombia.model.shared.exception;

import co.com.bancolombia.ecs.model.management.BusinessExceptionECS;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import lombok.Getter;

@Getter
public class BusinessException extends BusinessExceptionECS {

    public BusinessException(ConstantBusinessException message) {
        super(message);
    }
    public BusinessException(ConstantBusinessException message, ContextData contextData) {
        super(message, MetaInfo.builder().messageId(contextData.getMessageId().getValue().toString()).build());
    }

}
