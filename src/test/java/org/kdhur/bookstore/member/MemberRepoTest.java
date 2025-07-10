package org.kdhur.bookstore.member;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.kdhur.bookstore.config.JpaConfig;
import org.kdhur.bookstore.user.member.domain.Member;
import org.kdhur.bookstore.user.member.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(JpaConfig.class)
@Slf4j
public class MemberRepoTest {
    @Autowired
    private MemberRepository memberRepository;

    @Test
    void 아이디로_회원_찾기_테스트() {
        Optional<Member> result = memberRepository.findByUsername("kdhur");

        log.debug("result={}", result);

        assertThat(result).isNotNull();
    }
}
