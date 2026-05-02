package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.*;
import java.util.logging.Logger;

public class DoctorService {

    private final DataStore<Doctor> store;
    private static final Logger log = Logger.getLogger("DoctorService");

    public DoctorService(DataStore<Doctor> store) {
        this.store = store;
    }

    public void add(String name, int age, Specialization spec, double fee) {

        Validator.validateName(name);
        Validator.validateAge(age);

        Doctor d = new Doctor(
                IdGenerator.generateDoctorId(),
                name,
                age,
                spec,
                fee
        );

        store.save(d.getId(), d);
        log.info("Doctor added: " + d.getId());
    }
    public Doctor getById(String id) {
        return store.get(id);
    }

    public List<Doctor> getAll() {
        return store.getAll();
    }

    public void updateFee(String id, double newFee) {
        Doctor d = store.get(id);

        if (d != null) {
            d.setFee(newFee);
        }
    }

    public void delete(String id) {
        store.delete(id);
    }
}