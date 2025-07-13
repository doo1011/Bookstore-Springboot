package org.kdhur.bookstore.user.member.repository;

import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.common.BaseSearchRepository;

public interface MemberRepositoryCustom extends BaseSearchRepository<AdminMemberSearchCondition, AdminMemberDTO>{
    void updatePassword(String username, String newPassword);
}
