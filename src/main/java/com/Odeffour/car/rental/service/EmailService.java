package com.Odeffour.car.rental.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendBookingConfirmation(String toEmail, String customerName,
                                        String carName, String pickupDate,
                                        String returnDate, Double totalPrice) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Booking Confirmation — Car Rental System");
        message.setText(
                "Dear " + customerName + ",\n\n" +
                        "Your booking has been confirmed!\n\n" +
                        "Car: " + carName + "\n" +
                        "Pickup Date: " + pickupDate + "\n" +
                        "Return Date: " + returnDate + "\n" +
                        "Total Price: GHS " + totalPrice + "\n\n" +
                        "Thank you for choosing Car Rental System.\n\n" +
                        "Best regards,\nCar Rental System Team"
        );
        mailSender.send(message);
    }

    public void sendMaintenanceAlert(String toEmail, String carName, String serviceType, String serviceDate) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Maintenance Alert — " + carName);
        message.setText(
                "Maintenance Alert\n\n" +
                        "Car: " + carName + "\n" +
                        "Service Type: " + serviceType + "\n" +
                        "Scheduled Date: " + serviceDate + "\n\n" +
                        "Please ensure the car is available for service.\n\n" +
                        "Car Rental System"
        );
        mailSender.send(message);
    }
}