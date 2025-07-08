package org.kdhur.bookstore.admin.member.repository;

import org.kdhur.bookstore.admin.member.dto.AdminMemberDto;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminMemberRepositoryCustom {
    Page<AdminMemberDto> findMemberList(AdminMemberSearchCondition condition, Pageable pageable);
}
