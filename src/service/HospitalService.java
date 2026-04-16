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

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void showPatients() {
        for (Patient p : patients) {
            System.out.println(p.getInfo());
        }
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            System.out.println(d.getInfo());
        }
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


        public void loadPatientsFromFile () {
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

            public void exportPatientsToCSV() {
                try {
                    FileWriter writer = new FileWriter("patients.csv");

                    writer.write("ID,Name,Email,Phone,Age\n"); // заголовки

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
        }

