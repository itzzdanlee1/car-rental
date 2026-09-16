    package com.Odeffour.car.rental.controller;

    import com.Odeffour.car.rental.entity.Car;
    import com.Odeffour.car.rental.service.AvailabilityService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.format.annotation.DateTimeFormat;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.time.LocalDate;
    import java.util.List;

    @RestController
    @RequestMapping("/api/availability")
    @RequiredArgsConstructor
    public class AvailabilityController {

        private final AvailabilityService availabilityService;

        @GetMapping("/cars")
        public ResponseEntity<List<Car>> getAvailableCars(
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate pickupDate,
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
            return ResponseEntity.ok(availabilityService.getAvailableCars(pickupDate, returnDate));
        }

        @GetMapping("/cars/{carId}")
        public ResponseEntity<Boolean> isCarAvailable(
                @PathVariable Long carId,
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate pickupDate,
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
            return ResponseEntity.ok(availabilityService.isCarAvailable(carId, pickupDate, returnDate));
        }
    }