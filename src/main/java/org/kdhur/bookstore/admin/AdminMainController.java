package org.kdhur.bookstore.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminMainController {
    @GetMapping("/main")
    public String viewMainPage() {
        return "admin/admin-main";
    }
}
