
package com.surveillance.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.surveillance.entities.Alerte;

public interface AlerteRepository extends JpaRepository<Alerte, Long> {

}
