package org.kdhur.bookstore.user.member.dto;

import lombok.Getter;

@Getter
public class MemberDTO {
    private String username;
    private String name;
    private String registeredAt;
    private String memberStatus;
    private String email;
    private String grade;
}
