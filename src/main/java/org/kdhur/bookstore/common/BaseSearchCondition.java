package org.kdhur.bookstore.common;

import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class BaseSearchCondition<T extends EntityPath<?>> {
    public abstract BooleanExpression[] toPredicates(T entity);

    // overloading
    protected BooleanExpression eqIfNotNull(StringPath path, String value) {
        return StringUtils.hasText(value) ? path.eq(value) : null;
    }

    // overloading
    protected BooleanExpression eqIfNotNull(NumberPath<Integer> path, Integer value) {
        return value != null ? path.eq(value) : null;
    }

    protected BooleanExpression dateBetween(StringPath path, LocalDate start, LocalDate end) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        if (start != null && end != null) {
            return path.between(start.atStartOfDay().format(formatter), end.atTime(23,59,59).format(formatter));
        } else if (start != null) {
            return path.goe(start.atStartOfDay().format(formatter));
        } else if (end != null) {
            return path.loe(end.atTime(23,59,59).format(formatter));
        }
        return null;
    }
}
