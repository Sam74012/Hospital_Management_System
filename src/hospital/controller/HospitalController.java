package hospital.controller;

import hospital.exceptions.RecordNotFoundException;
import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.repository.PatientRepository;
import hospital.repository.DoctorRepository;
import java.util.List;

/** Coordinates use-cases between the console view and repositories. */
public class HospitalController {
    private final PatientRepository patients;
    private final DoctorRepository doctors;

    public HospitalController(PatientRepository p, DoctorRepository d) {
        patients = p;
        doctors = d;
    }

    public Patient addPatient(String name, int age, String phoneNumber, String ailment, String bloodGroup) {
        return patients.create(name, age, phoneNumber, ailment, bloodGroup);
    }

    public List<Patient> getPatients() {
        return patients.findAll();
    }

    public Patient getPatient(int id) {
        return patients.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Patient ID " + id + " was not found."));
    }

    public void updatePatient(int id, Patient p) {
        patients.update(id, p);
    }

    public void deletePatient(int id) {
        patients.delete(id);
    }

    public Doctor addDoctor(String name, int age, String phoneNumber, String specialization, String roomNumber) {
        return doctors.create(name, age, phoneNumber, specialization, roomNumber);
    }

    public List<Doctor> getDoctors() {
        return doctors.findAll();
    }

    public Doctor getDoctor(int id) {
        return doctors.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Doctor ID " + id + " was not found."));
    }

    public void updateDoctor(int id, Doctor d) {
        doctors.update(id, d);
    }

    public void deleteDoctor(int id) {
        doctors.delete(id);
    }
}