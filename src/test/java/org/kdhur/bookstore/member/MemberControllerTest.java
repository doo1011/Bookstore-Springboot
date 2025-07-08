package org.kdhur.bookstore.member;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.kdhur.bookstore.admin.member.dto.AdminMemberDTO;
import org.kdhur.bookstore.common.PageDTO;
import org.kdhur.bookstore.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
@Transactional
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
                        .param("username", "kdhur1")
                        .param("password", "1234"))
                .andExpect(status().isCreated());
    }

    @Test
    void 회원가입_여러명_테스트() throws Exception {
        for (int i = 1; i <= 30; i++) {
            String username = "kdhur" + i;
            mockMvc.perform(post("/api/member/sign-up/submit")
                            .param("username", username)
                            .param("password", "1234"))
                    .andExpect(status().isCreated());
            Thread.sleep(1000);
        }
    }

    @Test
    void 회원_목록_첫_페이지_조회_테스트() throws Exception {
        for (int i = 1; i <= 30; i++) {
            String username = "kdhur" + i;
            mockMvc.perform(post("/api/member/sign-up/submit")
                            .param("username", username)
                            .param("password", "1234"))
                    .andExpect(status().isCreated()); // 또는 원하는 status 체크
        }

        ObjectMapper mapper = new ObjectMapper();

        MvcResult result = mockMvc.perform(get("/api/admin/member/list")
                        .param("page", "0")
                        .param("size", "30")
                        .param("sort", "registeredAt,desc"))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        Result<PageDTO<AdminMemberDTO>> responseDto = mapper.readValue(body, new TypeReference<>(){});

        assertEquals(30, responseDto.getData().getContent().size());
        assertEquals(0, responseDto.getData().getPageNumber());
        assertEquals(true, responseDto.getData().isFirst());
    }

    @Test
    void 회원_목록_마지막_페이지_조회_테스트() throws Exception {
        for (int i = 1; i <= 30; i++) {
            String username = "kdhur" + i;
            mockMvc.perform(post("/api/member/sign-up/submit")
                            .param("username", username)
                            .param("password", "1234"))
                    .andExpect(status().isCreated()); // 또는 원하는 status 체크
        }

        ObjectMapper mapper = new ObjectMapper();

        MvcResult result = mockMvc.perform(get("/api/admin/member/list")
                        .param("page", "1")
                        .param("size", "30")
                        .param("sort", "registeredAt,desc"))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        Result<PageDTO<AdminMemberDTO>> responseDto = mapper.readValue(body, new TypeReference<>(){});

        assertEquals(2, responseDto.getData().getContent().size());
        assertEquals(1, responseDto.getData().getPageNumber());
        assertEquals(true, responseDto.getData().isLast());
    }

    @Test
    void 회원_목록_정렬_테스트() throws Exception {
        for (int i = 1; i <= 30; i++) {
            String username = "kdhur" + i;
            mockMvc.perform(post("/api/member/sign-up/submit")
                            .param("username", username)
                            .param("password", "1234"))
                    .andExpect(status().isCreated()); // 또는 원하는 status 체크
        }

        ObjectMapper mapper = new ObjectMapper();

        MvcResult result = mockMvc.perform(get("/api/admin/member/list")
                        .param("page", "0")
                        .param("size", "30")
                        .param("sort", "username,desc"))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        Result<PageDTO<AdminMemberDTO>> responseDto = mapper.readValue(body, new TypeReference<>(){});
        List<AdminMemberDTO> adminMemberDTOs = responseDto.getData().getContent();

        List<String> usernames = adminMemberDTOs.stream()
                .map(AdminMemberDTO::getUsername)
                .collect(Collectors.toList());

        List<String> sorted = new ArrayList<>(usernames);
        sorted.sort(Comparator.reverseOrder());

        assertEquals(sorted, usernames, "username이 내림차순으로 정렬되어 있어야 한다");
    }

    @Test
    void 회원_목록_검색_테스트() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        MvcResult result = mockMvc.perform(get("/api/admin/member/list")
                        .param("page", "0")
                        .param("size", "30")
                        .param("sort", "registeredAt,desc")
                        .param("username", "kdhur"))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        Result<PageDTO<AdminMemberDTO>> responseDto = mapper.readValue(body, new TypeReference<>(){});

        assertEquals(1, responseDto.getData().getContent().size());
        assertEquals("kdhur", responseDto.getData().getContent().get(0).getUsername());
    }

    @Test
    void 회원_목록_빈_페이지_조회_검색_테스트() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        MvcResult result = mockMvc.perform(get("/api/admin/member/list")
                        .param("page", "0")
                        .param("size", "30")
                        .param("sort", "registeredAt,desc")
                        .param("username", "1"))
                .andExpect(status().isOk())
                .andReturn();
        String body = result.getResponse().getContentAsString();

        Result<PageDTO<AdminMemberDTO>> responseDto = mapper.readValue(body, new TypeReference<>(){});

        assertEquals(0, responseDto.getData().getContent().size());
        assertEquals(0, responseDto.getData().getPageNumber());
    }

    @Test
    void 회원_목록_뷰_첫로딩_테스트() throws Exception {
        MvcResult result = mockMvc.perform(get("/admin/member-list")
                        .param("page", "0")
                        .param("size", "30")
                        .param("sort", "registeredAt,desc")
                        .param("username", "1"))
                .andExpect(status().isOk())
                .andReturn();

        ModelAndView mav = result.getModelAndView();
        Map<String, Object> model = mav.getModel();
        String viewName = mav.getViewName();

        assertEquals("admin/member/admin-member-list", viewName);
    }
}
