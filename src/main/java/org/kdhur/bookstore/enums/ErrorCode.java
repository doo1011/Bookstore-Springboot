package org.kdhur.bookstore.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNKNOWN_ERROR(500, "알 수 없는 오류가 발생했습니다."),
    USER_NOT_FOUND(401, "사용자를 찾을 수 없습니다."),
    PASSWORD_MISMATCH(401, "비밀번호가 틀렸습니다."),
    EMAIL_DUPLICATE(409, "이미 사용 중인 이메일입니다."),
    USERNAME_DUPLICATE(409, "이미 사용 중인 아이디입니다."),
    ACCESS_DENIED(403, "접근 권한이 없습니다."),
    CODE_MISMATCH(401, "이메일 인증 코드가 다릅니다.");

    private final int status;
    private final String message;
}
