package com.Odeffour.car.rental.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class CarDTO {

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @NotBlank
    private String plateNumber;

    @NotBlank
    private String category;

    @NotNull
    private Double dailyRate;

    @NotBlank
    private String status;

    private String color;
    private Integer year;
    private Integer mileage;
    private Long branchId;
}
