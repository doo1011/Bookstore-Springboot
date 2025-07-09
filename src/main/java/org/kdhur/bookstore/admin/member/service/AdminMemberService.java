package org.kdhur.bookstore.admin.member.service;

import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDto;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.admin.member.repository.AdminMemberRepositoryCustom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminMemberService {
    private final AdminMemberRepositoryCustom adminMemberRepository;

    public Page<AdminMemberDto> getMemberList(AdminMemberSearchCondition condition, Pageable pageable) {
        return adminMemberRepository.findMemberList(condition, pageable);
    }
}
