package com.mensaje.notificacion.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mensaje.notificacion.service.NotificacionService;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(
            NotificacionService service) {
        this.service = service;
    }

    @GetMapping("/notificaciones/{tipo}")
    public String enviar(
            @PathVariable String tipo) {

        return service.generarNotificacion(tipo);
    }
}
