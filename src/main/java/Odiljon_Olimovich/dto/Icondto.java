package Odiljon_Olimovich.dto;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Icondto {
    private String name;
    @Column(nullable = false)
    private String size;
}
