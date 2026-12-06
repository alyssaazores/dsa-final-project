package com.barangay.drrm.service;

import com.barangay.drrm.model.EmergencyHotline;
import com.barangay.drrm.repository.EmergencyHotlineRepo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyHotlineService {

    private final EmergencyHotlineRepo repository;

    public EmergencyHotlineService(EmergencyHotlineRepo repository) {
        this.repository = repository;
    }

    // All hotlines in display order (dashboard numbers and "See More" list)
    public List<EmergencyHotline> getAllHotlines() {
        return repository.findAllByOrderByDisplayOrderAsc();
    }
}