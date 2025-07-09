package org.kdhur.bookstore.admin.member.controller;

import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.admin.member.service.AdminMemberService;
import org.kdhur.bookstore.common.PageDTO;
import org.kdhur.bookstore.user.member.dto.MemberDetailDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminMemberController {
    private final AdminMemberService adminMemberService;

    @GetMapping("/member-list")
    public String getMembers(
            @PageableDefault(size = 30, sort = "registeredAt", direction = Sort.Direction.DESC)
            Pageable pageable,
            Model model
    ) {
        PageDTO<AdminMemberDTO> members = adminMemberService.getMemberList(new AdminMemberSearchCondition(), pageable);

        model.addAttribute("members", members.getContent());
        model.addAttribute("pageInfo", members);
        return "admin/member/admin-member-list";
    }

    @GetMapping("/member-detail/{userId}")
    public String getMemberDetail(
            @PathVariable long userId,
            Model model
    ) {
        MemberDetailDTO member = adminMemberService.getMemberDetail(userId);

        model.addAttribute("member", member);
        return "admin/member/admin-member-detail";
    }
}
