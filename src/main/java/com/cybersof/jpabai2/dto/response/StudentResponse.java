package com.cybersof.jpabai2.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentResponse {

    private int id;
    private String name;
    private String email;
    private String major;

    private LocalDateTime startDate;
    private LocalDateTime updateDate;
}
