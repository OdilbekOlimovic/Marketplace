package Odiljon_Olimovich.model;


import Odiljon_Olimovich.model.enums.Type;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CommentLike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String text;
    @ManyToMany
    private List<Profile> profiles;
    @ManyToMany
    private List<Comment> comments;
    @Enumerated
    private Type type;
    @CreatedDate
    private LocalDateTime created_Date;
}
