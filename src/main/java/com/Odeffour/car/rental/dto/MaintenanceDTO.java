package com.Odeffour.car.rental.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MaintenanceDTO {

     @NotNull
    private long carId;

     @NotBlank
    private String serviceType;

     @NotNull
    private  LocalDate serviceDate;

    private LocalDate estimatedReadyDate;

     @NotBlank
    private String status;

    private Double cost;

    private String mechanicName;

    private Integer mileageAtService;

    private String notes;

}
