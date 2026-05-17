package com.example.b5.model.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobWish {
    @NotBlank(message = "Tên công việc không được để trống")
    private String title;
    private Double expectedSalary;
}