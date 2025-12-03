package Odiljon_Olimovich.dto;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Addressdto {
    private String City;
    @Column(nullable = false)
    private String Country;
    @Column(nullable = false)
    private String Region;
    @Column(nullable = false)
    private String phone_number;
}
