package org.kdhur.bookstore.user.member.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpDTO {
    private String username;
    private String password;
    private String email;
    private String phone;
    private String telephone;
    private String address;
    private String detailAddress;
    private String postalCode;
    private String name;
    private String termsAgreeYn;
    private String emailRecvAgreeYn;
    private String gender;
    private String job;
    private String marriedYn;
    private String hasChildYn;
    private String birthdate;
}
