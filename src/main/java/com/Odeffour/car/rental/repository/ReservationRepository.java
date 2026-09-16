package com.Odeffour.car.rental.repository;

import com.Odeffour.car.rental.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCustomerId(Long customerId);

    List<Reservation> findByCarId(Long carId);

    List<Reservation> findByDriverId(Long driverId);

    @Query("SELECT r FROM Reservation r WHERE r.car.id = :carId " +
    "AND r.status NOT IN ('CANCELLED', 'COMPLETED') " +
    "AND (r.pickupDate <= :returnDate AND r.returnDate >= :pickupDate)")

List<Reservation> findConflictingReservations(
        @Param("carId") Long carId,
        @Param("pickupDate") LocalDate pickupDate,
        @Param("returnDate") LocalDate returnDate);


}
