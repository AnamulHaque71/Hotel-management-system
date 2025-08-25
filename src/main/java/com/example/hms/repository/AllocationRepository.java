package com.example.hms.repository;

import com.example.hms.entity.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {
    List<Allocation> findByStudentId(Long studentId);
    List<Allocation> findByRoomIdAndEndDateIsNull(Long roomId);
    boolean existsByStudentIdAndEndDateIsNull(Long studentId);
}