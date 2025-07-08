package org.kdhur.bookstore.admin.member.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;

@Getter
public class AdminMemberDto {
    private String username;
    private String name;
    private String email;
    private String memberStatus;
    private int grade;
    private String registeredAt;

    @QueryProjection
    public AdminMemberDto(String username, String name, String memberStatus, String email, String registeredAt, int grade) {
        this.username = username;
        this.name = name;
        this.memberStatus = memberStatus;
        this.email = email;
        this.registeredAt = registeredAt;
        this.grade = grade;
    }
}
