package org.kdhur.bookstore.member.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.common.Result;
import org.kdhur.bookstore.member.dto.SignInDTO;
import org.kdhur.bookstore.member.dto.SignUpDTO;
import org.kdhur.bookstore.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/sign-up")
    public String viewSignUpPage(HttpServletRequest request) {
        String referer = request.getHeader("Referer");

        // 로그인 화면에서만 접근하도록 제한
        if (referer == null || !referer.contains("/login")) {
            return "redirect:/sign-in"; // 로그인 화면으로 리다이렉트
        }

        return "member/signup";
    }

    @GetMapping("/sign-in")
    public String viewSignInPage() {
        return "member/signin";
    }

    @GetMapping("/sign-out")
    public String signOut(HttpSession session) {
        session.removeAttribute("username");
        return "redirect:/main";
    }

    @PostMapping("/check-username")
    @ResponseBody
    public ResponseEntity<Boolean> isUsernameDuplicated(String username){
        return new ResponseEntity<>(memberService.checkDuplicateUsername(username).getData(), HttpStatus.OK);
    }

    @PostMapping("/check-email")
    @ResponseBody
    public ResponseEntity<Boolean> isEmailDuplicated(String email){
        return new ResponseEntity<>(memberService.checkDuplicateEmail(email).getData(), HttpStatus.OK);
    }

    @PostMapping("/sign-up/submit")
    @ResponseBody
    public ResponseEntity signUp(SignUpDTO signUpDTO) {
        Result res = memberService.signUp(signUpDTO);
        if (!res.getSuccess()) {
            throw new RuntimeException(res.getErrorMessage());
        }
        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/email/send-auth-code")
    @ResponseBody
    public ResponseEntity sendAuthCode(String email, HttpSession session) {
        String code = memberService.sendAuthCode(email).getData();

        session.setAttribute("emailCode", code);
        session.setAttribute("emailTarget", email);
        session.setMaxInactiveInterval(60 * 3);

        return new ResponseEntity(HttpStatus.OK);
    }

    @PostMapping("/email/verify-code")
    @ResponseBody
    public ResponseEntity<Boolean> verifyEmail(String code, HttpSession session) {
        String sessionCode = (String) session.getAttribute("emailCode");

        return new ResponseEntity<>(memberService.verifyAuthCode(code, sessionCode).getData(), HttpStatus.OK);
    }

    @PostMapping("/sign-in/submit")
    public String signIn(SignInDTO signInDTO, HttpSession session/*, RedirectAttributes redirectAttributes*/) {
        Result<Boolean> res = memberService.signIn(signInDTO);

        if (res.getData()) {
            session.setAttribute("username", signInDTO.getUsername());
            return "redirect:/main";
        } else {
//            redirectAttributes.addFlashAttribute("status", status.getStatus());
            return "redirect:/sign-in";
        }
    }
}
