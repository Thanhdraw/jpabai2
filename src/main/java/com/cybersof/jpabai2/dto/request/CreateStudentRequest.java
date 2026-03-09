package com.cybersof.jpabai2.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CreateStudentRequest {

    private String name;
    private String email;
    private String major;

    private LocalDateTime startDate;
    private LocalDateTime updateDate;
}
