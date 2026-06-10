package com.mensaje.notificacion.service;

import org.springframework.stereotype.Service;

import com.mensaje.notificacion.Factory.NotificacionFactory;
import com.mensaje.notificacion.interfaces.Notificacion;

@Service

public class NotificacionService {

    public String generarNotificacion (String tipo){
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo);

        return notificacion.generarNotificacion();
    }
    
}
