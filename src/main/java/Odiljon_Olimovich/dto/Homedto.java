package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Address;
import Odiljon_Olimovich.model.Icon;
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
public class Homedto {
    private String name;
    @Column(nullable = false)
    private String description;
    @ManyToMany
    private Integer photos;
    @ManyToMany
    private Long addresses;
    @ManyToMany
    private Long icons;
    @CreatedDate
    private LocalDateTime created_date;
}
