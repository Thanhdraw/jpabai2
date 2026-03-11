package com.cybersof.jpabai2.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {
    private int id;
    private String name;
    private double price;
    private String categoryName;
}
