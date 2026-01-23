package com.example.APIG8SURANOTIFICACIONES.modelos;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name="notificaciones")
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private Boolean mensajeEnviado;
    private String asunto;
    private LocalDate fechaEntrega;
    private String cuerpoMensaje;
    private Boolean notificacionEmergente;



    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getMensajeEnviado() {
        return mensajeEnviado;
    }

    public void setMensajeEnviado(Boolean mensajeEnviado) {
        this.mensajeEnviado = mensajeEnviado;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getCuerpoMensaje() {
        return cuerpoMensaje;
    }

    public void setCuerpoMensaje(String cuerpoMensaje) {
        this.cuerpoMensaje = cuerpoMensaje;
    }

    public Boolean getNotificacionEmergente() {
        return notificacionEmergente;
    }

    public void setNotificacionEmergente(Boolean notificacionEmergente) {
        this.notificacionEmergente = notificacionEmergente;
    }
}
