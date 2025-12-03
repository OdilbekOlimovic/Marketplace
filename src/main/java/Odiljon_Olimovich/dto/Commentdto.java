package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Dislike;
import Odiljon_Olimovich.model.Like;
import Odiljon_Olimovich.model.Photo;
import Odiljon_Olimovich.model.Profile;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Commentdto {
    private String text;
    @ManyToMany
    private Long profiles;
    @ManyToMany
    private Integer photos;
    @ManyToMany
    private Long likes;
    @ManyToMany
    private Long dislikes;
}
