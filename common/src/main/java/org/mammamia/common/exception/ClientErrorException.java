package org.mammamia.common.exception;

import lombok.Getter;
import org.mammamia.common.exception.type.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
public abstract class ClientErrorException extends RuntimeException {

    private final ErrorCode code;
    private final HttpStatus httpStatus;
    private final Object data;

    protected ClientErrorException(ErrorCode code, HttpStatus httpStatus, Object data) {
        super(code.getErrorMessage());
        this.code = code;
        this.httpStatus = httpStatus;
        this.data = data;
    }

    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
