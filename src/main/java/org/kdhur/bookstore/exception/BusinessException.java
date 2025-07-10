package org.kdhur.bookstore.exception;

import lombok.Getter;
import org.kdhur.bookstore.enums.ErrorCode;

@Getter
public class BusinessException extends RuntimeException {
    private final ErrorCode errorCode;

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
