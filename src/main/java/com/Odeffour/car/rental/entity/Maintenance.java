package com.Odeffour.car.rental.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "maintenance")

public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cars_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private String serviceType;

    @Column(nullable = false)
    private LocalDate serviceDate;

    @Column
    private LocalDate estimatedReadyDate;

    @Column(nullable = false)
    private String status;

    @Column
    private Double cost;

    @Column
    private String mechanicName;

    @Column
    private Integer mileageAtService;

    @Column
    private String notes;
}
