// AI-GENERATED: assisted by AI, reviewed and adapted by Audrick
package de.tum.incidenttracker.web;

import de.tum.incidenttracker.domain.Category;
import de.tum.incidenttracker.domain.Incident;
import de.tum.incidenttracker.domain.Severity;
import de.tum.incidenttracker.domain.Status;
import de.tum.incidenttracker.service.IncidentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/incidents";
    }

    @GetMapping("/incidents")
    public String list(Model model) {
        model.addAttribute("incidents", incidentService.findAll());
        return "incidents/list";
    }

    @GetMapping("/incidents/new")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("incidentForm")) {
            model.addAttribute("incidentForm", new IncidentForm());
        }
        model.addAttribute("categories", Category.values());
        model.addAttribute("severities", Severity.values());
        return "incidents/form";
    }

    @PostMapping("/incidents")
    public String create(@Valid @ModelAttribute("incidentForm") IncidentForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", Category.values());
            model.addAttribute("severities", Severity.values());
            return "incidents/form";
        }
        Incident created = incidentService.create(form);
        redirectAttributes.addFlashAttribute("successMessage",
                "Incident #" + created.getId() + " created successfully.");
        return "redirect:/incidents";
    }

    @GetMapping("/incidents/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("incident", incidentService.findById(id));
        return "incidents/detail";
    }

    @PostMapping("/incidents/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam("status") Status newStatus,
                               RedirectAttributes redirectAttributes) {
        try {
            Incident updated = incidentService.changeStatus(id, newStatus);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Status updated to " + updated.getStatus());
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/incidents/" + id;
    }
}