package com.mensaje.notificacion.implementation;

import com.mensaje.notificacion.interfaces.Notificacion;

public class NotificacionSms implements Notificacion {

    @Override
    public String generarNotificacion(){
        return "mensaje enviado";
    }
    
}
