package org.kdhur.bookstore.user.member.repository;

public interface MemberRepositoryCustom {
    void updatePassword(String username, String newPassword);
}
