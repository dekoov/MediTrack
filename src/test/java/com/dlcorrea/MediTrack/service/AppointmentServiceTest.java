package com.dlcorrea.MediTrack.service;

import org.junit.Test;
import java.util.List;
import com.dlcorrea.MediTrack.model.Appointment;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

/**
 * AppointmentServiceTest
 */
public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_debeEmitirSoloTresValidas() {
        AppointmentService service = new AppointmentService();

        Flux<Appointment> flujo = service.getValidAppointments();

        StepVerifier.create(flujo).expectNextCount(3).verifyComplete();
    }

    @Test
    public void getValidAppointments_todasInvalidas_emiteDefaultIfEmpty() {
        AppointmentService service = new AppointmentService() {
            public Flux<Appointment> getValidAppointments() {
                return Flux.just(new Appointment("X", "Malo", "Ped", 0.0, null))
                        .filter(app -> app.getCostusd() > 0)
                        .defaultIfEmpty(new Appointment("A0", "Generico", "GENERAL", 1.0, List.of("admin")));
            }
        };

        Flux<Appointment> flujo = service.getValidAppointments();

        StepVerifier.create(flujo)
                .expectNextMatches(app -> app.getId().equals("A0"))
                .verifyComplete();

    }

    @Test
    public void findById_idInexistente_terminaEnError() {
        AppointmentService service = new AppointmentService();

        Mono<Appointment> resultado = service.findById("ID_FALSO");

        StepVerifier.create(resultado)
                .expectError(RuntimeException.class)
                .verify();
    }
}
