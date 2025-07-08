package org.kdhur.bookstore.admin.member.dto;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.kdhur.bookstore.enums.member.MemberGrade;
import org.kdhur.bookstore.enums.member.MemberStatus;

@Getter
@NoArgsConstructor
public class AdminMemberDTO {
    private long id;
    private String username;
    private String name;
    private String email;
    private String memberStatus;
    private MemberGrade grade;
    private String registeredAt;

    @QueryProjection
    public AdminMemberDTO(long id, String username, String name, String memberStatus, String email, String registeredAt, int grade) {
        this.id = id;
        this.username = username;
        this.name = name;
        this.memberStatus = MemberStatus.fromCodeToDesc(memberStatus);
        this.email = email;
        this.registeredAt = registeredAt;
        this.grade = MemberGrade.fromCode(grade);
    }
}
