package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<Comment, Long> {
    boolean existsByText(String text);
}
