package org.kdhur.bookstore.common;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CommonService {
    public <C extends BaseSearchCondition<?>, D> PageDTO<D> getSearchResult(BaseSearchRepository<C, D> repository, C condition, Pageable pageable) {
        return PageDTO.of(repository.search(condition, pageable));
    }
}
