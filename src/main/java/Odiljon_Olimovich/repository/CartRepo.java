package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepo extends JpaRepository<Cart, Long> {
    boolean existsByQuantity(String quantity);
}
