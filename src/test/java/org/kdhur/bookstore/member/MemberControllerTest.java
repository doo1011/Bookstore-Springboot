package org.kdhur.bookstore.member;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
@Slf4j
public class MemberControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void 아이디_중복검사_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/check-username")
                                .param("username", "kdhur"))
                        .andExpect(status().isOk())
                        .andReturn();

        String body = result.getResponse().getContentAsString();

        assertEquals("true", body);
    }

    @Test
    void 이메일_중복검사_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/check-email")
                                .param("email", "1kdhur2@naver.com"))
                        .andExpect(status().isOk())
                        .andReturn();

        String body = result.getResponse().getContentAsString();

        assertEquals("true", body);
    }

    @Test
    void 인증메일_전송_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/email/send-auth-code")
                                .param("email", "1kdhur2@gmail.com"))
                        .andExpect(status().isOk())
                        .andReturn();

        MockHttpSession session = (MockHttpSession) result.getRequest().getSession();

        Object code = session.getAttribute("emailCode");
        Object email = session.getAttribute("emailTarget");

        log.debug("code={}", code);
        assertEquals("1kdhur2@gmail.com", email.toString());
    }

    @Test
    void 인증코드_검증_테스트() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/email/send-auth-code")
                        .param("email", "1kdhur2@gmail.com")
                    .session(session))
                .andExpect(status().isOk());

        String code = session.getAttribute("emailCode").toString();
        log.debug("code={}", code);

        MvcResult result = mockMvc.perform(post("/email/verify-code")
                        .param("code", code)
                        .session(session))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        assertEquals("true", body);
    }

    @Test
    void 로그인_테스트() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mockMvc.perform(post("/sign-in/submit")
                        .param("username", "kdhur")
                        .param("password", "1234")
                        .session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/main"));

        String username = session.getAttribute("username").toString();
        log.debug("username={}", username);

        assertEquals("kdhur", username);
    }

    @Test
    void 회원가입_테스트() throws Exception {
        mockMvc.perform(post("/sign-up/submit")
                        .param("username", "kdhur10")
                        .param("password", "1234"))
                .andExpect(status().isOk());
    }
}
