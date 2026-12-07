package com.barangay.drrm.controller;

import com.barangay.drrm.model.EmergencyHotline;
import com.barangay.drrm.service.EmergencyHotlineService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EmergencyHotlineControllerTest {

    private EmergencyHotlineService service;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        // A fake service and a mini web layer: no database, no full app
        service = mock(EmergencyHotlineService.class);
        mockMvc = MockMvcBuilders
                .standaloneSetup(new EmergencyHotlineController(service))
                .build();
    }

    // Builds a sample hotline for the tests
    private EmergencyHotline hotline(String agencyName, String phoneNumber,
                                     int displayOrder) {
        return new EmergencyHotline(
                "SAMPLE_GROUP", "SAMPLE_CATEGORY",
                agencyName, phoneNumber, displayOrder);
    }

    @Test
    void getAllHotlines_returnsTheHotlinesAsJsonInOrder() throws Exception {
        when(service.getAllHotlines()).thenReturn(List.of(
                hotline("First agency", "0909-090-09090", 1),
                hotline("Second agency", "0911-111-11111", 2)));

        mockMvc.perform(get("/api/hotlines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].agencyName").value("First agency"))
                .andExpect(jsonPath("$[0].phoneNumber").value("0909-090-09090"))
                .andExpect(jsonPath("$[1].agencyName").value("Second agency"))
                .andExpect(jsonPath("$[1].displayOrder").value(2));
    }

    @Test
    void getAllHotlines_returnsAnEmptyListWhenThereAreNone() throws Exception {
        when(service.getAllHotlines()).thenReturn(List.of());

        mockMvc.perform(get("/api/hotlines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}