package com.example.APIG8SURANOTIFICACIONES.servicios;

import com.example.APIG8SURANOTIFICACIONES.modelos.Notificacion;
import com.example.APIG8SURANOTIFICACIONES.repositorios.IRepositorioNotificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ServicioNotificacion {
    //El servicio utiliza al repositorio
    // a este uso se le llama inyección de dependencias
    @Autowired
    IRepositorioNotificacion repositorioNotificacion;

    // se crean funciones públicas para activar cada consulta
    //que se quiera ofrecer

    public Notificacion save(Notificacion information){
        return this.repositorioNotificacion.save(information);
    };

    public List<Notificacion> searchEvery(){
        return this.repositorioNotificacion.findAll();
    };

    public Notificacion searchForID(Integer id)throws Exception{
        //1para buscar por id primero debo utilizar
        // la clase optional de JAVA
        Optional<Notificacion> notificacionBuscado=this.repositorioNotificacion.findById(id);
        if (notificacionBuscado.isPresent()){
            return notificacionBuscado.get();
        }else {
            throw new Exception("No se encontro el mensaje buscado");
        }
    };
}
