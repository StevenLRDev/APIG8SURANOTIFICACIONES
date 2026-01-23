package com.example.APIG8SURANOTIFICACIONES;

import com.example.APIG8SURANOTIFICACIONES.modelos.Notificacion;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.management.Notification;

@SpringBootApplication
public class Apig8SuranotificacionesApplication {
	public static void main(String[] args) {

        //Como se usa una Clase?
        // Como se crea un Objeto?
        //Qué es un modificador de Acceso?
        // Qué es Encapsulamiento?

        Notificacion informacion=new Notificacion();

        informacion.getId();


        SpringApplication.run(Apig8SuranotificacionesApplication.class, args);



	}





}
