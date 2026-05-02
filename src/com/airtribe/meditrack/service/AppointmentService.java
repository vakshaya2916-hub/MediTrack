package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.exception.*;

import java.util.logging.Logger;

public class AppointmentService {

    private final DataStore<Appointment> store;
    private static final Logger log = Logger.getLogger("AppointmentService");

    public AppointmentService(DataStore<Appointment> store) {
        this.store = store;
    }

    public void create(Appointment a) {
        store.save(a.getId(), a);
        log.info("Appointment created");
    }

    public void cancel(String id) {
        Appointment a = store.get(id);
        if (a == null) {
            throw new AppointmentNotFoundException("Not found");
        }
        a.cancel();
        log.info("Appointment cancelled");
    }
    public java.util.List<Appointment> getAll() {
        return store.getAll();
    }

    public void confirm(String id) {
        Appointment a = store.get(id);

        if (a == null) {
            throw new AppointmentNotFoundException("Not found");
        }

        a.confirm();
        log.info("Appointment confirmed");
    }

    public Appointment getById(String id) {
        return store.get(id);
    }
}