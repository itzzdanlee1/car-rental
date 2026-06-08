package com.Odeffour.car.rental.repository;

import com.Odeffour .car.rental.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CarRepository  extends JpaRepository<Car, Long>{
}
