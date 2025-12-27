package ENSAJ.service_auth.service;

import ENSAJ.service_auth.dto.AuthDto;
import ENSAJ.service_auth.model.User;
import ENSAJ.service_auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    public void register(AuthDto.RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        userRepository.save(user);
    }

    public String login(AuthDto.AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        
        // Fetch User to get details
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        
        Map<String, Object> claims = new HashMap<>();
        claims.put("nom", user.getNom());
        claims.put("prenom", user.getPrenom());
        claims.put("email", user.getEmail());
        
        return jwtService.generateToken(claims, request.getUsername());
    }
}
