package org.kdhur.bookstore.auth;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.kdhur.bookstore.admin.AdminRepository;
import org.kdhur.bookstore.exception.BusinessException;
import org.kdhur.bookstore.user.member.repository.MemberRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import static org.kdhur.bookstore.enums.ErrorCode.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final MemberRepository memberRepository;
    private final AdminRepository adminRepository;
    private final HttpServletRequest request;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String uri = request.getRequestURI();

        if (uri.startsWith("/admin")) {
            return adminRepository.findByUsername(username).orElseThrow(() -> new BusinessException(USER_NOT_FOUND));
        } else {
            return memberRepository.findByUsername(username).orElseThrow(() -> new BusinessException(USER_NOT_FOUND));
        }
    }
}
