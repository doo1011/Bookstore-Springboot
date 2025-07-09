package org.kdhur.bookstore.common;

import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.PathBuilder;
import org.springframework.data.domain.Pageable;

public class QueryUtil {
    public static <T> OrderSpecifier<?>[] getOrderSpecifiers(Class<T> clazz, String alias, Pageable pageable) {
        PathBuilder<T> pathBuilder = new PathBuilder<>(clazz, alias);

        return pageable.getSort().stream()
                .map(order -> {
                    Order direction = order.isAscending() ? Order.ASC : Order.DESC;
                    return new OrderSpecifier<>(direction, pathBuilder.getComparable(order.getProperty(), Comparable.class));
                })
                .toArray(OrderSpecifier[]::new);
    }
}
