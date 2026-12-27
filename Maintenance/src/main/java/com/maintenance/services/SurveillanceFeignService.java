
package com.maintenance.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.maintenance.entities.Alerte;
import com.maintenance.feign.AlerteFeign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class SurveillanceFeignService {

    @Autowired
    private AlerteFeign alerteFeign;

    @CircuitBreaker(name = "surveillanceFeign")
    @Retry(
        name = "surveillanceFeign",
        fallbackMethod = "fallbackAlertes"
    )
    public List<Alerte> consulterAlertes() {

        return alerteFeign.findAll();
    }

    private List<Alerte> fallbackAlertes(Throwable t) {

        System.out.println(
            "Fallback OpenFeign : "
            + t.getClass().getSimpleName()
        );

        throw new ResponseStatusException(
            HttpStatus.SERVICE_UNAVAILABLE,
            "Surveillance indisponible : rattrapage impossible",
            t
        );
    }

}
