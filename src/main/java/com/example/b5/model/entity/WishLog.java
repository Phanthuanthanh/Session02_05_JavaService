package com.example.b5.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class WishLog {
    private String wishType;
    private String details;
    private String status;
    private String note;
    private LocalDateTime timestamp;
}