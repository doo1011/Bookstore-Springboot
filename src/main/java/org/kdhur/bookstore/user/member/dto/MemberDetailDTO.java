package org.kdhur.bookstore.user.member.dto;

import lombok.Getter;

@Getter
public class MemberDetailDTO {
    private String name;
    private String phone;
    private String email;
    private String address;
    private String detailAddress;
    private String postalCode;
    private String registeredAt;
    private String lastLoginAt;
    private String grade;
    private String status;
}
