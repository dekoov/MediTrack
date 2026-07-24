package com.dlcorrea.MediTrack.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.dlcorrea.MediTrack.model.Appointment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * AppointmentService
 */

@Service
public class AppointmentService {

    private Flux<Appointment> getAllApointments() {
        return Flux.just(
                new Appointment("A1", "Juan Perez", "Cardiologia", 50.0, List.of("juan@mail.com")), // Valida
                new Appointment("A2", "Maria Gomez", "Pediatria", 0.0, List.of("maria@mail.com")), // Invalida, costo 0
                new Appointment("A3", "Carlos Ruiz", "Dermatologia", 40.0, List.of()), // Invalida, sin emails
                new Appointment("A4", "Ana Torres", "Neurologia", 80.0, List.of("ana@mail.com", "ana2@mail.com")), // Valida
                new Appointment("A5", "Luis Silva", "Traumatologia", 60.0, List.of("luis@gmail.com")) // Valida
        );
    }

    public Flux<Appointment> getValidAppointments() {
        return getAllApointments()
                .filter(app -> app.getCostusd() > 0 && app.getNotifyEmails() != null
                        && !app.getNotifyEmails().isEmpty())
                .map(app -> new Appointment(app.getId(), app.getPatientName(), app.getSpecialty(), app.getCostusd(),
                        app.getNotifyEmails()))
                .defaultIfEmpty(new Appointment("A0", "John Doe", "GENERAL", 1.0, List.of("admin@meditrack.com")));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                .filter(app -> app.getId().equals(id))
                .next()
                .switchIfEmpty(Mono.error(new RuntimeException("Cita no encontrada con ID " + id)));
    }
}
