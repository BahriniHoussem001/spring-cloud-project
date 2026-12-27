
package com.maintenance.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.entities.Intervention;

public interface InterventionRepository extends JpaRepository<Intervention, Long> {

    Optional<Intervention> findByAlerteId(Long alerteId);

}
