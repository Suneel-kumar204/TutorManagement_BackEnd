package com.tutor.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TutorDTO {

    private long tutor_id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Mobile Number is required")
    private String phonenumber;

    @NotBlank(message = "Course is required")
    private String course;
}