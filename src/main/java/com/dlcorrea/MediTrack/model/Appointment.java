package com.dlcorrea.MediTrack.model;

import java.util.*;

public final class Appointment {
    private final String id;
    private final String patientName;
    private final String specialty;
    private final Double costUsd;
    private final List<String> notifyEmails;

    public Appointment(String id, String patientName, String specialty, Double costUsd, List<String> notifyEmails) {
        this.id = id;
        this.patientName = patientName;
        this.specialty = specialty;
        this.costUsd = costUsd;
        this.notifyEmails = notifyEmails != null ? Collections.unmodifiableList(new ArrayList<>(notifyEmails))
                : Collections.emptyList();
    }

    public String getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Double getCostusd() {
        return costUsd;
    }

    public List<String> getNotifyEmails() {
        return Collections.unmodifiableList(new ArrayList<>(this.notifyEmails));
    }

}
