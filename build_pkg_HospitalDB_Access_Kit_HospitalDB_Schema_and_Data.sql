-- ============================================================================
-- SQL Schema & Sample Data for MS Access (HospitalDB.accdb)
-- CNET323 Advanced Programming - Assignment 2
-- Student: HAYF MOFLEH ALSHAHRANI (202209302)
-- ============================================================================

CREATE TABLE Users (
    UserID AUTOINCREMENT PRIMARY KEY,
    Username TEXT(50) NOT NULL,
    Password TEXT(50) NOT NULL,
    FullName TEXT(100) NOT NULL,
    Role TEXT(50) NOT NULL
);

INSERT INTO Users (Username, Password, FullName, Role) VALUES ('admin', 'admin123', 'Hayf Mofleh Alshahrani', 'Administrator');
INSERT INTO Users (Username, Password, FullName, Role) VALUES ('dr_ahmed', 'pass123', 'Dr. Ahmed Al-Ghamdi', 'Administrator');
INSERT INTO Users (Username, Password, FullName, Role) VALUES ('staff1', 'staff123', 'Sara Al-Qahtani', 'Receptionist');

CREATE TABLE Patients (
    PatientID TEXT(20) PRIMARY KEY,
    FullName TEXT(100) NOT NULL,
    Age INTEGER,
    Gender TEXT(15),
    Department TEXT(60),
    AssignedDoctor TEXT(100),
    AdmissionDate TEXT(25),
    Status TEXT(40),
    Phone TEXT(25)
);

INSERT INTO Patients VALUES ('P-1001', 'Mohammed Ali Al-Harbi', 45, 'Male', 'Cardiology', 'Dr. Khalid Al-Zahrani', '2026-11-18', 'Admitted', '0501234567');
INSERT INTO Patients VALUES ('P-1002', 'Fatima Hassan Hakami', 32, 'Female', 'Neurology', 'Dr. Noura Al-Shehri', '2026-11-19', 'Under Observation', '0552345678');
INSERT INTO Patients VALUES ('P-1003', 'Abdullah Saeed Al-Maliki', 8, 'Male', 'Pediatrics', 'Dr. Tariq Al-Otaibi', '2026-11-20', 'Discharged', '0543456789');
INSERT INTO Patients VALUES ('P-1004', 'Aisha Ibrahim Faqihi', 58, 'Female', 'Orthopedics', 'Dr. Majed Al-Amri', '2026-11-21', 'Admitted', '0564567890');
INSERT INTO Patients VALUES ('P-1005', 'Omar Yahya Al-Qahtani', 27, 'Male', 'Emergency', 'Dr. Sami Al-Dosari', '2026-11-22', 'Under Observation', '0535678901');
INSERT INTO Patients VALUES ('P-1006', 'Mariam Nasser Al-Ghamdi', 41, 'Female', 'Cardiology', 'Dr. Khalid Al-Zahrani', '2026-11-23', 'Outpatient', '0506789012');
INSERT INTO Patients VALUES ('P-1007', 'Yousef Salman Al-Subaie', 63, 'Male', 'General Medicine', 'Dr. Huda Al-Mutairi', '2026-11-24', 'Admitted', '0557890123');
INSERT INTO Patients VALUES ('P-1008', 'Reem Turki Al-Shahrani', 19, 'Female', 'Neurology', 'Dr. Noura Al-Shehri', '2026-11-25', 'Outpatient', '0548901234');
