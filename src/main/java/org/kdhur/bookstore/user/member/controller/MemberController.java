package org.kdhur.bookstore.user.member.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kdhur.bookstore.exception.BusinessException;
import org.kdhur.bookstore.user.member.dto.SignInDTO;
import org.kdhur.bookstore.user.member.dto.SignUpDTO;
import org.kdhur.bookstore.user.member.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/sign-up")
    public String viewSignUpPage(HttpServletRequest request) {
        String referer = request.getHeader("Referer");

        // 로그인 화면에서만 접근하도록 제한
        if (referer == null || !referer.contains("/sign-in")) {
            return "redirect:/sign-in"; // 로그인 화면으로 리다이렉트
        }

        return "user/member/signup";
    }

    @GetMapping("/sign-in")
    public String viewSignInPage() {
        return "user/member/signin";
    }

    @GetMapping("/sign-out")
    public String signOut(HttpSession session) {
        session.removeAttribute("username");
        return "redirect:/main";
    }

    @PostMapping("/sign-in/submit")
    public String signIn(SignInDTO signInDTO, HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            memberService.signIn(signInDTO);
            session.setAttribute("username", signInDTO.getUsername());

            return "redirect:/main";
        } catch (BusinessException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());

            return "redirect:/sign-in";
        }
    }

    @PostMapping("/sign-up/submit")
    public String signUp(SignUpDTO signUpDTO, RedirectAttributes redirectAttributes) {
        try {
            memberService.signUp(signUpDTO);
            return "redirect:/sign-in";
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());
            return "redirect:/sign-in";
        }
    }
}
