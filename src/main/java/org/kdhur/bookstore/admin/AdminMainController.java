package org.kdhur.bookstore.admin;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.exception.BusinessException;
import org.kdhur.bookstore.user.member.dto.SignInDTO;
import org.kdhur.bookstore.user.member.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminMainController {
    private final MemberService memberService;

    @GetMapping("/main")
    public String viewMainPage() {
        return "admin/admin-main";
    }

    @PostMapping("/sign-in")
    public String signIn(SignInDTO signInDTO, HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            memberService.signIn(signInDTO);
            session.setAttribute("username", signInDTO.getUsername());

            return "redirect:/admin/book-list";
        } catch (BusinessException ex) {
            redirectAttributes.addFlashAttribute("errorMsg", ex.getMessage());

            return "redirect:/admin/main";
        }
    }
}
