package com.mensaje.notificacion.implementation;

import com.mensaje.notificacion.interfaces.Notificacion;

public class NotificacionWhatsapp  implements Notificacion{
    @Override
    public String generarNotificacion(){
        return"Whatsapp enviado";
    }
    
}
