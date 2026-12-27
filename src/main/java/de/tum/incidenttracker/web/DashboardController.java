package de.tum.incidenttracker.web;

import de.tum.incidenttracker.domain.Severity;
import de.tum.incidenttracker.domain.Status;
import de.tum.incidenttracker.repository.IncidentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.EnumMap;
import java.util.Map;

@Controller
public class DashboardController {

    private final IncidentRepository incidentRepository;

    public DashboardController(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<Status, Long> statusCounts = new EnumMap<>(Status.class);
        for (Status status : Status.values()) {
            statusCounts.put(status, incidentRepository.countByStatus(status));
        }

        Map<Severity, Long> severityCounts = new EnumMap<>(Severity.class);
        for (Severity severity : Severity.values()) {
            severityCounts.put(severity, incidentRepository.countBySeverity(severity));
        }

        model.addAttribute("totalCount", incidentRepository.count());
        model.addAttribute("statusCounts", statusCounts);
        model.addAttribute("severityCounts", severityCounts);
        model.addAttribute("recentIncidents", incidentRepository.findTop5ByOrderByCreatedAtDesc());

        return "dashboard";
    }
}