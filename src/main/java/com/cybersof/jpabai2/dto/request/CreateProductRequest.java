package com.cybersof.jpabai2.dto.request;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {

    private String name;
    private double price;
    private int categoryId;


}
