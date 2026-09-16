package com.Odeffour.car.rental.service;
import com.Odeffour.car.rental.dto.MaintenanceDTO;
import com.Odeffour.car.rental.entity.Car;
import com.Odeffour.car.rental.entity.Maintenance;
import com.Odeffour.car.rental.repository.CarRepository;
import com.Odeffour.car.rental.repository.MaintenanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final   CarRepository carRepository;

    public Maintenance createMaintenance(MaintenanceDTO dto){
        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Maintenance maintenance = new Maintenance();
        maintenance.setCar(car);
        maintenance.setServiceType(dto.getServiceType());
        maintenance.setServiceDate(dto.getServiceDate());
        maintenance.setEstimatedReadyDate(dto.getEstimatedReadyDate());
        maintenance.setStatus(dto.getStatus());
        maintenance.setCost(dto.getCost());
        maintenance.setMechanicName(dto.getMechanicName());
        maintenance.setMileageAtService(dto.getMileageAtService());
        maintenance.setNotes(dto.getNotes());

        if (dto.getStatus().equals("IN_PROGRESS") || dto.getStatus().equals("SCHEDULED")) {
            car.setStatus("MAINTENANCE");
            carRepository.save(car);
        }

        return maintenanceRepository.save(maintenance);
    }

    public List<Maintenance> getAllMaintenance() {
        return maintenanceRepository.findAll();
    }

    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance record not found"));
    }

    public List<Maintenance> getMaintenanceByCarId(Long carId) {
        return maintenanceRepository.findByCarId(carId);
    }

    public Maintenance updateMaintenanceStatus(Long id, String status) {
        Maintenance maintenance = getMaintenanceById(id);
        maintenance.setStatus(status);

        if (status.equals("COMPLETED")) {
            Car car = maintenance.getCar();
            car.setStatus("AVAILABLE");
            carRepository.save(car);
        }

        return maintenanceRepository.save(maintenance);
    }

    public List<Maintenance> getUpcomingMaintenance() {
        return maintenanceRepository.findByStatus("SCHEDULED");
    }

    public List<Maintenance> getActiveMaintenance() {
        return maintenanceRepository.findByStatus("IN_PROGRESS");
    }

    public boolean isCarUnderMaintenance(Long carId, LocalDate date) {
        List<Maintenance> records = maintenanceRepository.findByCarId(carId);
        return records.stream()
                .filter(m -> m.getStatus().equals("IN_PROGRESS") ||
                        m.getStatus().equals("SCHEDULED"))
                .anyMatch(m -> m.getEstimatedReadyDate() != null &&
                        !date.isAfter(m.getEstimatedReadyDate()));



    }
}
