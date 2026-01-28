package com.example.smartparking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartparking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {}
