package com.Odeffour.car.rental.service;

import com.Odeffour.car.rental.entity.Car;
import com.Odeffour.car.rental.repository.CarRepository;
import com.Odeffour.car.rental.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final CarRepository carRepository;
    private final ReservationRepository reservationRepository;
    private final MaintenanceService maintenanceService;

    public boolean isCarAvailable(Long carId, LocalDate pickupDate, LocalDate returnDate) {
        List conflicts = reservationRepository.findConflictingReservations(
                carId, pickupDate, returnDate);
        if (!conflicts.isEmpty()) return false;
        if (maintenanceService.isCarUnderMaintenance(carId, pickupDate)) return false;
        return true;
    }

    public List<Car> getAvailableCars(LocalDate pickupDate, LocalDate returnDate) {
        List<Car> allCars = carRepository.findAll();
        return allCars.stream()
                .filter(car -> car.getStatus().equals("AVAILABLE"))
                .filter(car -> isCarAvailable(car.getId(), pickupDate, returnDate))
                .collect(Collectors.toList());
    }
}