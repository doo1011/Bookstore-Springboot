package org.kdhur.bookstore.member.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.member.domain.QMember;

import static org.kdhur.bookstore.member.domain.QMember.member;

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
}
