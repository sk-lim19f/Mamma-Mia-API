package org.mammamia.common.exception;

import org.mammamia.common.exception.type.ErrorCode;
import org.springframework.http.HttpStatus;

public class MethodArgumentNotValidException extends ClientErrorException {

    public MethodArgumentNotValidException(ErrorCode code) {
        super(code, HttpStatus.BAD_REQUEST, null);
    }

    public MethodArgumentNotValidException(ErrorCode code, Object data) {
        super(code, HttpStatus.BAD_REQUEST, data);
    }
}
