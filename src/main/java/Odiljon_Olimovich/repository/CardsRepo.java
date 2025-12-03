package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Cards;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.smartcardio.Card;

public interface CardsRepo extends JpaRepository<Cards, Long> {
    boolean existsByName(String name);
}
