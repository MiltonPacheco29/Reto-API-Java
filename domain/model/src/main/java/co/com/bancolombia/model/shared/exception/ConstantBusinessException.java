package co.com.bancolombia.model.shared.exception;

import co.com.bancolombia.ecs.model.management.ErrorManagement;
import co.com.bancolombia.model.shared.exception.model.BusinessCode;
import co.com.bancolombia.model.shared.exception.model.CodeLog;
import co.com.bancolombia.model.shared.exception.model.CodeMessage;
import co.com.bancolombia.model.shared.exception.model.InternalMessage;

import static java.net.HttpURLConnection.*;

public enum ConstantBusinessException implements ErrorManagement {
    DEFAULT_EXCEPTION(HTTP_INTERNAL_ERROR,
            CodeMessage.SERVICE_ERROR_MESSAGE,
            BusinessCode.SA500_01,
            InternalMessage.UNKNOWN_ERROR,
            CodeLog.LOG404_00),
    MALFORMED_REQUEST_EXCEPTION(HTTP_BAD_REQUEST,
            CodeMessage.MALFORMED_REQUEST_MESSAGE,
            BusinessCode.ER400_01,
            InternalMessage.MALFORMED_REQUEST_ERROR,
            CodeLog.ER400_01_01),;

    private final Integer status;
    private final String message;
    private final String errorCode;
    private final String internalMessage;
    private final String logCode;

    ConstantBusinessException(Integer status, String message, String errorCode, String internalMessage,
                              String logCode) {
        this.status = status;
        this.message = message;
        this.errorCode = errorCode;
        this.internalMessage = internalMessage;
        this.logCode = logCode;
    }

    @Override
    public Integer getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String getInternalMessage() {
        return internalMessage;
    }

    @Override
    public String getLogCode() {
        return logCode;
    }
}
