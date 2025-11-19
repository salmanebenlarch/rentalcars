package org.sid.rentalcars.rentalcars.Controllers;


import org.sid.rentalcars.rentalcars.entities.Rental;
import org.sid.rentalcars.rentalcars.services.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;

    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalService.getAllRentals();
    }

    @PostMapping
    public Rental createRental(@RequestBody Rental rental) {
        return rentalService.createRental(rental);
    }

    @DeleteMapping("/{rentalId}")
    public void cancelRental(@PathVariable Long rentalId) {
        rentalService.cancelRental(rentalId);
    }
}

