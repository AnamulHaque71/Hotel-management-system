package com.example.hms.service;

import com.example.hms.entity.Room;
import com.example.hms.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository repo;
    public List<Room> all() { return repo.getAllRooms(); }
    public Room get(Long id){ return repo.findById(id).orElseThrow(); }
    public Room save(Room r){ return repo.save(r); }
    public void delete(Long id){ repo.deleteById(id); }
}