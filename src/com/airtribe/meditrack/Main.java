package com.airtribe.meditrack;

import com.airtribe.meditrack.config.AppConfig;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.factory.*;
import com.airtribe.meditrack.observer.*;
import com.airtribe.meditrack.concurrent.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.Logger;

public class Main {

    private static final Logger log = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        AppConfig config = AppConfig.getInstance();
        log.info("Starting Application: " + config.getAppName());

        Scanner sc = new Scanner(System.in);

        DataStore<Patient> patientStore = new DataStore<>();
        DataStore<Doctor> doctorStore = new DataStore<>();
        DataStore<Appointment> appointmentStore = new DataStore<>();

        PatientService patientService = new PatientService(patientStore);
        DoctorService doctorService = new DoctorService(doctorStore);
        AppointmentService appointmentService = new AppointmentService(appointmentStore);

        AppointmentNotifier notifier = new AppointmentNotifier();
        notifier.addObserver(new NotificationService());

        Timer timer = new Timer();

        // CSV Load
        if (args.length > 0 && args[0].equals("--loadData")) {
            try {
                // Load Patients
                List<Patient> loadedPatients = CSVUtil.loadPatients("patients.csv");
                for (Patient p : loadedPatients) {
                    patientService.add(p);
                }

                List<Doctor> loadedDoctors = CSVUtil.loadDoctors("doctors.csv");
                for (Doctor d : loadedDoctors) {
                    doctorService.add(
                            d.getName(),
                            d.getAge(),
                            d.getSpecialization(),
                            d.getFee()
                    );
                }

                log.info("Patients & Doctors loaded from CSV");

            } catch (Exception e) {
                log.severe("CSV load error: " + e.getMessage());
            }
        }

        while (true) {

            System.out.println("\n===== MediTrack Menu =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Create Appointment");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Search Patient");
            System.out.println("6. Generate Bill");
            System.out.println("7. Doctor Analytics");
            System.out.println("8. View Patients");
            System.out.println("9. View Doctors");
            System.out.println("10. Update Patient");
            System.out.println("11. Delete Patient");
            System.out.println("12. Update Doctor");
            System.out.println("13. Delete Doctor");
            System.out.println("14. View Appointments");
            System.out.println("15. Confirm Appointment");
            System.out.println("16. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Name: ");
                        String pname = sc.next();
                        System.out.print("Enter Age: ");
                        int page = sc.nextInt();

                        patientService.add(new Patient(
                                IdGenerator.generatePatientId(),
                                pname,
                                page
                        ));
                        break;

                    case 2:
                        System.out.print("Enter Name: ");
                        String dname = sc.next();
                        System.out.print("Enter Age: ");
                        int dage = sc.nextInt();
                        System.out.print("Enter Fee: ");
                        double fee = sc.nextDouble();

                        System.out.println("Choose Specialization:");
                        System.out.println("1. GENERAL");
                        System.out.println("2. CARDIOLOGY");
                        System.out.println("3. DERMATOLOGY");

                        int specChoice = sc.nextInt();
                        Specialization spec;

                        switch (specChoice) {
                            case 1: spec = Specialization.GENERAL; break;
                            case 2: spec = Specialization.CARDIOLOGY; break;
                            case 3: spec = Specialization.DERMATOLOGY; break;
                            default:
                                log.warning("Invalid choice. Defaulting to GENERAL");
                                spec = Specialization.GENERAL;
                        }

                        doctorService.add(dname, dage, spec, fee);
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        String pid = IdGenerator.normalizeId(sc.next());

                        System.out.print("Enter Doctor ID: ");
                        String did = IdGenerator.normalizeId(sc.next());

                        Patient patient = patientService.searchById(pid);
                        Doctor doctor = doctorService.getById(did);

                        if (patient == null || doctor == null) {
                            log.warning("Invalid Patient or Doctor ID");
                            break;
                        }

                        System.out.print("Enter hour (0-23): ");
                        int hour = sc.nextInt();

                        System.out.print("Enter minute (0-59): ");
                        int min = sc.nextInt();

                        if (hour < 9 || hour > 18) {
                            log.warning("Doctor available only between 9AM-6PM");
                            break;
                        }

                        LocalDateTime dateTime = DateUtil.now()
                                .withHour(hour)
                                .withMinute(min);

                        Appointment appt = new Appointment(
                                IdGenerator.generateAppointmentId(),
                                patient,
                                doctor,
                                dateTime
                        );

                        appointmentService.create(appt);
                        notifier.notifyObservers("Appointment Created");
                        timer.schedule(new ReminderTask(), 5000);
                        break;

                    case 4:
                        System.out.print("Enter Appointment ID: ");
                        appointmentService.cancel(IdGenerator.normalizeId(sc.next()));
                        break;

                    case 5:
                        System.out.println("1.ID 2.Name 3.Age 4.All");
                        int op = sc.nextInt();

                        switch (op) {
                            case 1:
                                System.out.print("Enter ID: ");
                                log.info(String.valueOf(
                                        patientService.searchById(IdGenerator.normalizeId(sc.next()))
                                ));
                                break;
                            case 2:
                                System.out.print("Enter Name: ");
                                log.info("Found: " + patientService.searchByName(sc.next()).size());
                                break;
                            case 3:
                                System.out.print("Enter Age: ");
                                log.info("Found: " + patientService.searchByAge(sc.nextInt()).size());
                                break;
                            case 4:
                                log.info("Total: " + patientService.getAll().size());
                                break;
                        }
                        break;

                    case 6:

                        System.out.print("Enter Appointment ID: ");
                        String aid = IdGenerator.normalizeId(sc.next());

                        Appointment a = appointmentService.getById(aid);

                        if (a == null) {
                            System.out.println("Appointment not found");
                            break;
                        }

                        if (a.getStatus() != AppointmentStatus.CONFIRMED) {
                            System.out.println("Bill can only be generated for CONFIRMED appointments");
                            break;
                        }

                        double baseAmount = a.getDoctor().getFee();

                        System.out.println("Choose Billing Type:");
                        System.out.println("1. Standard (Tax)");
                        System.out.println("2. Insurance (50% off)");

                        int billchoice = sc.nextInt();

                        String type = (billchoice == 2) ? "INSURANCE" : "STANDARD";

                        Bill bill = BillFactory.create(type, baseAmount);
                        double total = bill.calculate();

                        System.out.println("----- BILL SUMMARY -----");
                        System.out.println("Appointment ID: " + aid);
                        System.out.println("Patient: " + a.getPatient().getName());
                        System.out.println("Doctor: " + a.getDoctor().getName());
                        System.out.println("Base Fee: " + baseAmount);
                        System.out.println("Final Amount: " + total);

                        break;
                    case 7:

                        System.out.println("Doctor Analytics:");
                        System.out.println("1. Filter by Specialization : GENERAL/CARDIOLOGY/DERMATOLOGY");
                        System.out.println("2. Average Fee");
                        System.out.println("3. Count by Specialization");

                        int ch = sc.nextInt();

                        switch (ch) {

                            case 1:
                                System.out.print("Enter specialization: ");
                                Specialization spec1 = Specialization.valueOf(sc.next().toUpperCase());

                                List<Doctor> filtered = doctorService.getAll().stream()
                                        .filter(d -> d.getSpecialization() == spec1)
                                        .collect(java.util.stream.Collectors.toList());

                                if (filtered.isEmpty()) {
                                    System.out.println("No doctors found");
                                } else {
                                    filtered.forEach(System.out::println);
                                }
                                break;

                            // 🔹 Average Fee
                            case 2:
                                double avgFee = doctorService.getAll().stream()
                                        .mapToDouble(Doctor::getFee)
                                        .average()
                                        .orElse(0);

                                System.out.println("Average Doctor Fee: " + avgFee);
                                break;

                            // 🔹 Count by Specialization (VERY IMPORTANT)
                            case 3:
                                Map<Specialization, Long> countMap = doctorService.getAll().stream()
                                        .collect(java.util.stream.Collectors.groupingBy(
                                                Doctor::getSpecialization,
                                                java.util.stream.Collectors.counting()
                                        ));

                                System.out.println("Doctors per Specialization:");
                                countMap.forEach((k, v) ->
                                        System.out.println(k + " → " + v)
                                );
                                break;

                            default:
                                System.out.println("Invalid option");
                        }

                        break;

                    case 8:
                        List<Patient> patients = patientService.getAll();

                        if (patients.isEmpty()) {
                            System.out.println("No patients available");
                        } else {
                            System.out.println("----- Patient List -----");
                            for (Patient pt : patients) {
                                System.out.println(pt);
                            }
                        }
                        break;

                    case 9:
                        List<Doctor> doctors = doctorService.getAll();

                        if (doctors.isEmpty()) {
                            System.out.println("No doctors available");
                        } else {
                            System.out.println("----- Doctor List -----");
                            for (Doctor doc : doctors) {
                                System.out.println(doc);
                            }
                        }
                        break;

                    case 10:
                        System.out.print("Enter Patient ID: ");
                        String upId = IdGenerator.normalizeId(sc.next());

                        System.out.print("Enter new name: ");
                        String newName = sc.next();

                        patientService.updateName(upId, newName);
                        log.info("Patient updated");
                        break;

                    case 11:
                        System.out.print("Enter Patient ID: ");
                        patientService.delete(IdGenerator.normalizeId(sc.next()));
                        log.info("Patient deleted");
                        break;

                    case 12:
                        System.out.print("Enter Doctor ID: ");
                        String did2 = IdGenerator.normalizeId(sc.next());

                        System.out.print("Enter new fee: ");
                        double newFee = sc.nextDouble();

                        doctorService.updateFee(did2, newFee);
                        log.info("Doctor updated");
                        break;

                    case 13:
                        System.out.print("Enter Doctor ID: ");
                        doctorService.delete(IdGenerator.normalizeId(sc.next()));
                        log.info("Doctor deleted");
                        break;

                    case 14:
                        List<Appointment> list = appointmentService.getAll();

                        if (list.isEmpty()) {
                            System.out.println("No appointments available");
                        } else {
                            System.out.println("----- Appointment List -----");
                            for (Appointment ap1 : list) {
                                System.out.println(ap1);
                            }
                        }
                        break;
                    case 15:
                        System.out.print("Enter Appointment ID: ");
                        appointmentService.confirm(IdGenerator.normalizeId(sc.next()));
                        break;
                    case 16:
                        try {
                            CSVUtil.savePatients(patientService.getAll(), "patients.csv");
                            log.info("Saved");
                        } catch (Exception e) {
                            log.severe("Save error");
                        }
                        log.info("Exiting...");
                        System.exit(0);
                        break;

                    default:
                        log.warning("Invalid option");
                }

            } catch (Exception e) {
                log.severe("Error: " + e.getMessage());
            }
        }
    }
}