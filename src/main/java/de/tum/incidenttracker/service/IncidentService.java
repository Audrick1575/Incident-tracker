// AI-GENERATED: assisted by AI, reviewed and adapted by Audrick
package de.tum.incidenttracker.service;

import de.tum.incidenttracker.domain.Incident;
import de.tum.incidenttracker.domain.Status;
import de.tum.incidenttracker.repository.IncidentRepository;
import de.tum.incidenttracker.web.IncidentForm;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    @Transactional(readOnly = true)
    public List<Incident> findAll() {
        return incidentRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public Incident findById(Long id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Incident not found: " + id));
    }

    @Transactional
    public Incident create(IncidentForm form) {
        Incident incident = new Incident();
        incident.setTitle(form.getTitle().trim());
        incident.setDescription(form.getDescription().trim());
        incident.setCategory(form.getCategory());
        incident.setSeverity(form.getSeverity());
        incident.setStatus(Status.OPEN);
        return incidentRepository.save(incident);
    }
    @Transactional
    public Incident changeStatus(Long id, Status newStatus) {
        Incident incident = findById(id);
        Status current = incident.getStatus();

        boolean valid = switch (current) {
            case OPEN -> newStatus == Status.IN_PROGRESS;
            case IN_PROGRESS -> newStatus == Status.RESOLVED || newStatus == Status.OPEN;
            case RESOLVED -> newStatus == Status.IN_PROGRESS;
        };

        if (!valid) {
            throw new IllegalArgumentException(
                    "Invalid status transition: " + current + " -> " + newStatus);
        }

        incident.setStatus(newStatus);
        return incidentRepository.save(incident);
    }
}