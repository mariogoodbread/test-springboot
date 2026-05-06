package com.test2.app.shared.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PageableRequestClass {
    private Integer page;
    private Integer size;
    private List<String> sort;
}
