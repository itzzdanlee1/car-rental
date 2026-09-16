package com.Odeffour.car.rental.controller;

import com.Odeffour.car.rental.dto.MaintenanceDTO;
import com.Odeffour.car.rental.entity.Maintenance;
import com.Odeffour.car.rental.service.MaintenanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Odeffour.car.rental.repository.MaintenanceRepository;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final MaintenanceRepository maintenanceRepository;

    @PostMapping
    public ResponseEntity<Maintenance> createMaintenance(
            @Valid @RequestBody MaintenanceDTO dto) {
        return ResponseEntity.ok(maintenanceService.createMaintenance(dto));
    }

    @GetMapping
    public ResponseEntity<List<Maintenance>> getAllMaintenance() {
        return ResponseEntity.ok(maintenanceService.getAllMaintenance());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getMaintenanceById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.getMaintenanceById(id));
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<List<Maintenance>> getMaintenanceByCarId(
            @PathVariable Long carId) {
        return ResponseEntity.ok(maintenanceService.getMaintenanceByCarId(carId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Maintenance> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(maintenanceService.updateMaintenanceStatus(id, status));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<Maintenance>> getUpcoming() {
        return ResponseEntity.ok(maintenanceService.getUpcomingMaintenance());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Maintenance>> getActive() {
        return ResponseEntity.ok(maintenanceService.getActiveMaintenance());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long id) {
        maintenanceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
