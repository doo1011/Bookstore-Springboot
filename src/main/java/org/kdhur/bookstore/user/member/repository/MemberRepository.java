package org.kdhur.bookstore.user.member.repository;

import org.kdhur.bookstore.user.member.domain.Member;
import org.springframework.data.repository.CrudRepository;

public interface MemberRepository extends CrudRepository<Member, Long>, MemberRepositoryCustom {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    Member findByUsername(String username);
}
