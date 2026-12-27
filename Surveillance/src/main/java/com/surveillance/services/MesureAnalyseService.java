
package com.surveillance.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.surveillance.entities.MesureAnalyse;
import com.surveillance.repositories.MesureAnalyseRepository;

@Service
public class MesureAnalyseService {

    @Autowired
    private MesureAnalyseRepository mesureRepo;

    public ResponseEntity<String> create(MesureAnalyse mesure) {

        mesureRepo.save(mesure);

        return ResponseEntity.ok("Mesure ajoutée");
    }

    public List<MesureAnalyse> findAll() {

        return mesureRepo.findAll();
    }
}
