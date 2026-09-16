package com.Odeffour.car.rental.service;

import com.Odeffour.car.rental.dto.ReservationDTO;
import com.Odeffour.car.rental.entity.*;
import com.Odeffour.car.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final BranchRepository branchRepository;
    private final AvailabilityService availabilityService;
    private final EmailService emailService;

    public Reservation createReservation(ReservationDTO dto) {
        if (!availabilityService.isCarAvailable(dto.getCarId(), dto.getPickupDate(), dto.getReturnDate())) {
            throw new RuntimeException("Car is not available for the selected dates");
        }

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        User customer = userRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        long days = ChronoUnit.DAYS.between(dto.getPickupDate(), dto.getReturnDate());
        double totalPrice = days * car.getDailyRate();

        Reservation reservation = new Reservation();
        reservation.setCar(car);
        reservation.setCustomer(customer);
        reservation.setBranch(branch);
        reservation.setPickupDate(dto.getPickupDate());
        reservation.setReturnDate(dto.getReturnDate());
        reservation.setTotalPrice(totalPrice);
        reservation.setStatus("PENDING");
        reservation.setCreatedAt(LocalDateTime.now());
        reservation.setNotes(dto.getNotes());

        if (dto.getDriverId() != null) {
            Driver driver = driverRepository.findById(dto.getDriverId())
                    .orElseThrow(() -> new RuntimeException("Driver not found"));
            reservation.setDriver(driver);
        }

        car.setStatus("RENTED");
        carRepository.save(car);

        try {
            emailService.sendBookingConfirmation(
                    customer.getEmail(),
                    customer.getFirstName() + " " + customer.getLastName(),
                    car.getBrand() + " " + car.getModel(),
                    dto.getPickupDate().toString(),
                    dto.getReturnDate().toString(),
                    totalPrice
            );
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    public List<Reservation> getCustomerReservations(Long customerId) {
        return reservationRepository.findByCustomerId(customerId);
    }

    public Reservation updateReservationStatus(Long id, String status) {
        Reservation reservation = getReservationById(id);
        reservation.setStatus(status);

        if (status.equals("COMPLETED") || status.equals("CANCELLED")) {
            reservation.getCar().setStatus("AVAILABLE");
            carRepository.save(reservation.getCar());
        }

        return reservationRepository.save(reservation);
    }
}