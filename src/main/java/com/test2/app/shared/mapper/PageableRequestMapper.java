package com.test2.app.shared.mapper;

import com.test2.app.shared.dto.PageableRequestRecord;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;


@Component
public class PageableRequestMapper {

    public Pageable toPageable(PageableRequestRecord request) {

        if (request == null) {
            request = new PageableRequestRecord(0, 10, null);
        }
        int page = request.page() != null ? request.page() : 0;
        int size = request.size() != null ? request.size() : 20;

        Sort sort = this.parseSort(request.sort());

        return PageRequest.of(page, size, sort);
    }

    private Sort parseSort(List<String> sortParams) {

        if (sortParams == null || sortParams.isEmpty()) {
            return Sort.unsorted();
        }

        return Sort.by(
                sortParams.stream()
                        .map(this::toOrder)
                        .toList()
        );
    }

    private Sort.Order toOrder(String sortParam) {

        if (!StringUtils.hasText(sortParam)) {
            throw new IllegalArgumentException("Invalid sort parameter");
        }

        // formato "-field" => DESC
        if (sortParam.startsWith("-")) {
            return Sort.Order.desc(sortParam.substring(1));
        }

        // formato "field,desc" oppure "field,asc"
        if (sortParam.contains(",")) {
            String[] parts = sortParam.split(",");
            return new Sort.Order(
                    Sort.Direction.fromString(parts[1]),
                    parts[0]
            );
        }

        // default ASC
        return Sort.Order.asc(sortParam);
    }
}
