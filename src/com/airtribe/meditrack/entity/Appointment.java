package com.airtribe.meditrack.entity;

import java.time.LocalDateTime;

public class Appointment implements Cloneable {

    private final String id;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime date;
    private AppointmentStatus status;

    public Appointment(String id, Patient p, Doctor d, LocalDateTime date) {
        this.id = id;
        this.patient = p;
        this.doctor = d;
        this.date = date;
        this.status = AppointmentStatus.PENDING;
    }

    public String getId() { return id; }

    public AppointmentStatus getStatus() { return status; }

    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
    }
    public void confirm() {
        this.status = AppointmentStatus.CONFIRMED;
    }
    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    @Override
    @SuppressWarnings("MethodDoesntCallSuperMethod")
    public Appointment clone() {
        return new Appointment(
                id,
                patient.clone(),
                doctor,
                date
        );
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Patient: " + patient.getName() +
                " | Doctor: " + doctor.getName() +
                " | Time: " + date +
                " | Status: " + status;
    }
}