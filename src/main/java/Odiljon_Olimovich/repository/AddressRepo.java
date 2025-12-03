package Odiljon_Olimovich.repository;

import Odiljon_Olimovich.model.Address;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepo extends JpaRepository<Address, Long> {
}
