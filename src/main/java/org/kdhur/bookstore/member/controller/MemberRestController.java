package org.kdhur.bookstore.member.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.common.SuccessStatus;
import org.kdhur.bookstore.member.dto.SignUpDTO;
import org.kdhur.bookstore.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class MemberRestController {
    private final MemberService memberService;

    @PostMapping("/check-username")
    @SuccessStatus(value = HttpStatus.NO_CONTENT)
    public void isUsernameDuplicated(String username) {
        memberService.checkDuplicateUsername(username);
    }

    @PostMapping("/check-email")
    @SuccessStatus(value = HttpStatus.NO_CONTENT)
    public void isEmailDuplicated(String email){
        memberService.checkDuplicateEmail(email);
    }

    @PostMapping("/sign-up/submit")
    @SuccessStatus(value = HttpStatus.CREATED)
    public void signUp(SignUpDTO signUpDTO) {
        memberService.signUp(signUpDTO);
    }

    @PostMapping("/email/send-auth-code")
    public void sendAuthCode(String email, HttpSession session) {
        String code = memberService.sendAuthCode(email);

        session.setAttribute("emailCode", code);
        session.setAttribute("emailTarget", email);
        session.setMaxInactiveInterval(60 * 3);
    }

    @PostMapping("/email/verify-code")
    @SuccessStatus(value = HttpStatus.NO_CONTENT)
    public void verifyEmail(String code, HttpSession session) {
        String sessionCode = (String) session.getAttribute("emailCode");
        memberService.verifyAuthCode(code, sessionCode);
    }
}
