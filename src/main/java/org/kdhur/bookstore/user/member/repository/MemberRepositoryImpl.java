package org.kdhur.bookstore.user.member.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.admin.member.dto.QAdminMemberDTO;
import org.kdhur.bookstore.user.member.domain.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;

import java.util.List;

import static org.kdhur.bookstore.common.QueryUtil.getOrderSpecifiers;
import static org.kdhur.bookstore.user.member.domain.QMember.member;

@RequiredArgsConstructor
public class MemberRepositoryImpl implements MemberRepositoryCustom {
    private final JPAQueryFactory queryFactory;

    @Override
    public void updatePassword(String username, String newPassword) {
        queryFactory.update(member)
                .set(member.password, newPassword)
                .where(member.username.eq(username))
                .execute();
    }

    @Override
    public Page<AdminMemberDTO> search(AdminMemberSearchCondition condition, Pageable pageable) {
        BooleanExpression[] conditions = condition.toPredicates(member);

        List<AdminMemberDTO> results = queryFactory
                .select(new QAdminMemberDTO(
                        member.id,
                        member.username,
                        member.name,
                        member.memberStatus,
                        member.email,
                        member.registeredAt,
                        member.grade))
                .from(member)
                .where(conditions)
                .orderBy(getOrderSpecifiers(Member.class, member.getMetadata().getName(), pageable))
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
