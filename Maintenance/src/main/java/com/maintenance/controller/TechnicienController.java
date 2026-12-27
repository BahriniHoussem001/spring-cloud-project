
package com.maintenance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maintenance.entities.Technicien;
import com.maintenance.services.TechnicienService;

@RestController
@RequestMapping("/techniciens")
public class TechnicienController {

    @Autowired
    private TechnicienService technicienService;

    @PostMapping
    public ResponseEntity<String> create(
            @RequestBody Technicien technicien) {

        return technicienService.create(technicien);
    }

    @GetMapping
    public List<Technicien> findAll() {

        return technicienService.findAll();
    }

    @GetMapping("/{id}")
    public Technicien findById(@PathVariable Long id) {

        return technicienService.findById(id);
    }

}
