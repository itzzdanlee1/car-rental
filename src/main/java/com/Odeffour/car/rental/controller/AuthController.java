    package com.Odeffour.car.rental.controller;

    import com.Odeffour.car.rental.dto.AuthResponse;
    import com.Odeffour.car.rental.dto.LoginRequest;
    import com.Odeffour.car.rental.dto.RegisterRequest;
    import com.Odeffour.car.rental.service.AuthService;
    import jakarta.validation.Valid;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/auth")
    @RequiredArgsConstructor
    public class AuthController {

        private final AuthService authService;

        @PostMapping("/register")
        public ResponseEntity<AuthResponse> register(
                @Valid @RequestBody RegisterRequest request) {
            return ResponseEntity.ok(authService.register(request));
        }

        @PostMapping("/login")
        public ResponseEntity<AuthResponse> login(
                @Valid @RequestBody LoginRequest request){
            return ResponseEntity.ok(authService.login(request));
        }

    }
