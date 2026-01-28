package com.example.smartparking.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smartparking.dto.BookingRequestDTO;
import com.example.smartparking.dto.BookingResponseDTO;
import com.example.smartparking.model.Booking;
import com.example.smartparking.model.ParkingSlot;
import com.example.smartparking.model.User;
import com.example.smartparking.repository.BookingRepository;
import com.example.smartparking.repository.ParkingSlotRepository;
import com.example.smartparking.repository.UserRepository;
import com.example.smartparking.service.BookingService;
import com.example.smartparking.util.PriceCalculator;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ParkingSlotRepository slotRepository;

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ParkingSlot slot = slotRepository.findById(dto.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (!slot.isAvailable()) {
            throw new RuntimeException("Slot not available");
        }

        slot.setAvailable(false);
        slotRepository.save(slot);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setParkingSlot(slot);
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setAmount(PriceCalculator.calculate(dto.getStartTime(), dto.getEndTime()));
        booking.setStatus("CONFIRMED");

        Booking saved = bookingRepository.save(booking);

        BookingResponseDTO response = new BookingResponseDTO();
        response.setBookingId(saved.getBookingId());
        response.setUserId(user.getUserId());
        response.setSlotId(slot.getSlotId());
        response.setSlotNumber(slot.getSlotNumber());
        response.setAmount(saved.getAmount());
        response.setStatus(saved.getStatus());

        return response;
    }

    @Override
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");

        ParkingSlot slot = booking.getParkingSlot();
        slot.setAvailable(true);
        slotRepository.save(slot);

        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
