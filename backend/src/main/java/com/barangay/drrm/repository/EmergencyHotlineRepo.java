package com.barangay.drrm.repository;

import com.barangay.drrm.model.EmergencyHotline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmergencyHotlineRepo
        extends JpaRepository<EmergencyHotline, Long> {

    // All hotlines in the order they should appear
    List<EmergencyHotline> findAllByOrderByDisplayOrderAsc();
}