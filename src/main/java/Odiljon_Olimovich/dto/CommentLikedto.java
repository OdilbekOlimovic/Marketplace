package Odiljon_Olimovich.dto;


import Odiljon_Olimovich.model.Comment;
import Odiljon_Olimovich.model.Profile;
import Odiljon_Olimovich.model.enums.Type;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentLikedto {
    private String text;
    @ManyToMany
    private Long profiles;
    @ManyToMany
    private Long comments;
    @Enumerated
    private Type type;
}
