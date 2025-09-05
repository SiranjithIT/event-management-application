package com.rs.bookingservice.controller;

import com.rs.bookingservice.request.BookingRequest;
import com.rs.bookingservice.response.BookingResponse;
import com.rs.bookingservice.service.BookingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class BookingController {
    private BookingService bookingService;

    public BookingController(final BookingService bookingService){
        this.bookingService = bookingService;
    }

    @PostMapping(consumes = "application/json", produces = "application/json", path="/booking")
    public BookingResponse createBooking(@RequestBody BookingRequest request){
        return bookingService.createBooking(request);
    }
}
