package com.bookmymovie.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bookmymovie.dto.BookingDTO;
import com.bookmymovie.dto.ShowCheckDTO;
import com.bookmymovie.service.BookingService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping({"/api/bookings", "/api/bookings/"})
public class BookingController {

    @Autowired
    private BookingService service;

    // Create Booking
    @PostMapping
    public ResponseEntity<?> saveScreen(@RequestBody BookingDTO dto) {
        service.save(dto);
        return ResponseEntity.ok().body("Booking saved successfully");
    }

    // List All Bookings OR Bookings by User ID
    @GetMapping
    public ResponseEntity<?> listAll(@RequestParam(required = false) Integer userid) {
        if (userid != null) {
            return ResponseEntity.ok(service.alluserbooking(userid));
        }
        return ResponseEntity.ok(service.listall());
    }

    // Cancel Booking
    @DeleteMapping("{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable("id") int id) {
        service.delete(id);
        return ResponseEntity.ok("Booking cancelled successfully");
    }

    // Get Booking Details by ID
    @GetMapping("{id}")
    public ResponseEntity<?> findDetails(@PathVariable("id") int id) {
        return ResponseEntity.ok().body(service.findById(id));
    }

    // Check Occupied Bookings for a Show
    @PostMapping("check")
    public ResponseEntity<?> findByShow(@RequestBody ShowCheckDTO dto) {
        return ResponseEntity.ok().body(service.allOccupiedBookings(dto));
    }
}
