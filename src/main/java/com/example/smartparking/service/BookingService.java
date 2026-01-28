package com.example.smartparking.service;

import java.util.List;
import com.example.smartparking.dto.BookingRequestDTO;
import com.example.smartparking.dto.BookingResponseDTO;
import com.example.smartparking.model.Booking;

public interface BookingService {

    BookingResponseDTO createBooking(BookingRequestDTO dto);

    Booking cancelBooking(Long bookingId);

    List<Booking> getAllBookings();
}
