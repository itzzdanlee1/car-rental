package com.Odeffour.car.rental.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BranchDTO {

    @NotBlank
    private String name;

    @NotBlank
    private  String location;

    @NotBlank
    private String phone;


    private String email;
    private String managerName;
}
