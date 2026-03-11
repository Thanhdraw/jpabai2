package com.cybersof.jpabai2.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class CategoryResponse {
    private int id;
    private String name;

    private List<ProductResponse> products;
}
