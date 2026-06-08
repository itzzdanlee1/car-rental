package com.Odeffour.car.rental.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Data
@Entity
@Table(name = "branches")

public class Branch {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String phone;

    @Column
    private String email;

    @Column
    private String managerName;

    @JsonIgnore
    @OneToMany(mappedBy = "branch")
    private List<Car> cars;

}
