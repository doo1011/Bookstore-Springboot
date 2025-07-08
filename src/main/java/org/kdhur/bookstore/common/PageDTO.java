package org.kdhur.bookstore.common;

import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@NoArgsConstructor
public class PageDTO<T> {
    private List<T> content;
    private boolean last;
    private boolean first;
    private int totalPages;
    private long totalElements;
    private int pageNumber;
    private int pageSize;
    private int numberOfElements;
    private long offset;
    private boolean empty;
    private boolean sorted;
    private boolean paged;

    public PageDTO(List<T> content, boolean last, boolean first, int totalPages, long totalElements, int pageNumber, int pageSize, int numberOfElements, long offset, boolean empty, boolean sorted, boolean paged) {
        this.content = content;
        this.last = last;
        this.first = first;
        this.totalPages = totalPages;
        this.totalElements = totalElements;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.numberOfElements = numberOfElements;
        this.offset = offset;
        this.empty = empty;
        this.sorted = sorted;
        this.paged = paged;
    }

    public static <T> PageDTO<T> create(Page<T> page) {
        return new PageDTO<>(
                page.getContent(),
                page.isLast(),
                page.isFirst(),
                page.getTotalPages(),
                page.getTotalElements(),
                page.getNumber(),
                page.getSize(),
                page.getNumberOfElements(),
                page.getPageable().getOffset(),
                page.isEmpty(),
                page.getSort().isSorted(),
                page.getPageable().isPaged()
        );
    }
}
