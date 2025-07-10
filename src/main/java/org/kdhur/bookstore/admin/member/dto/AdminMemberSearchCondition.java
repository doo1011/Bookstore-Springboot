package org.kdhur.bookstore.admin.member.dto;

import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.Getter;
import lombok.Setter;
import org.kdhur.bookstore.common.BaseSearchCondition;
import org.kdhur.bookstore.enums.member.MemberGrade;
import org.kdhur.bookstore.enums.member.MemberStatus;
import org.kdhur.bookstore.user.member.domain.QMember;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class AdminMemberSearchCondition extends BaseSearchCondition<QMember> {
    private String username;
    private String name;
    private String email;
    private MemberStatus memberStatus;
    private MemberGrade grade;
    private LocalDate startDate;
    private LocalDate endDate;

    public BooleanExpression[] toPredicates(QMember member) {
        List<BooleanExpression> predicates = new ArrayList<>();

        predicates.add(eqIfNotNull(member.username, this.username));
        predicates.add(eqIfNotNull(member.name, this.name));
        predicates.add(eqIfNotNull(member.email, this.email));
        if (this.memberStatus != null) predicates.add(eqIfNotNull(member.memberStatus, this.memberStatus.getStatusCode()));
        if (this.grade != null) predicates.add(eqIfNotNull(member.grade, this.grade.getId()));
        predicates.add(dateBetween(member.registeredAt, this.startDate, this.endDate));

        return predicates.toArray(BooleanExpression[]::new);
    }
}
