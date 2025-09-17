package com.LIMETRAY.LimeTray.dto;

import com.LIMETRAY.LimeTray.entity.BookingStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderStatusUpdateDTO {
    @NotNull(message = "Status cannot be null")
    private BookingStatus status;
}
