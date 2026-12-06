package com.barangay.drrm.controller;

import com.barangay.drrm.model.EmergencyHotline;
import com.barangay.drrm.service.EmergencyHotlineService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/hotlines")
public class EmergencyHotlineController {

    private final EmergencyHotlineService service;

    public EmergencyHotlineController(EmergencyHotlineService service) {
        this.service = service;
    }

    // GET /api/hotlines -> all hotlines, in display order
    @GetMapping
    public List<EmergencyHotline> getAllHotlines() {
        return service.getAllHotlines();
    }
}