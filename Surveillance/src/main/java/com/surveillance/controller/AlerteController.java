
package com.surveillance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surveillance.entities.Alerte;
import com.surveillance.services.AlerteService;

@RestController
@RequestMapping("/alertes")
public class AlerteController {

    @Autowired
    private AlerteService alerteService;

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Alerte alerte) {
        return alerteService.create(alerte);
    }

    @GetMapping
    public List<Alerte> findAll() {
        return alerteService.findAll();
    }

    @GetMapping("/{id}")
    public Alerte findById(@PathVariable Long id) {
        return alerteService.findById(id);
    }
}
