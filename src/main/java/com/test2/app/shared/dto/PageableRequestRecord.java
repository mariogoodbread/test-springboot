package com.test2.app.shared.dto;

import java.util.List;

public record PageableRequestRecord(
        Integer page,
        Integer size,
        List<String> sort
) {}
