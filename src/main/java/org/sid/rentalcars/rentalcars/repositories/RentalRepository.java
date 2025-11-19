package org.sid.rentalcars.rentalcars.repositories;

import org.sid.rentalcars.rentalcars.entities.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RentalRepository extends JpaRepository<Rental, Long> {
}
