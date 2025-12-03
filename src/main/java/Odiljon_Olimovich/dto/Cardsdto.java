package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Photo;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cardsdto {
    private String name;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private Long like_kount;
    @ManyToMany
    private Integer photos;
}
