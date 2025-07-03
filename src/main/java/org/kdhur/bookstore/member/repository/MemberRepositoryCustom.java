package org.kdhur.bookstore.member.repository;

public interface MemberRepositoryCustom {
    void updatePassword(String username, String newPassword);
}
