package org.kdhur.bookstore.admin.member.controller;

import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.admin.member.dto.AdminMemberSearchCondition;
import org.kdhur.bookstore.admin.member.service.AdminMemberService;
import org.kdhur.bookstore.common.PageDTO;
import org.kdhur.bookstore.common.Result;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/member")
@RequiredArgsConstructor
public class AdminMemberRestController {
    private final AdminMemberService adminMemberService;

    @GetMapping("/list")
    public ResponseEntity<Result<PageDTO<AdminMemberDTO>>> getMembers(AdminMemberSearchCondition condition, Pageable pageable) {
        return ResponseEntity
                .ok()
                .body(Result.success(adminMemberService.getMemberList(condition, pageable)));
    }
}
