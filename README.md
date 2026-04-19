Hospital Appointment Scheduler

Student Information
Name: Sydykova Adelina

# Description:
This project is a Hospital Appointment Scheduler system that allows managing patients, doctors, and appointments in a clinic or hospital.  
The system provides functionality to create, view, update, and delete records, as well as save and load data from files.


# Objectives:
- To develop a console-based application using Object-Oriented Programming (OOP)
- To implement CRUD operations for managing data
- To store data in files for persistence
- To validate user input and handle errors
- To design a modular and maintainable system
- To support data import and export

---

# Entities:
Patient
- ID
- Name
- Email
- Phone
- Age

Doctor
- ID
- Name
- Specialization

 Appointment
- ID
- Patient ID
- Doctor ID
- Date
- Time
- Status (Scheduled, Completed, Cancelled)


# System Relationships:
- One patient can have multiple appointments
- One doctor can have multiple appointments
- Appointment connects patient and doctor


# Project Requirements List:
1. Add new patient
2. View patients
3. Add new doctor
4. View doctors
5. Update patient information
6. Delete patient
7. Command-line interface (CLI)
8. Input validation (name, email, numeric values)
9. Error handling using try-catch
10. Save data to file (patients.txt)
11. Load data from file
12. Export data to CSV file


# Documentation:
Classes
- **Person** – base class with common fields (id, name)
- **Patient** – extends Person and includes email, phone, and age
- **Doctor** – extends Person and includes specialization
- **Appointment** – stores appointment details
- **HospitalService** – contains business logic and CRUD operations
- **Main** – handles user interaction through CLI

---

# Functionality

 CRUD Operations
- Create: add patients and doctors
- Read: display lists of patients and doctors
- Update: modify patient information
- Delete: remove patients

Input Validation
- Prevent empty or invalid names
- Validate email format
- Ensure numeric input for IDs and age

Error Handling
- Prevent program crashes using try-catch blocks

Data Persistence
- Save data to file (`patients.txt`)
- Load data automatically when program starts

Export
- Export patient data to CSV file (`patients.csv`)


# Screenshots
(In presentation)

# Presentation
https://github.com/adelinasydykova/OPPprojectH.A.Scheduler/blob/main/Hospital%20Appointment%20Scheduler.pptx
