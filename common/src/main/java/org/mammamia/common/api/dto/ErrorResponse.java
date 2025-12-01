package org.mammamia.common.api.dto;

import org.mammamia.common.exception.ClientErrorException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.util.MessageUtil;

public record ErrorResponse(
    ErrorCode code,
    String message,
    String errorMessage,
    Object data
) {
    public static ErrorResponse from(ClientErrorException e) {
        String message = MessageUtil.getMessage(e.getCode().getErrorMessage());
        String errorMessage = e.getCode().getErrorMessage() != null
            ? MessageUtil.getMessage(e.getCode().getErrorMessage())
            : message;

        return new ErrorResponse(
            e.getCode(),
            message,
            errorMessage,
            e.getData()
        );
    }

    public static ErrorResponse from(ErrorCode code) {
        String message = MessageUtil.getMessage(code.getErrorMessage());
        return new ErrorResponse(
            code,
            message,
            message,
            null
        );
    }
}
