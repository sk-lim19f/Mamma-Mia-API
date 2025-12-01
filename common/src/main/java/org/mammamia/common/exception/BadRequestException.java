package org.mammamia.common.exception;

import org.mammamia.common.exception.type.ErrorCode;
import org.springframework.http.HttpStatus;

public class BadRequestException extends ClientErrorException {

    public BadRequestException(ErrorCode code) {
        super(code, HttpStatus.BAD_REQUEST, null);
    }

    public BadRequestException(ErrorCode code, Object data) {
        super(code, HttpStatus.BAD_REQUEST, data);
    }
}
