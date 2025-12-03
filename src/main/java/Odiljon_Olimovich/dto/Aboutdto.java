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
public class Aboutdto {
    private String name;
    @Column(nullable = false)
    private String description;
    @ManyToMany
    private Integer photos;
}
