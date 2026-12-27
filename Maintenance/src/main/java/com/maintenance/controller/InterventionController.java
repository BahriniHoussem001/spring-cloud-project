
package com.maintenance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maintenance.entities.Intervention;
import com.maintenance.services.InterventionService;
import com.maintenance.services.RattrapageService;

@RestController
@RequestMapping("/interventions")
public class InterventionController {

    @Autowired
    private InterventionService interventionService;

    @Autowired
    private RattrapageService rattrapageService;

    @GetMapping
    public List<Intervention> findAll() {

        return interventionService.findAll();
    }

    @GetMapping("/{id}")
    public Intervention findById(@PathVariable Long id) {

        return interventionService.findById(id);
    }

    @PutMapping("/{id}/planifier")
    public ResponseEntity<String> planifier(
            @PathVariable Long id,
            @RequestBody Intervention intervention) {

        return interventionService.planifier(
                id, intervention.getDatePlanifiee());
    }

    @PutMapping("/{id}/demarrer")
    public ResponseEntity<String> demarrer(
            @PathVariable Long id) {

        return interventionService.demarrer(id);
    }

    @PutMapping("/{id}/cloturer")
    public ResponseEntity<String> cloturer(
            @PathVariable Long id) {

        return interventionService.cloturer(id);
    }

    @PostMapping("/rattrapage")
    public ResponseEntity<String> rattraperAlertes() {

        return rattrapageService.rattraperAlertes();
    }

}
