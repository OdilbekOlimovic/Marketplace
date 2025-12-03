package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String token;
    private Role role;
}
