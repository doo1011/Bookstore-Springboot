package org.kdhur.bookstore.user.member.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.common.Result;
import org.kdhur.bookstore.user.member.dto.SignUpDTO;
import org.kdhur.bookstore.user.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class MemberRestController {
    private final MemberService memberService;

    @PostMapping("/check-username")
    public ResponseEntity<Result<Void>> isUsernameDuplicated(String username) {
        memberService.checkDuplicateUsername(username);

        return ResponseEntity.ok().body(Result.success());
    }

    @PostMapping("/check-email")
    public ResponseEntity<Result<Void>> isEmailDuplicated(String email){
        memberService.checkDuplicateEmail(email);

        return ResponseEntity.ok().body(Result.success());
    }

    @PostMapping("/sign-up/submit")
    public ResponseEntity<Result<Void>> signUp(SignUpDTO signUpDTO) {
        memberService.signUp(signUpDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(Result.success());
    }

    @PostMapping("/email/send-auth-code")
    public ResponseEntity<Result<Void>> sendAuthCode(String email, HttpSession session) {
        String code = memberService.sendAuthCode(email);

        session.setAttribute("emailCode", code);
        session.setAttribute("emailTarget", email);
        session.setMaxInactiveInterval(60 * 3);

        return ResponseEntity.ok().body(Result.success());
    }

    @PostMapping("/email/verify-code")
    public ResponseEntity<Result<Void>> verifyEmail(String code, HttpSession session) {
        String sessionCode = (String) session.getAttribute("emailCode");
        memberService.verifyAuthCode(code, sessionCode);

        return ResponseEntity.ok().body(Result.success());
    }
}
