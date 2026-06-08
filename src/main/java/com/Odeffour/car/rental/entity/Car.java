package com.Odeffour.car.rental.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private String plateNumber;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Double dailyRate;

    @Column(nullable = false)
    private String status;

    @Column
    private String color;

    @Column
    private Integer year;

    @Column
    private Integer mileage;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;
}
