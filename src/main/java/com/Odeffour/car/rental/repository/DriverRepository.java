package com.Odeffour.car.rental.repository;

import com.Odeffour.car.rental.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
}