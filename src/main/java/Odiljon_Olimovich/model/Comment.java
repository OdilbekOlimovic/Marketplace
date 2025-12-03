package Odiljon_Olimovich.model;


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
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String text;
    @ManyToMany
    private List<Profile> profiles;
    @ManyToMany
    private List<Photo> photos;
    @ManyToMany
    private List<Like> likes;
    @ManyToMany
    private List<Dislike> dislikes;
    @CreatedDate
    private LocalDateTime createdAt;
}
