package com.example.hms.service;

import com.example.hms.entity.Allocation;
import com.example.hms.entity.Room;
import com.example.hms.repository.AllocationRepository;
import com.example.hms.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AllocationService {
    private final AllocationRepository repo;
    private final RoomRepository roomRepo;

    public List<Allocation> all(){ return repo.findAll(); }

    @Transactional
    public Allocation allocate(Allocation a){
        if (repo.existsByStudentIdAndEndDateIsNull(a.getStudent().getId())) {
            throw new IllegalStateException("Student already has an active allocation.");
        }
        Room room = roomRepo.findById(a.getRoom().getId()).orElseThrow();
        if (room.getCurrentOccupancy() >= room.getCapacity()) {
            throw new IllegalStateException("Room is full.");
        }
        room.setCurrentOccupancy(room.getCurrentOccupancy()+1);
        roomRepo.save(room);
        return repo.save(a);
    }

    @Transactional
    public void checkout(Long allocationId){
        Allocation a = repo.findById(allocationId).orElseThrow();
        if (a.getEndDate() == null) {
            a.setEndDate(java.time.LocalDate.now());
            repo.save(a);
            Room room = a.getRoom();
            room.setCurrentOccupancy(Math.max(0, room.getCurrentOccupancy()-1));
            roomRepo.save(room);
        }
    }
}