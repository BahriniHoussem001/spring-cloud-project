
package com.surveillance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surveillance.entities.MesureAnalyse;
import com.surveillance.services.MesureAnalyseService;

@RestController
@RequestMapping("/mesures")
public class MesureAnalyseController {

    @Autowired
    private MesureAnalyseService mesureService;

    @PostMapping
    public ResponseEntity<String> create(@RequestBody MesureAnalyse mesure) {
        return mesureService.create(mesure);
    }

    @GetMapping
    public List<MesureAnalyse> findAll() {
        return mesureService.findAll();
    }
}
