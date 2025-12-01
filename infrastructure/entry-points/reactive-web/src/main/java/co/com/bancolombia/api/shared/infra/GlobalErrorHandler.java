package co.com.bancolombia.api.shared.infra;

import co.com.bancolombia.api.shared.domain.Headers;
import co.com.bancolombia.model.shared.exception.BusinessException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.core.codec.DecodingException;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ServerWebInputException;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Component
@Order(-2)
@RequiredArgsConstructor
public class GlobalErrorHandler implements ErrorWebExceptionHandler {

    private static final Pattern CODE_STATUS_PATTERN =
            Pattern.compile("^([A-Z_]+)\\s*-\\s*(\\d{3}).*");

    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {

        if (exchange.getResponse().isCommitted()) {
            return Mono.error(ex);
        }

        var response = exchange.getResponse();
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String rawMessage;

        if (ex instanceof IllegalArgumentException) {
            rawMessage = ex.getMessage() != null ? ex.getMessage() : "";
        } else if (ex instanceof DecodingException || ex instanceof ServerWebInputException) {
            rawMessage = "MALFORMED_REQUEST - 400";
        } else if (ex instanceof BusinessException) {
            rawMessage = ((BusinessException) ex).getConstantBusinessException().getMessage();
        } else {
            log.error("Unexpected error", ex);
            rawMessage = "UNEXPECTED_ERROR - 500";
        }

        ParsedError parsed = parseError(rawMessage);

        response.setStatusCode(parsed.httpStatus());

        String messageId = exchange.getRequest().getHeaders().getFirst(Headers.MESSAGE_ID.value());
        String xRequestId = exchange.getRequest().getHeaders().getFirst(Headers.X_REQUEST_ID.value());

        Map<String, Object> body = Map.of(
                "error", Map.of(
                        "code", parsed.code(),
                        "message", parsed.userMessage(),
                        "details", Map.of(),
                        "correlation", Map.of(
                                "message_id", messageId,
                                "x_request_id", xRequestId
                        )
                )
        );

        byte[] bytes;
        try {
            bytes = objectMapper.writeValueAsBytes(body);
        } catch (Exception e) {
            log.error("Error serializing error response", e);
            bytes = ("{\"error\":{\"code\":\"UNEXPECTED_ERROR\",\"message\":\"Error inesperado\"}}")
                    .getBytes(StandardCharsets.UTF_8);
        }

        DataBuffer buffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(buffer));
    }

    private ParsedError parseError(String rawMessage) {
        Matcher matcher = CODE_STATUS_PATTERN.matcher(rawMessage);

        if (matcher.matches()) {
            String code = matcher.group(1);
            int status = Integer.parseInt(matcher.group(2));
            HttpStatus httpStatus = HttpStatus.resolve(status);
            if (httpStatus == null) {
                httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
            }
            return new ParsedError(code, httpStatus, defaultMessageForCode(code));
        }

        return new ParsedError(
                "UNEXPECTED_ERROR",
                HttpStatus.INTERNAL_SERVER_ERROR,
                defaultMessageForCode("UNEXPECTED_ERROR")
        );
    }

    private String defaultMessageForCode(String code) {
        return switch (code) {
            case "INVALID_EMAIL_FORMAT" -> "Formato de email inválido";
            case "WEAK_PASSWORD" -> "Contraseña débil";
            case "EMAIL_ALREADY_EXISTS" -> "Email ya registrado";
            case "USER_NOT_FOUND" -> "Usuario no encontrado";
            case "INVALID_CREDENTIALS" -> "Credenciales inválidas";
            case "MALFORMED_REQUEST" -> "Solicitud mal formada";
            case "UNEXPECTED_ERROR" -> "Error inesperado";
            default -> "Error inesperado";
        };
    }

    private record ParsedError(String code, HttpStatus httpStatus, String userMessage) {}
}
