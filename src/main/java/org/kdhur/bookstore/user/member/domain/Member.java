package org.kdhur.bookstore.user.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.kdhur.bookstore.enums.member.MemberGrade;
import org.kdhur.bookstore.enums.member.MemberStatus;
import org.kdhur.bookstore.user.member.dto.MemberDetailDTO;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member implements UserDetails {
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
    private int grade;
    private String lastLoginAt;

    public void setStatus() {
        this.memberStatus = "M01";
    }

    public void setGrade() {
        this.grade = 1;
    }

    public void setRegisteredAt() {
        this.registeredAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).toString();
    }

    public MemberDetailDTO toMemberDetailDTO() {
        return MemberDetailDTO.builder()
                .id(id)
                .name(this.name)
                .phone(this.phone)
                .email(this.email)
                .address(this.address)
                .detailAddress(this.detailAddress)
                .postalCode(this.postalCode)
                .registeredAt(this.registeredAt)
                .lastLoginAt(this.lastLoginAt)
                .grade(MemberGrade.fromCode(this.grade))
                .status(MemberStatus.fromCodeToDesc(this.memberStatus))
                .build();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return "{noop}" + this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public String toString() {
        return "Member{id=" + id + ", username='" + username + "'}";
    }
}
