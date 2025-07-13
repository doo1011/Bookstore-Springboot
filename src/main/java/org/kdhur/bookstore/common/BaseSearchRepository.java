package org.kdhur.bookstore.common;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BaseSearchRepository<C extends BaseSearchCondition<?>, D> {
    Page<D> search(C condition, Pageable pageable);
}
