package com.barangay.drrm.service;

import com.barangay.drrm.model.EmergencyHotline;
import com.barangay.drrm.repository.EmergencyHotlineRepo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EmergencyHotlineServiceTest {

    private EmergencyHotlineRepo repository;
    private EmergencyHotlineService service;

    @BeforeEach
    void setUp() {
        // A fake repository: no database needed
        repository = mock(EmergencyHotlineRepo.class);
        service = new EmergencyHotlineService(repository);
    }

    // Builds a sample hotline for the tests
    private EmergencyHotline hotline(String agencyName, int displayOrder) {
        return new EmergencyHotline(
                "SAMPLE_GROUP", "SAMPLE_CATEGORY",
                agencyName, "0000-000-0000", displayOrder);
    }

    @Test
    void getAllHotlines_returnsTheHotlinesFromTheRepositoryInOrder() {
        List<EmergencyHotline> hotlines = List.of(
                hotline("First agency", 1),
                hotline("Second agency", 2));
        when(repository.findAllByOrderByDisplayOrderAsc())
                .thenReturn(hotlines);

        assertThat(service.getAllHotlines())
                .containsExactlyElementsOf(hotlines);
    }

    @Test
    void getAllHotlines_returnsAnEmptyListWhenThereAreNoHotlines() {
        when(repository.findAllByOrderByDisplayOrderAsc())
                .thenReturn(List.of());

        assertThat(service.getAllHotlines()).isEmpty();
    }

    @Test
    void getAllHotlines_usesTheQuerySortedByDisplayOrder() {
        when(repository.findAllByOrderByDisplayOrderAsc())
                .thenReturn(List.of());

        service.getAllHotlines();

        // Fails if someone switches the service to an unsorted findAll()
        verify(repository).findAllByOrderByDisplayOrderAsc();
    }
}