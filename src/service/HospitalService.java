package service;

import model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class HospitalService {

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public void showPatients() {
        for (Patient p : patients) {
            System.out.println(p.getInfo());
        }
    }

    public void deletePatient(int id) {
        boolean removed = patients.removeIf(p -> p.getId() == id);

        if (removed) {
            System.out.println("Patient deleted!");
        } else {
            System.out.println("Patient not found!");
        }
    }

    public void updatePatient(int id, String newName, String newEmail) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                p.setName(newName);
                p.setEmail(newEmail);
                System.out.println("Patient updated!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }


    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("Doctor added!");
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            System.out.println(d.getInfo());
        }
    }

    public void deleteDoctor(int id) {
        boolean removed = doctors.removeIf(d -> d.getId() == id);

        if (removed) {
            System.out.println("Doctor deleted!");
        } else {
            System.out.println("Doctor not found!");
        }
    }

    public void updateDoctor(int id, String name, String specialization) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                d.setName(name);
                d.setSpecialization(specialization);
                System.out.println("Doctor updated!");
                return;
            }
        }
        System.out.println("Doctor not found!");
    }


    public void addAppointment(Appointment appointment) {
        if (!patientExists(appointment.getPatientId())) {
            System.out.println("Patient not found!");
            return;
        }

        if (!doctorExists(appointment.getDoctorId())) {
            System.out.println("Doctor not found!");
            return;
        }

        appointments.add(appointment);
        System.out.println("Appointment added!");
    }

    public void showAppointments() {
        for (Appointment a : appointments) {
            System.out.println("Appointment ID: " + a.getId() +
                    ", Patient ID: " + a.getPatientId() +
                    ", Doctor ID: " + a.getDoctorId() +
                    ", Date: " + a.getDate() +
                    ", Time: " + a.getTime() +
                    ", Status: " + a.getStatus());
        }
    }

    public void deleteAppointment(int id) {
        boolean removed = appointments.removeIf(a -> a.getId() == id);

        if (removed) {
            System.out.println("Appointment deleted!");
        } else {
            System.out.println("Appointment not found!");
        }
    }

    public void updateAppointment(int id, String date, String time, String status) {
        for (Appointment a : appointments) {
            if (a.getId() == id) {
                a.setDate(date);
                a.setTime(time);
                a.setStatus(status);
                System.out.println("Appointment updated!");
                return;
            }
        }
        System.out.println("Appointment not found!");
    }


    public boolean patientExists(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return true;
        }
        return false;
    }

    public boolean doctorExists(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return true;
        }
        return false;
    }


    public void savePatientsToFile() {
        try {
            FileWriter writer = new FileWriter("patients.txt");

            for (Patient p : patients) {
                writer.write(p.getId() + "," +
                        p.getName() + "," +
                        p.getEmail() + "," +
                        p.getPhone() + "," +
                        p.getAge() + "\n");
            }
            writer.close();
            System.out.println("Patients saved to file!");
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }


    public void loadPatientsFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("patients.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String email = data[2];
                String phone = data[3];
                int age = Integer.parseInt(data[4]);

                Patient p = new Patient(id, name, email, phone, age);
                patients.add(p);
            }
            reader.close();
            System.out.println("Patients loaded from file!");
        } catch (IOException e) {
            System.out.println("No file found or error reading file.");
        }
    }

    public void saveDoctorsToFile() {
        try {
            FileWriter writer = new FileWriter("doctors.txt");

            for (Doctor d : doctors) {
                writer.write(d.getId() + "," +
                        d.getName() + "," +
                        d.getSpecialization() + "\n");
            }

            writer.close();
            System.out.println("Doctors saved to file!");
        } catch (IOException e) {
            System.out.println("Error saving doctors!");
        }
    }

    public void loadDoctorsFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("doctors.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String specialization = data[2];

                Doctor d = new Doctor(id, name, specialization);
                doctors.add(d);
            }
            reader.close();
            System.out.println("Doctors loaded from file!");
        } catch (IOException e) {
            System.out.println("No file found or error reading file.");
        }
    }

    public void exportPatientsToCSV() {
        try {
            FileWriter writer = new FileWriter("patients.csv");

            writer.write("ID,Name,Email,Phone,Age\n");

            for (Patient p : patients) {
                writer.write(p.getId() + "," +
                        p.getName() + "," +
                        p.getEmail() + "," +
                        p.getPhone() + "," +
                        p.getAge() + "\n");
            }
            writer.close();
            System.out.println("Patients exported to CSV!");
        } catch (IOException e) {
            System.out.println("Error exporting file!");
        }
    }

    public void exportDoctorsToCSV() {
        try {
            FileWriter writer = new FileWriter("doctors.csv");
            writer.write("ID,Name,Specialization\n");
            for (Doctor d : doctors) {
                writer.write(d.getId() + "," +
                        d.getName() + "," +
                        d.getSpecialization() + "\n");
            }
            writer.close();
            System.out.println("Doctors exported to CSV!");
        } catch (IOException e) {
            System.out.println("Error exporting doctors!");
        }
    }
}


