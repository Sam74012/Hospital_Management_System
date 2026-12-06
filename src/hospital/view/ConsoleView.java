package hospital.view;

import hospital.controller.HospitalController;
import hospital.model.Patient;
import hospital.model.Doctor;
import java.util.Scanner;
import java.util.List;

/** Console user interface; it never accesses repositories directly. */
public class ConsoleView {
    private final HospitalController controller;
    private final Scanner input;

    public ConsoleView(HospitalController c, Scanner s) {
        controller = c;
        input = s;
    }

    public void start() {
        boolean running = true;
        System.out.println("====================================");
        System.out.println("     HOSPITAL MANAGEMENT SYSTEM     ");
        System.out.println("====================================");

        while (running) {
            System.out.println("\n1. Patient Management\n2. Doctor Management\n0. Exit");
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1 -> patientMenu();
                    case 2 -> doctorMenu();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you. Application closed.");
                    }
                    default -> System.out.println("Please select 0, 1 or 2.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void patientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- PATIENT MENU ---\n1. Add\n2. View all\n3. Search by ID\n4. Update\n5. Delete\n0. Back");
            int c = readInt("Choose: ");
            try {
                switch (c) {
                    case 1 -> addPatient();
                    case 2 -> showPatients(controller.getPatients());
                    case 3 -> System.out.println(controller.getPatient(readInt("Patient ID: ")).summary());
                    case 4 -> updatePatient();
                    case 5 -> deletePatient();
                    case 0 -> back = true;
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void doctorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- DOCTOR MENU ---\n1. Add\n2. View all\n3. Search by ID\n4. Update\n5. Delete\n0. Back");
            int c = readInt("Choose: ");
            try {
                switch (c) {
                    case 1 -> addDoctor();
                    case 2 -> showDoctors(controller.getDoctors());
                    case 3 -> System.out.println(controller.getDoctor(readInt("Doctor ID: ")).summary());
                    case 4 -> updateDoctor();
                    case 5 -> deleteDoctor();
                    case 0 -> back = true;
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void addPatient() {
        String name = readText("Name: ");
        int age = readAge("Age: ");
        String phoneNumber = readPhoneNumber("10-digit phone: ");
        String ailment = readText("Ailment: ");
        String bloodGroup = readBloodGroup("Blood group: ");
        Patient createdPatient=controller.addPatient(name, age, phoneNumber, ailment, bloodGroup);
        System.out.println("Patient added successfully with ID: " + createdPatient.getId());
    }

    private void updatePatient() {
        int id = readInt("Existing patient ID: ");
        System.out.println("Current: " + controller.getPatient(id).summary());
        String name = readText("New name: ");
        int age = readAge("New age: ");
        String phoneNumber = readPhoneNumber("New 10-digit phone: ");
        String ailment = readText("New ailment: ");
        String bloodGroup = readBloodGroup("New blood group: ");
        controller.updatePatient(id, new Patient(id, name, age, phoneNumber, ailment, bloodGroup));
        System.out.println("Patient updated successfully.");
    }

    private void deletePatient() {
        int id = readInt("Patient ID to delete: ");
        Patient patient = controller.getPatient(id);
        System.out.println("Record to delete: " + patient.summary());
        if (readConfirmation("Are you sure you want to delete this patient? (y/n): ")) {
            controller.deletePatient(id);
            System.out.println("Patient deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void addDoctor() {
        String name = readText("Name: ");
        int age = readAge("Age: ");
        String phoneNumber = readPhoneNumber("10-digit phone: ");
        String specialization = readText("Specialization: ");
        String roomNumber = readText("Room: ");
        Doctor createdDoctor = controller.addDoctor(name, age, phoneNumber, specialization, roomNumber);
        System.out.println("Doctor added successfully with ID: " + createdDoctor.getId());
    }

    private void updateDoctor() {
        int id = readInt("Existing doctor ID: ");
        System.out.println("Current: " + controller.getDoctor(id).summary());
        String name = readText("New name: ");
        int age = readAge("New age: ");
        String phoneNumber = readPhoneNumber("New 10-digit phone: ");
        String specialization = readText("New specialization: ");
        String roomNumber = readText("New room: ");
        controller.updateDoctor(id, new Doctor(id, name, age, phoneNumber, specialization, roomNumber));
        System.out.println("Doctor updated successfully.");
    }

    private void deleteDoctor() {
        int id = readInt("Doctor ID to delete: ");
        Doctor doctor = controller.getDoctor(id);
        System.out.println("Record to delete: " + doctor.summary());
        if (readConfirmation("Are you sure you want to delete this doctor? (y/n): ")) {
            controller.deleteDoctor(id);
            System.out.println("Doctor deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void showPatients(List<Patient> list) {
        if (list.isEmpty()) {
            System.out.println("No patient records.");
            return;
        }
        list.forEach(p -> System.out.println(p.summary()));
    }

    private void showDoctors(List<Doctor> list) {
        if (list.isEmpty()) {
            System.out.println("No doctor records.");
            return;
        }
        list.forEach(d -> System.out.println(d.summary()));
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String v = input.nextLine().trim();
            if (!v.isEmpty()) {
                return v;
            }
            System.out.println("This field cannot be blank.");
        }
    }

    private int readAge(String prompt) {
        while (true) {
            int age = readInt(prompt);
            if (age >= 0) {
                return age;
            }
            System.out.println("Age must be a non-negative integer.");
        }
    }

    private String readPhoneNumber(String prompt) {
        while (true) {
            String phone = readText(prompt);
            if (phone.matches("[0-9]{10}")) {
                return phone;
            }
            System.out.println("Phone must contain exactly 10 digits.");
        }
    }

    private String readBloodGroup(String prompt) {
        while (true) {
            String blood = readText(prompt);
            if (blood.matches("(?i)(A|B|AB|O)[+-]")) {
                return blood.toUpperCase();
            }
            System.out.println("Enter a valid blood group (A+, A-, B+, B-, AB+, AB-, O+, O-).");
        }
    }

    private boolean readConfirmation(String prompt) {
        while (true) {
            String answer = readText(prompt).toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please enter 'y' (yes) or 'n' (no).");
        }
    }
}