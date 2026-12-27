
package com.maintenance.entities;

import java.sql.Date;

import lombok.Data;

@Data
public class Alerte {

    private Long id;

    private String type;

    private String message;

    private String niveauGravite;

    private Date dateDetection;

}
