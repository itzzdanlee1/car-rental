package com.Odeffour.car.rental.service;


import com.Odeffour.car.rental.dto.CarDTO;
import com.Odeffour.car.rental.entity.Branch;
import com.Odeffour.car.rental.entity.Car;
import com.Odeffour.car.rental.repository.BranchRepository;
import com.Odeffour.car.rental.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final BranchRepository branchRepository;

    public Car createCar(CarDTO dto) {
        Car car = new Car();
        car.setBrand(dto.getBrand());
        car.setModel(dto.getModel());
        car.setPlateNumber(dto.getPlateNumber());
        car.setCategory(dto.getCategory());
        car.setDailyRate(dto.getDailyRate());
        car.setStatus(dto.getStatus());
        car.setColor(dto.getColor());
        car.setYear(dto.getYear());
        car.setMileage(dto.getMileage());

        if (dto.getBranchId() != null) {
            Branch branch = branchRepository.findById(dto.getBranchId())
                    .orElseThrow(() -> new RuntimeException("Branch not found"));
            car.setBranch(branch);
        }

        return carRepository.save(car);
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }

    public Car updateCar(Long id, CarDTO dto) {
        Car car = getCarById(id);
        car.setBrand(dto.getBrand());
        car.setModel(dto.getModel());
        car.setPlateNumber(dto.getPlateNumber());
        car.setCategory(dto.getCategory());
        car.setDailyRate(dto.getDailyRate());
        car.setStatus(dto.getStatus());
        car.setColor(dto.getColor());
        car.setYear(dto.getYear());
        car.setMileage(dto.getMileage());

        if (dto.getBranchId() != null) {
            Branch branch = branchRepository.findById(dto.getBranchId())
                    .orElseThrow(() -> new RuntimeException("Branch not found"));
            car.setBranch(branch);
        }

        return carRepository.save(car);
    }

    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
}
