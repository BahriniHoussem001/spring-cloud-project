
package com.maintenance.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.entities.Technicien;

public interface TechnicienRepository extends JpaRepository<Technicien, Long> {

    Optional<Technicien> findFirstBySpecialiteIgnoreCaseAndDisponibiliteTrueOrderByIdAsc(String specialite);

}
