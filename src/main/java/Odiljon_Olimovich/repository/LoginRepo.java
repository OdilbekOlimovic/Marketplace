package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Login;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginRepo extends JpaRepository<Login, Long> {
}
