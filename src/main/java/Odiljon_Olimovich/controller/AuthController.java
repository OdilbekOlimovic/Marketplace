package Odiljon_Olimovich.controller;


import Odiljon_Olimovich.dto.RegisterRequest;
import Odiljon_Olimovich.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/auth")
public class AuthController {


    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/register")
    public ResponseEntity<?>add(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.add(request));
    }
}
