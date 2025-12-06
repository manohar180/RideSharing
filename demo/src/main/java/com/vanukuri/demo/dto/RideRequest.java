package com.vanukuri.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RideRequest {
    @NotBlank(message = "Pickup is required")
    private String pickupLocation;

    @NotBlank(message = "Drop is required")
    private String dropLocation;
}