package com.seguridad.seguridad.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SecurityEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sensorType;   // MOVIMIENTO, PUERTA
    private String location;     // Entrada, Patio, Bodega
    private String eventType;    // DETECTADO, ABIERTO
    private String severity;     // BAJA, MEDIA, ALTA

    private LocalDateTime eventTime;

    public SecurityEvent() {
        this.eventTime = LocalDateTime.now();
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }
}

