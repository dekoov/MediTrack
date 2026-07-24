package com.dlcorrea.MediTrack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dlcorrea.MediTrack.model.Appointment;
import com.dlcorrea.MediTrack.service.AppointmentService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * AppointmentController
 */
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Appointment> getAll() {
        return service.getValidAppointments();
    }

    @GetMapping("/{id}")
    public Mono<Appointment> getById(@PathVariable String id) {
        return service.findById(id);
    }

}
