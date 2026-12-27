
package com.surveillance.services;

import java.util.List;
import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.surveillance.entities.Alerte;
import com.surveillance.entities.AlerteEvent;
import com.surveillance.entities.EventType;
import com.surveillance.repositories.AlerteRepository;

@Service
public class AlerteService {

    @Autowired
    private AlerteRepository alerteRepo;

    @Autowired
    private RabbitTemplate rabbitTemp;

    public ResponseEntity<String> create(Alerte alerte) {

        if (alerte == null ||
                alerte.getType() == null ||
                alerte.getType().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Type d'alerte obligatoire");
        }

        Alerte nouvelleAlerte = alerteRepo.save(alerte);

        AlerteEvent evt = new AlerteEvent();

        evt.setId(UUID.randomUUID());
        evt.setVersion(1);
        evt.setEType(EventType.ALERTE_CREEE);
        evt.setAlerteId(nouvelleAlerte.getId());
        evt.setTypeAlerte(nouvelleAlerte.getType());

        rabbitTemp.convertAndSend(
                "alertes.exchange",
                "alerte.creee",
                evt
        );

        return ResponseEntity.ok("Alerte ajoutée");
    }

    public List<Alerte> findAll() {

        return alerteRepo.findAll();
    }

    public Alerte findById(Long id) {

        return alerteRepo.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Alerte introuvable"
                    )
                );
    }

}
