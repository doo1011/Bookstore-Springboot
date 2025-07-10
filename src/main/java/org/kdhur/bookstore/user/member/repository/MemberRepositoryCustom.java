package org.kdhur.bookstore.user.member.repository;

import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MemberRepositoryCustom {
    void updatePassword(String username, String newPassword);
    Page<AdminMemberDTO> findMemberList(AdminMemberSearchCondition condition, Pageable pageable);
}
