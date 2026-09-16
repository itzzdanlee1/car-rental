package com.Odeffour.car.rental.service;

import com.Odeffour.car.rental.entity.*;
import com.Odeffour.car.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final ReservationRepository reservationRepository;
    private final BranchRepository branchRepository;
    private final MaintenanceRepository maintenanceRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        List<Car> cars = carRepository.findAll();
        List<Reservation> reservations = reservationRepository.findAll();
        List<User> users = userRepository.findAll();
        List<Branch> branches = branchRepository.findAll();
        List<Maintenance> maintenance = maintenanceRepository.findAll();

        stats.put("totalCars", cars.size());
        stats.put("availableCars", cars.stream().filter(c -> c.getStatus().equals("AVAILABLE")).count());
        stats.put("rentedCars", cars.stream().filter(c -> c.getStatus().equals("RENTED")).count());
        stats.put("maintenanceCars", cars.stream().filter(c -> c.getStatus().equals("MAINTENANCE")).count());
        stats.put("totalReservations", reservations.size());
        stats.put("pendingReservations", reservations.stream().filter(r -> r.getStatus().equals("PENDING")).count());
        stats.put("confirmedReservations", reservations.stream().filter(r -> r.getStatus().equals("CONFIRMED")).count());
        stats.put("totalCustomers", users.stream().filter(u -> u.getRole().equals("CUSTOMER")).count());
        stats.put("totalBranches", branches.size());
        stats.put("totalRevenue", reservations.stream()
                .filter(r -> r.getStatus().equals("CONFIRMED") || r.getStatus().equals("COMPLETED"))
                .mapToDouble(Reservation::getTotalPrice)
                .sum());
        stats.put("activeMaintenance", maintenance.stream()
                .filter(m -> m.getStatus().equals("IN_PROGRESS")).count());

        return stats;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public List<User> getAllCustomers() {
        return userRepository.findAll();
    }

    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    public Reservation updateReservationStatus(Long id, String status) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        reservation.setStatus(status);
        if (status.equals("COMPLETED") || status.equals("CANCELLED")) {
            reservation.getCar().setStatus("AVAILABLE");
            carRepository.save(reservation.getCar());
        }
        return reservationRepository.save(reservation);
    }
}