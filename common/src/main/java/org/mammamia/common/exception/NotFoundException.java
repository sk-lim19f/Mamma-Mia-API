package org.mammamia.common.exception;

import org.mammamia.common.exception.type.ErrorCode;
import org.springframework.http.HttpStatus;

public class NotFoundException extends ClientErrorException {

    public NotFoundException(ErrorCode code) {
        super(code, HttpStatus.NOT_FOUND, null);
    }

    public NotFoundException(ErrorCode code, Object data) {
        super(code, HttpStatus.NOT_FOUND, data);
    }
}
