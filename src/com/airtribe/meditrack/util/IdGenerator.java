package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger patientCounter = new AtomicInteger(1);
    private static final AtomicInteger doctorCounter = new AtomicInteger(1);
    private static final AtomicInteger appointmentCounter = new AtomicInteger(1);

    public static String generatePatientId() {
        return "PAT" + patientCounter.getAndIncrement();
    }

    public static String generateDoctorId() {
        return "DOC" + doctorCounter.getAndIncrement();
    }

    public static String generateAppointmentId() {
        return "APT" + appointmentCounter.getAndIncrement();
    }

    // Normalize input (updated)
    public static String normalizeId(String input) {
        input = input.trim().toUpperCase();

        // Fix cases like 1D1 → ID1 (legacy support)
        if (input.matches("\\d+D\\d+")) {
            input = input.substring(input.indexOf('D') + 1);
        }

        // Already valid PAT/DOC/APT
        if (input.startsWith("PAT") || input.startsWith("DOC") || input.startsWith("APT")) {
            return input;
        }

        // If user enters just number → assume Patient ID
        if (input.matches("\\d+")) {
            return "PAT" + input;
        }

        return input;
    }
}