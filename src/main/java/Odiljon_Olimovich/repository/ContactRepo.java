package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepo extends JpaRepository<Contact, Long> {
    boolean existsByname(String name);
}
