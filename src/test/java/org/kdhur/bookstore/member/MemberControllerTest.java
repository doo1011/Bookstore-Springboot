package org.kdhur.bookstore.member;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
@Slf4j
public class MemberControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void 아이디_중복검사_실패_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/member/check-username")
                                .param("username", "kdhur"))
                        .andExpect(status().is4xxClientError())
                        .andReturn();

        String body = result.getResponse().getContentAsString();
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.readValue(body, new TypeReference<>() {});

        assertEquals("USERNAME_DUPLICATE", map.get("errorCode"));
        assertEquals("이미 사용 중인 아이디입니다.", map.get("message"));
        assertEquals(false, map.get("success"));
    }

    @Test
    void 아이디_중복검사_통과_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/member/check-username")
                        .param("username", "kdhur1234"))
                .andExpect(status().isOk())
                .andReturn();

        String body = result.getResponse().getContentAsString();
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.readValue(body, new TypeReference<>() {});

        assertEquals(true, map.get("success"));
    }

    @Test
    void 이메일_중복검사_실패_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/member/check-email")
                                .param("email", "1kdhur2@naver.com"))
                        .andExpect(status().is4xxClientError())
                        .andReturn();

        String body = result.getResponse().getContentAsString();
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.readValue(body, new TypeReference<>() {});

        assertEquals("EMAIL_DUPLICATE", map.get("errorCode"));
        assertEquals("이미 사용 중인 이메일입니다.", map.get("message"));
        assertEquals(false, map.get("success"));
    }

    @Test
    void 인증메일_전송_테스트() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/member/email/send-auth-code")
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
        mockMvc.perform(post("/api/member/email/send-auth-code")
                        .param("email", "1kdhur2@gmail.com")
                    .session(session))
                .andExpect(status().isOk());

        String code = session.getAttribute("emailCode").toString();
        log.debug("code={}", code);

        MvcResult result = mockMvc.perform(post("/api/member/email/verify-code")
                        .param("code", code)
                        .session(session))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.readValue(body, new TypeReference<>() {});

        assertEquals(true, map.get("success"));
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
        mockMvc.perform(post("/api/member/sign-up/submit")
                        .param("username", "kdhur10")
                        .param("password", "1234"))
                .andExpect(status().isCreated());
    }
}
