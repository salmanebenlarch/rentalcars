package org.sid.rentalcars.rentalcars.services;


import org.sid.rentalcars.rentalcars.entities.Rental;
import org.sid.rentalcars.rentalcars.repositories.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentalService {

    @Autowired
    private RentalRepository rentalRepository;

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public Rental createRental(Rental rental) {
        return rentalRepository.save(rental);
    }

    public void cancelRental(Long rentalId) {
        rentalRepository.deleteById(rentalId);
    }
}

