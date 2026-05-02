package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.Validator;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class PatientService implements Searchable<Patient> {

    private final DataStore<Patient> store;
    private static final Logger log = Logger.getLogger(PatientService.class.getName());

    public PatientService(DataStore<Patient> store) {
        this.store = store;
    }

    public void add(Patient patient) {
        Validator.validateName(patient.getName());
        store.save(patient.getId(), patient);
        log.info("Patient added: " + patient.getId());
    }

    public Patient searchById(String id) {
        return store.get(id);
    }

    public List<Patient> searchByName(String name) {
        return store.getAll().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public List<Patient> searchByAge(int age) {
        return store.getAll().stream()
                .filter(p -> p.getAge() == age)
                .collect(Collectors.toList());
    }

    @Override
    public List<Patient> search(String keyword) {
        return store.getAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Patient> getAll() {
        return store.getAll();
    }

    public void delete(String id) {
        store.delete(id);
    }

    public void updateName(String id, String newName) {
        Patient p = store.get(id);
        if (p != null) {
            Validator.validateName(newName);
            p.setName(newName);
        }
    }


}