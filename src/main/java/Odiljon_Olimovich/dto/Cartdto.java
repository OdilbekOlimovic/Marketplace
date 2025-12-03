package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Cards;
import Odiljon_Olimovich.model.Photo;
import jakarta.persistence.Column;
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
public class Cartdto {
    private String quantity;
    @ManyToMany
    private Integer photos;
    @Column(nullable = false)
    private double total;
    @ManyToMany
    private Long cards;
    @CreatedDate
    private LocalDateTime created_date;
}
