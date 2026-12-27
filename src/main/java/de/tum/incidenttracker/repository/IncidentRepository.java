// AI-GENERATED: assisted by AI, reviewed and adapted by Audrick
package de.tum.incidenttracker.repository;

import de.tum.incidenttracker.domain.Incident;
import de.tum.incidenttracker.domain.Severity;
import de.tum.incidenttracker.domain.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

    List<Incident> findAllByOrderByCreatedAtDesc();

    List<Incident> findTop5ByOrderByCreatedAtDesc();

    long countByStatus(Status status);

    long countBySeverity(Severity severity);
}