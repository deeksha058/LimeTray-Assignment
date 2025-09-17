package com.LIMETRAY.LimeTray.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderDTO {

    @NotBlank
    private String customerName;

    @NotBlank
    private String items;

    @NotNull
    @Min(1)
    private Double totalAmount;

    private LocalDateTime orderTime; // will be auto-filled in service layer
}
