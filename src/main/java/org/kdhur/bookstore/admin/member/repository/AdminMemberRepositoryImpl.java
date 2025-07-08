package org.kdhur.bookstore.admin.member.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDto;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.admin.member.dto.QAdminMemberDto;
import org.kdhur.bookstore.user.member.domain.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.kdhur.bookstore.common.QueryUtil.getOrderSpecifiers;
import static org.kdhur.bookstore.user.member.domain.QMember.member;

@Repository
@RequiredArgsConstructor
public class AdminMemberRepositoryImpl implements AdminMemberRepositoryCustom {
    private final JPAQueryFactory queryFactory;

    public Page<AdminMemberDto> findMemberList(AdminMemberSearchCondition condition, Pageable pageable) {
        BooleanExpression[] conditions = condition.toPredicates(member);

        List<AdminMemberDto> results = queryFactory
                .select(new QAdminMemberDto(
                        member.username,
                        member.name,
                        member.memberStatus,
                        member.email,
                        member.registeredAt,
                        member.grade))
                .from(member)
                .where(conditions)
                .orderBy(getOrderSpecifiers(Member.class, "member", pageable))
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return PageableExecutionUtils.getPage(results, pageable, () -> queryFactory
                .select(member.count())
                .from(member)
                .where(conditions)
                .fetchOne());
    }
}
