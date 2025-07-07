package org.kdhur.bookstore.user.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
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
    private String registeredAt;
    private String gender;
    private String job;
    private String birthdate;
    private String marriedYn;
    private String hasChildYn;
    private String memberStatus;
    private String grade;
    private String lastLoginAt;

    public boolean verifyPassword(String password) {
        return this.password.equals(password);
    }

    public void setStatus() {
        this.memberStatus = "M01";
    }

    public void setGrade() {
        this.grade = "1";
    }

    public void setRegisteredAt() {
        this.registeredAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).toString();
    }
}
