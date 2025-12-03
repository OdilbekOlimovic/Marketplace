package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.AuthResponse;
import Odiljon_Olimovich.dto.RegisterRequest;
import Odiljon_Olimovich.model.Profile;
import Odiljon_Olimovich.model.enums.Role;
import Odiljon_Olimovich.repository.ProfileRepo;
import Odiljon_Olimovich.security.JwtProvider;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.Serializable;
import java.util.Base64;
import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {

    private final ProfileRepo profileRepo;
    private final JwtProvider jwtProvider;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthService(ProfileRepo profileRepo, JwtProvider jwtProvider, PasswordEncoder passwordEncoder) {
        this.profileRepo = profileRepo;
        this.jwtProvider = jwtProvider;
        this.passwordEncoder = passwordEncoder;
    }


    public AuthResponse add(RegisterRequest request){

        Optional<Profile> byEmail = profileRepo.findByEmail(request.getEmail());

        if(byEmail.isEmpty()){
            Profile profile = new Profile();
            profile.setFirstName(request.getFirstName());
            profile.setLastName(request.getLastName());
            profile.setEmail(request.getEmail());
            profile.setPassword(passwordEncoder.encode(request.getPassword()));
            profile.setRole(Role.USER);
            profileRepo.save(profile);

            return AuthResponse.builder()
                    .token(jwtProvider.createToken(profile.getEmail()))
                    .role(profile.getRole())
                    .build();
        }
        return null;

    }
}
