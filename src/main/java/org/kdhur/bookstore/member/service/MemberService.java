package org.kdhur.bookstore.member.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kdhur.bookstore.common.Result;
import org.kdhur.bookstore.member.domain.Member;
import org.kdhur.bookstore.member.dto.SignInDTO;
import org.kdhur.bookstore.member.dto.SignUpDTO;
import org.kdhur.bookstore.member.repository.MemberRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberService {
    private final MemberRepository memberRepository;
    private final JavaMailSender javaMailSender;

    public Result<Boolean> signIn(SignInDTO signInDTO) {
        try {
            Member member = memberRepository.findByUsername(signInDTO.getUsername());

            if (member.verifyPassword(signInDTO.getPassword())) {
                return Result.success(true);
            } else {
                return Result.success(false);
            }
        } catch (Exception e) {
            return Result.failure("로그인 실패 : " + e.getMessage());
        }
    }

    public Result<Boolean> checkDuplicateUsername(String username) {
        try {
            return Result.success(memberRepository.existsByUsername(username));
        } catch (Exception e) {
            return Result.failure("이메일 중복 확인 실패 : " + e.getMessage());
        }
    }

    public Result<Boolean> checkDuplicateEmail(String email) {
        try {
            return Result.success(memberRepository.existsByEmail(email));
        } catch (Exception e) {
            return Result.failure("이메일 중복 확인 실패 : " + e.getMessage());
        }
    }

    public Result<Void> signUp(SignUpDTO signUpDTO) {
        try {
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

            return Result.success(null);
        } catch (Exception e) {
            return Result.failure("회원 가입 실패 : " + e.getMessage());
        }
    }

    public Result<String> sendAuthCode(String email) {
        try {
            String code = generateRandomCode();

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("[Bookstore] 이메일 인증번호 발송");
            message.setText(code);

            javaMailSender.send(message);

            return Result.success(code);
        } catch (Exception e) {
            return Result.failure("이메일 코드 전송 실패 : " + e.getMessage());
        }
    }

    private String generateRandomCode() {
        int code = (int) (Math.random() * 900000) + 100000; // 6자리 숫자
        return String.valueOf(code);
    }

    public Result<Boolean> verifyAuthCode(String inputCode, String sessionCode) {
        try {
            return Result.success(inputCode != null && inputCode.equals(sessionCode));
        } catch (Exception e) {
            return Result.failure("이메일 코드 검증 실패 : " + e.getMessage());
        }
    }
}
