package org.kdhur.bookstore.enums.member;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MemberStatus {
    ACTIVE("M01", "활동"),
    DORMANT("M02", "휴면"),
    SUSPEND("M03", "정지"),
    WITHDRAW("M04", "탈퇴");

    private final String statusCode;
    private final String description;
}
