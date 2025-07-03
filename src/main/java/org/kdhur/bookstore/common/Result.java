package org.kdhur.bookstore.common;

import org.kdhur.bookstore.exception.ResultException;

public class Result<T> {
    private final boolean success;
    private final T data;
    private final String errorMessage;

    private Result(boolean success, T data, String errorMessage) {
        this.success = success;
        this.data = data;
        this.errorMessage = errorMessage;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(true, data, null);
    }

    public static <T> Result<T> failure(String errorMessage) {
        return new Result<>(false, null, errorMessage);
    }

    public boolean getSuccess() {
        return success;
    }

    public T getData() {
        if (!success) {
            throw new ResultException("실패한 결과입니다." + errorMessage);
        }
        if (data == null) {
            throw new ResultException("Void 타입은 데이터가 null 입니다.");
        }
        return data;
    }

    public String getErrorMessage() {
        if (success) {
            throw new ResultException("성공한 결과에서는 에러 메시지에 접근할 수 없습니다.");
        }
        return errorMessage;
    }
}
