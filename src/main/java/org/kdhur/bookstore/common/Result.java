package org.kdhur.bookstore.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import org.kdhur.bookstore.exception.ErrorCode;

@Getter
public class Result<T> {
    private final boolean success;
    private final T data;
    private String message;
    private ErrorCode errorCode;
    // metadata 추가 가능

    @JsonCreator
    public Result(
            @JsonProperty("success") boolean success,
            @JsonProperty("data") T data
    ) {
        this.success = success;
        this.data = data;
    }

    private Result(boolean success, T data,  String message,  ErrorCode errorCode) {
        this.success = success;
        this.data = data;
        this.message = message;
        this.errorCode = errorCode;
    }

    // factory method
    public static Result<Void> success() {
        return new Result<>(true, null, null, null);
    }

    // factory method
    public static <T> Result<T> success(T data) {
        return new Result<>(true, data, null, null);
    }

    // factory method
    public static Result<Void> failure(String message, ErrorCode errorCode) {
        return new Result<>(false, null, message, errorCode);
    }
}
