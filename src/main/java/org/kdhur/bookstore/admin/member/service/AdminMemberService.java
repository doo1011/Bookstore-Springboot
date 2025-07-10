package org.kdhur.bookstore.admin.member.service;

import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.common.PageDTO;
import org.kdhur.bookstore.user.member.dto.MemberDetailDTO;
import org.kdhur.bookstore.user.member.repository.MemberRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminMemberService {
    private final MemberRepository memberRepository;

    public PageDTO<AdminMemberDTO> getMemberList(AdminMemberSearchCondition condition, Pageable pageable) {
        return PageDTO.create(memberRepository.findMemberList(condition, pageable));
    }

    public MemberDetailDTO getMemberDetail(Long id) {
        return memberRepository
                .findById(id)
                .orElseThrow()
                .toMemberDetailDTO();
    }
}
