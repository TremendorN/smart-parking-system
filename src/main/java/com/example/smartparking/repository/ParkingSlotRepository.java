package com.example.smartparking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartparking.model.ParkingSlot;
import java.util.List;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByAvailableTrue();
}
