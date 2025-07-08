package org.kdhur.bookstore.enums.member;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MemberGrade {
    SILVER(1), GOLD(2), PLATINUM(4);

    private final int id;
}
