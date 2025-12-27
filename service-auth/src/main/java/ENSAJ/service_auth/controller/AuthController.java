package ENSAJ.service_auth.controller;

import ENSAJ.service_auth.dto.AuthDto;
import ENSAJ.service_auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthDto.RegisterRequest request) {
        authService.register(request);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public AuthDto.AuthResponse login(@RequestBody AuthDto.AuthRequest request) {
        String token = authService.login(request);
        return new AuthDto.AuthResponse(token);
    }
}
