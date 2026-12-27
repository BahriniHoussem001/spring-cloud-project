
package com.surveillance.entities;

import java.util.UUID;

import lombok.Data;

@Data
public class AlerteEvent {

    private UUID id;

    private int version;

    private EventType eType;

    private Long alerteId;

    private String typeAlerte;

}
