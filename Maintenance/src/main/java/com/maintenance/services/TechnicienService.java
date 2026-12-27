
package com.maintenance.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.maintenance.entities.Technicien;
import com.maintenance.repositories.TechnicienRepository;

@Service
public class TechnicienService {

    @Autowired
    private TechnicienRepository technicienRepo;

    public ResponseEntity<String> create(Technicien technicien) {

        if (technicien.getDisponibilite() == null) {
            technicien.setDisponibilite(true);
        }

        technicienRepo.save(technicien);

        return ResponseEntity.ok("Technicien ajouté");
    }

    public List<Technicien> findAll() {

        return technicienRepo.findAll();
    }

    public Technicien findById(Long id) {

        return technicienRepo.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Technicien introuvable"
                    )
                );
    }

}
