
package com.maintenance.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.maintenance.entities.Alerte;

@FeignClient(name = "SURVEILLANCE")
public interface AlerteFeign {

    @GetMapping("/alertes")
    public List<Alerte> findAll();

}
