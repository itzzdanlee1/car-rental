package com.Odeffour.car.rental.controller;

import com.Odeffour.car.rental.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/initialize/{reservationId}")
    public ResponseEntity<String> initializePayment(
            @PathVariable Long reservationId,
            @RequestParam String email) {
        try {
            String response = paymentService.initializePayment(reservationId, email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/verify/{reference}")
    public ResponseEntity<String> verifyPayment(@PathVariable String reference) {
        try {
            String response = paymentService.verifyPayment(reference);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/confirm/{reservationId}")
    public ResponseEntity<String> confirmPayment(
            @PathVariable Long reservationId,
            @RequestParam String reference) {
        try {
            String verification = paymentService.verifyPayment(reference);
            if (verification.contains("\"status\":true")) {
                paymentService.updateReservationPaymentStatus(reservationId, "CONFIRMED");
                return ResponseEntity.ok("Payment confirmed successfully");
            } else {
                return ResponseEntity.badRequest().body("Payment verification failed");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}