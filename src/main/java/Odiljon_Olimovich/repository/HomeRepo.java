package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Home;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeRepo extends JpaRepository<Home, Long> {
    boolean existsByName(String name);
}
