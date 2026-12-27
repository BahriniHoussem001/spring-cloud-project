
package com.maintenance.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maintenance.entities.AlerteEvent;
import com.maintenance.entities.EventType;

@Service
public class RabbitServices {

    @Autowired
    private InterventionService interventionService;

    @RabbitListener(queues = "alertes.queue")
    public void recevoirAlerte(AlerteEvent evt) {

        if (evt == null ||
                evt.getVersion() != 1 ||
                evt.getEType() != EventType.ALERTE_CREEE ||
                evt.getAlerteId() == null ||
                evt.getTypeAlerte() == null ||
                evt.getTypeAlerte().isBlank()) {

            throw new IllegalArgumentException(
                    "Evénement d'alerte invalide");
        }

        interventionService.creerDepuisAlerte(
                evt.getAlerteId(),
                evt.getTypeAlerte()
        );
    }

}
