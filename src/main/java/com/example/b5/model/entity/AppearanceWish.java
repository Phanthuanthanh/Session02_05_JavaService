package com.example.b5.model.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AppearanceWish {
    @NotBlank(message = "Mô tả chiều cao không được để trống")
    private String height;
    @NotBlank(message = "Mô tả kiểu tóc không được để trống")
    private String hairStyle;
}