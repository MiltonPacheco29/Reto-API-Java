package co.com.bancolombia.api.shared.application.validation;

import co.com.bancolombia.api.shared.domain.Headers;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;
import lombok.experimental.UtilityClass;
import org.springframework.web.reactive.function.server.ServerRequest;
import reactor.core.publisher.Mono;

@UtilityClass
public class HeadersValidator {

    public static Mono<ContextData> validateHeaders(ServerRequest request) {
        var messageId = request.headers().firstHeader(Headers.MESSAGE_ID.value());
        var xRequestId = request.headers().firstHeader(Headers.X_REQUEST_ID.value());

        if (messageId == null || messageId.isBlank()
                || xRequestId == null || xRequestId.isBlank()) {
            return Mono.error(new IllegalArgumentException("MALFORMED_REQUEST - 400"));
            //return Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST_EXCEPTION));
        }

        try {
            return Mono.just(new ContextData(messageId, xRequestId));
        } catch (IllegalArgumentException e) {
            return Mono.error(new IllegalArgumentException("MALFORMED_REQUEST - 400"));
        }
    }
}
