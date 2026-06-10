package com.mensaje.notificacion.Factory;

import com.mensaje.notificacion.implementation.NotificacionEmail;
import com.mensaje.notificacion.implementation.NotificacionSms;
import com.mensaje.notificacion.implementation.NotificacionWhatsapp;
import com.mensaje.notificacion.interfaces.Notificacion;

public class NotificacionFactory {

    public static Notificacion crearNotificacion( String tipo){

        if (tipo.equalsIgnoreCase("SMS")) {
            return new NotificacionSms();
        }
        if (tipo.equalsIgnoreCase("EMAIL")) {
            return new NotificacionEmail();
        }
        if (tipo.equalsIgnoreCase("WHATSAPP")) {
            return new NotificacionWhatsapp();
        }
        throw new IllegalArgumentException("tipo de notificacion no valida");

    }
    
}
