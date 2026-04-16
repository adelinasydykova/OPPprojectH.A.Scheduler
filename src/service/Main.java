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
            System.out.println("3. Add Doctor");
            System.out.println("4. Show Doctors");
            System.out.println("5. Update Patient");
            System.out.println("6. Delete Patient");
            System.out.println("7. Exit");
            System.out.println("8. Save Patients to File");
            System.out.println("9. Export Patients to CSV");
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
                    System.out.println("Enter doctor ID: ");
                    int dId;

                    try {
                        dId = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Invalid ID! Please enter a number.");
                        scanner.nextLine(); // очистка
                        break;
                    }
                    scanner.nextLine();

                    System.out.println("Enter name: ");
                    String dName = scanner.nextLine();

                    System.out.println("Enter specialization: ");
                    String spec = scanner.nextLine();

                    Doctor doctor = new Doctor(dId, dName, spec);
                    service.addDoctor(doctor);

                    System.out.println("Doctor added!");
                    break;

                case 4:
                    service.showDoctors();
                    break;

                case 5:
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

                case 6:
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

                case 7:
                    System.out.println("Goodbye!");
                    break;

                case 8:
                    service.savePatientsToFile();
                    break;

                case 9:
                    service.exportPatientsToCSV();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }  while (choice != 7) ;
    }
}