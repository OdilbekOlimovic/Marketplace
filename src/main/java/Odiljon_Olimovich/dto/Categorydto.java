package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Home;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categorydto {
    private String name;
    @ManyToMany
    private Long homes;
    @CreatedDate
    private LocalDateTime createdAt;
}
