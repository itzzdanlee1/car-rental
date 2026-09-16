package com.Odeffour.car.rental.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationDTO {

    @NotNull
    private Long carId;

    @NotNull
    private Long customerId;

    private Long driverId;

    @NotNull
    private Long branchId;

    @NotNull
    private LocalDate pickupDate;

    @NotNull
    private LocalDate returnDate;

    private String notes;
}