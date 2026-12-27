
package com.maintenance.services;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.maintenance.entities.Intervention;
import com.maintenance.entities.StatutIntervention;
import com.maintenance.entities.Technicien;
import com.maintenance.repositories.InterventionRepository;
import com.maintenance.repositories.TechnicienRepository;

@Service
public class InterventionService {

    @Autowired
    private InterventionRepository interventionRepo;

    @Autowired
    private TechnicienRepository technicienRepo;

    @Transactional
    public Intervention creerDepuisAlerte(
            Long alerteId, String typeAlerte) {

        Optional<Intervention> existante =
                interventionRepo.findByAlerteId(alerteId);

        if (existante.isPresent()) {
            return existante.get();
        }

        Intervention intervention = new Intervention();

        intervention.setAlerteId(alerteId);
        intervention.setStatut(StatutIntervention.CREEE);

        Optional<Technicien> technicien =
                technicienRepo
                .findFirstBySpecialiteIgnoreCaseAndDisponibiliteTrueOrderByIdAsc(
                        typeAlerte);

        if (technicien.isPresent()) {

            Technicien t = technicien.get();

            intervention.setTechnicienId(t.getId());

            t.setDisponibilite(false);

            technicienRepo.save(t);
        }

        return interventionRepo.save(intervention);
    }

    public List<Intervention> findAll() {

        return interventionRepo.findAll();
    }

    public Intervention findById(Long id) {

        return interventionRepo.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Intervention introuvable"
                    )
                );
    }

    public ResponseEntity<String> planifier(
            Long id, Date datePlanifiee) {

        Intervention intervention = findById(id);

        if (intervention.getStatut() !=
                StatutIntervention.CREEE) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Intervention non créée"
            );
        }

        if (datePlanifiee == null ||
                intervention.getTechnicienId() == null) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Date ou technicien manquant"
            );
        }

        intervention.setDatePlanifiee(datePlanifiee);
        intervention.setStatut(
                StatutIntervention.PLANIFIEE);

        interventionRepo.save(intervention);

        return ResponseEntity.ok("Intervention planifiée");
    }

    public ResponseEntity<String> demarrer(Long id) {

        Intervention intervention = findById(id);

        if (intervention.getStatut() !=
                StatutIntervention.PLANIFIEE) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Intervention non planifiée"
            );
        }

        intervention.setStatut(
                StatutIntervention.EN_COURS);

        interventionRepo.save(intervention);

        return ResponseEntity.ok("Intervention en cours");
    }

    @Transactional
    public ResponseEntity<String> cloturer(Long id) {

        Intervention intervention = findById(id);

        if (intervention.getStatut() !=
                StatutIntervention.EN_COURS) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Intervention non démarrée"
            );
        }

        intervention.setStatut(
                StatutIntervention.CLOTUREE);

        if (intervention.getTechnicienId() != null) {

            Technicien technicien = technicienRepo
                    .findById(intervention.getTechnicienId())
                    .orElseThrow(() ->
                        new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Technicien introuvable"
                        )
                    );

            technicien.setDisponibilite(true);
            technicienRepo.save(technicien);
        }

        interventionRepo.save(intervention);

        return ResponseEntity.ok("Intervention clôturée");
    }

}
