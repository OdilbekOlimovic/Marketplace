package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.CommentLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentLikeRepo extends JpaRepository<CommentLike, Long> {
    boolean existsByText(String text);
}
