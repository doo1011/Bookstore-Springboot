package org.kdhur.bookstore.user.member.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kdhur.bookstore.exception.BusinessException;
import org.kdhur.bookstore.user.member.domain.Member;
import org.kdhur.bookstore.user.member.dto.SignInDTO;
import org.kdhur.bookstore.user.member.dto.SignUpDTO;
import org.kdhur.bookstore.user.member.repository.MemberRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import static org.kdhur.bookstore.exception.ErrorCode.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberService {
    private final MemberRepository memberRepository;
    private final JavaMailSender javaMailSender;

    public void signIn(SignInDTO signInDTO) {
        Member member = memberRepository.findByUsername(signInDTO.getUsername());

        if (!member.verifyPassword(signInDTO.getPassword())) {
            throw new BusinessException(PASSWORD_MISMATCH);
        }
    }

    public void checkDuplicateUsername(String username) {
        if (memberRepository.existsByUsername(username)) {
            throw new BusinessException(USERNAME_DUPLICATE);
        }
    }

    public void checkDuplicateEmail(String email) {
        if (memberRepository.existsByEmail(email)) {
            throw new BusinessException(EMAIL_DUPLICATE);
        }
    }

    public void signUp(SignUpDTO signUpDTO) {
        Member member = Member.builder()
                .username(signUpDTO.getUsername())
                .password(signUpDTO.getPassword())
                .email(signUpDTO.getEmail())
                .phone(signUpDTO.getPhone())
                .telephone(signUpDTO.getTelephone())
                .address(signUpDTO.getAddress())
                .detailAddress(signUpDTO.getDetailAddress())
                .postalCode(signUpDTO.getPostalCode())
                .name(signUpDTO.getName())
                .termsAgreeYn(signUpDTO.getTermsAgreeYn())
                .emailRecvAgreeYn(signUpDTO.getEmailRecvAgreeYn())
                .gender(signUpDTO.getGender())
                .job(signUpDTO.getJob())
                .marriedYn(signUpDTO.getMarriedYn())
                .hasChildYn(signUpDTO.getHasChildYn())
                .build();

        member.setStatus();
        member.setRegisteredAt();
        member.setGrade();

        memberRepository.save(member);
    }

    public String sendAuthCode(String email) {
        String code = generateRandomCode();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("[Bookstore] 이메일 인증번호 발송");
        message.setText(code);

        javaMailSender.send(message);

        return code;
    }

    private String generateRandomCode() {
        int code = (int) (Math.random() * 900000) + 100000; // 6자리 숫자
        return String.valueOf(code);
    }

    public boolean verifyAuthCode(String inputCode, String sessionCode) {
        return inputCode != null && inputCode.equals(sessionCode);
    }
}
