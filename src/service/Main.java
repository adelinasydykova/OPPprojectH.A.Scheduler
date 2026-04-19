package service;

import model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        HospitalService service = new HospitalService();
        service.loadPatientsFromFile();
        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("\n--- Hospital Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Show Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println();
            System.out.println("5. Add Doctor");
            System.out.println("6. Show Doctors");
            System.out.println("7. Update Doctor");
            System.out.println("8. Delete Doctor");
            System.out.println();
            System.out.println("9. Add Appointment");
            System.out.println("10. Show Appointments");
            System.out.println("11. Update Appointment");
            System.out.println("12. Delete Appointment");
            System.out.println();
            System.out.println("13. Save Patients to File");
            System.out.println("14. Save Doctors to File");
            System.out.println("15. Export Patients to CSV");
            System.out.println("16. Export Doctors to CSV");
            System.out.println("17. Exit");
            System.out.println();
            System.out.println("Choose: ");

            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // очистка
                continue;
            }
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter patient ID: ");
                    int pId;
                    try {
                        pId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    System.out.println("Enter name: ");
                    String pName = scanner.nextLine();
                    if (pName.trim().isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }
                    if (!pName.matches("[a-zA-Z ]+")) {
                        System.out.println("Name must contain only letters!");
                        break;
                    }

                    System.out.println("Enter email: ");
                    String email = scanner.nextLine();
                    if (!email.contains("@")) {
                        System.out.println("Invalid email!");
                        break;
                    }

                    System.out.println("Enter phone: ");
                    String phone = scanner.nextLine();

                    System.out.println("Enter age: ");
                    int age;
                    try {
                        age = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid age!");
                        scanner.nextLine();
                        break;
                    }

                    Patient patient = new Patient(pId, pName, email, phone, age);
                    service.addPatient(patient);

                    System.out.println("Patient added!");
                    break;

                case 2:
                    service.showPatients();
                    break;

                case 3:
                    System.out.print("Enter patient ID to update: ");
                    int upId;

                    try {
                        upId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    service.updatePatient(upId, newName, newEmail);
                    break;

                case 4:
                    System.out.print("Enter patient ID to delete: ");
                    int delId;

                    try {
                        delId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    service.deletePatient(delId);
                    break;


                case 5:
                    System.out.println("Enter doctor ID: ");
                    int dId;

                    try {
                        dId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    System.out.println("Enter name: ");
                    String dName = scanner.nextLine();
                    if (dName.trim().isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }
                    if (!dName.matches("[a-zA-Z ]+")) {
                        System.out.println("Name must contain only letters!");
                        break;
                    }
                    System.out.println("Enter specialization: ");
                    String spec = scanner.nextLine();
                    if (spec.trim().isEmpty()) {
                        System.out.println("Specialization cannot be empty!");
                        break;
                    }
                    if (!spec.matches("[a-zA-Z ]+")) {
                        System.out.println("Specialization must contain only letters!");
                        break;
                    }
                    Doctor doctor = new Doctor(dId, dName, spec);
                    service.addDoctor(doctor);
                    break;


                case 6:
                    service.showDoctors();
                    break;

                case 7:
                    System.out.print("Enter Doctor ID to update: ");
                    int updId;

                    try {
                        updId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    System.out.print("Enter new name: ");
                    String newNameD = scanner.nextLine();

                    System.out.println("Enter new specialization: ");
                    String newSpec = scanner.nextLine();

                    service.updateDoctor(updId, newNameD, newSpec);
                    break;

                case 8:
                    System.out.print("Enter Doctor ID to delete: ");
                    int deldId;

                    try {
                        deldId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    service.deleteDoctor(deldId);
                    break;


                case 9:
                    System.out.println("Enter appointment ID: ");
                    int apId = scanner.nextInt();

                    System.out.println("Enter patient ID: ");
                    pId = scanner.nextInt();

                    System.out.println("Enter doctor ID: ");
                    dId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter date: ");
                    String date = scanner.nextLine();

                    System.out.println("Enter time: ");
                    String time = scanner.nextLine();

                    System.out.println("Enter status (Scheduled| Completed | Cancelled: ");
                    String status = scanner.nextLine();

                    service.addAppointment(new Appointment(apId, pId, dId, date, time, status));
                    break;

                case 10:
                    service.showAppointments();
                    break;

                case 11:
                    System.out.print("Enter Appointment ID to update: ");
                    int upApId;

                    try {
                        upApId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    System.out.print("Enter new date: ");
                    String newDate = scanner.nextLine();

                    System.out.print("Enter new time: ");
                    String newTime = scanner.nextLine();

                    System.out.print("Enter new status (Scheduled| Completed | Cancelled: ");
                    String newStatus = scanner.nextLine();

                    service.updateAppointment(upApId, newDate, newTime, newStatus);
                    break;


                case 12:
                    System.out.print("Enter Appointment ID to delete: ");
                    int delApId;

                    try {
                        delApId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine();
                        break;
                    }
                    scanner.nextLine();

                    service.deleteAppointment(delApId);
                    break;



                case 13:
                    service.savePatientsToFile();
                    break;

                case 14:
                    service.saveDoctorsToFile();
                    break;

                case 15:
                    service.exportPatientsToCSV();
                    break;

                case 16:
                    service.exportDoctorsToCSV();
                    break;

                case 17:
                    System.out.println("Goodbye!");
                    break;


                default:
                    System.out.println("Invalid choice!");
            }
        }  while (choice != 17) ;
    }
}