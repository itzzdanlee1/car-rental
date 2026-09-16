package com.Odeffour.car.rental.repository;

import com.Odeffour.car.rental.entity.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    List<Maintenance> findByCarId(Long carId);

    List<Maintenance> findByStatus(String status);
}