package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.About;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AboutRepo extends JpaRepository<About, Long> {
    boolean existsByName(String name);
}
