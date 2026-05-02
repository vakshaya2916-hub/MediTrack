package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.*;

import java.io.*;
import java.util.*;

public class CSVUtil {

    // SAVE PATIENTS
    public static void savePatients(List<Patient> patients, String file) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Patient p : patients) {
                bw.write(p.getId() + "," + p.getName() + "," + p.getAge());
                bw.newLine();
            }
        }
    }

    // LOAD PATIENTS
    public static List<Patient> loadPatients(String file) throws Exception {
        List<Patient> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                list.add(new Patient(data[0], data[1], Integer.parseInt(data[2])));
            }
        }
        return list;
    }

    public static List<Doctor> loadDoctors(String file) throws Exception {
        List<Doctor> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                list.add(new Doctor(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        Specialization.valueOf(data[4]),
                        Double.parseDouble(data[3])
                ));
            }
        }

        return list;
    }
}