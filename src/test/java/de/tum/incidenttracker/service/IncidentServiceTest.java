// AI-GENERATED: assisted by AI, reviewed and adapted by Audrick
package de.tum.incidenttracker.service;

import de.tum.incidenttracker.domain.Category;
import de.tum.incidenttracker.domain.Incident;
import de.tum.incidenttracker.domain.Severity;
import de.tum.incidenttracker.domain.Status;
import de.tum.incidenttracker.repository.IncidentRepository;
import de.tum.incidenttracker.web.IncidentForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IncidentServiceTest {

    @Mock
    private IncidentRepository incidentRepository;

    @InjectMocks
    private IncidentService incidentService;

    private Incident existingIncident;

    @BeforeEach
    void setUp() {
        existingIncident = new Incident();
        existingIncident.setId(1L);
        existingIncident.setTitle("Phishing email");
        existingIncident.setDescription("Suspicious email");
        existingIncident.setCategory(Category.PHISHING);
        existingIncident.setSeverity(Severity.HIGH);
        existingIncident.setStatus(Status.OPEN);
    }

    @Test
    void createShouldSaveNewIncidentWithStatusOpenAndTrimmedFields() {
        IncidentForm form = new IncidentForm();
        form.setTitle("  Suspicious login  ");
        form.setDescription("  Multiple failed attempts  ");
        form.setCategory(Category.UNAUTHORIZED_ACCESS);
        form.setSeverity(Severity.MEDIUM);

        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incident created = incidentService.create(form);

        assertNotNull(created);
        assertEquals("Suspicious login", created.getTitle());
        assertEquals("Multiple failed attempts", created.getDescription());
        assertEquals(Category.UNAUTHORIZED_ACCESS, created.getCategory());
        assertEquals(Severity.MEDIUM, created.getSeverity());
        assertEquals(Status.OPEN, created.getStatus());
        verify(incidentRepository, times(1)).save(any(Incident.class));
    }

    @Test
    void changeStatusOpenToInProgressShouldSucceed() {
        when(incidentRepository.findById(1L)).thenReturn(Optional.of(existingIncident));
        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incident updated = incidentService.changeStatus(1L, Status.IN_PROGRESS);

        assertEquals(Status.IN_PROGRESS, updated.getStatus());
        verify(incidentRepository).save(existingIncident);
    }

    @Test
    void changeStatusInProgressToResolvedShouldSucceed() {
        existingIncident.setStatus(Status.IN_PROGRESS);
        when(incidentRepository.findById(1L)).thenReturn(Optional.of(existingIncident));
        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incident updated = incidentService.changeStatus(1L, Status.RESOLVED);

        assertEquals(Status.RESOLVED, updated.getStatus());
    }

    @Test
    void changeStatusInProgressToOpenShouldSucceed() {
        existingIncident.setStatus(Status.IN_PROGRESS);
        when(incidentRepository.findById(1L)).thenReturn(Optional.of(existingIncident));
        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incident updated = incidentService.changeStatus(1L, Status.OPEN);

        assertEquals(Status.OPEN, updated.getStatus());
    }

    @Test
    void changeStatusResolvedToInProgressShouldSucceed() {
        existingIncident.setStatus(Status.RESOLVED);
        when(incidentRepository.findById(1L)).thenReturn(Optional.of(existingIncident));
        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incident updated = incidentService.changeStatus(1L, Status.IN_PROGRESS);

        assertEquals(Status.IN_PROGRESS, updated.getStatus());
    }

    @Test
    void changeStatusOpenToResolvedShouldThrowException() {
        when(incidentRepository.findById(1L)).thenReturn(Optional.of(existingIncident));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> incidentService.changeStatus(1L, Status.RESOLVED)
        );

        assertTrue(ex.getMessage().contains("Invalid status transition"));
        verify(incidentRepository, never()).save(any());
    }

    @Test
    void findByIdWhenMissingShouldThrowException() {
        when(incidentRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> incidentService.findById(99L)
        );

        assertTrue(ex.getMessage().contains("Incident not found"));
    }
}