package com.mensaje.notificacion.implementation;

import com.mensaje.notificacion.interfaces.Notificacion;

public class NotificacionEmail  implements Notificacion{

    @Override
    public String generarNotificacion(){
        return "Correo enviado correctamente";
    }
    
}
