
package com.maintenance.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.maintenance.entities.Alerte;

@Service
public class RattrapageService {

    @Autowired
    private SurveillanceFeignService surveillanceFeignService;

    @Autowired
    private InterventionService interventionService;

    public ResponseEntity<String> rattraperAlertes() {

        List<Alerte> alertes =
                surveillanceFeignService.consulterAlertes();

        for (Alerte alerte : alertes) {

            if (alerte.getId() != null
                    && alerte.getType() != null
                    && !alerte.getType().isBlank()) {

                interventionService.creerDepuisAlerte(
                        alerte.getId(),
                        alerte.getType()
                );
            }
        }

        return ResponseEntity.ok(
                "Rattrapage des alertes terminé"
        );
    }

}
