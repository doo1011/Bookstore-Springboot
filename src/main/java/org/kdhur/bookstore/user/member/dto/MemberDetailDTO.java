package org.kdhur.bookstore.user.member.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.kdhur.bookstore.enums.member.MemberGrade;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberDetailDTO {
    private long id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String detailAddress;
    private String postalCode;
    private String registeredAt;
    private String lastLoginAt;
    private MemberGrade grade;
    private String status;
}
