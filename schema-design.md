
# Smart Clinic Management System
# Database Schema Design

## 1. MySQL Database Design

MySQL is used to store structured data and maintain relationships between tables.

### Table 1: Doctors

| Field | Data Type | Description |
|---|---|---|
| doctor_id | INT (Primary Key) | Unique doctor ID |
| name | VARCHAR(100) | Doctor name |
| email | VARCHAR(100) | Doctor email |
| specialization | VARCHAR(100) | Medical specialization |
| phone | VARCHAR(15) | Contact number |

### Table 2: Patients

| Field | Data Type | Description |
|---|---|---|
| patient_id | INT (Primary Key) | Unique patient ID |
| name | VARCHAR(100) | Patient name |
| email | VARCHAR(100) | Patient email |
| phone | VARCHAR(15) | Contact number |
| address | VARCHAR(255) | Patient address |

### Table 3: Admin Users

| Field | Data Type | Description |
|---|---|---|
| admin_id | INT (Primary Key) | Unique admin ID |
| name | VARCHAR(100) | Admin name |
| email | VARCHAR(100) | Admin email |
| password | VARCHAR(255) | Encrypted password |

### Table 4: Appointments

| Field | Data Type | Description |
|---|---|---|
| appointment_id | INT (Primary Key) | Unique appointment ID |
| patient_id | INT (Foreign Key) | Patient reference |
| doctor_id | INT (Foreign Key) | Doctor reference |
| appointment_time | DATETIME | Appointment date and time |
| status | VARCHAR(30) | Appointment status |

### Table 5: Prescriptions

| Field | Data Type | Description |
|---|---|---|
| prescription_id | INT (Primary Key) | Unique prescription ID |
| patient_id | INT (Foreign Key) | Patient reference |
| doctor_id | INT (Foreign Key) | Doctor reference |
| medicine_name | VARCHAR(150) | Medicine name |
| dosage | VARCHAR(100) | Medicine dosage |
| instructions | TEXT | Medical instructions |

## 2. Relationships

- One doctor can have multiple appointments.
- One patient can book multiple appointments.
- One doctor can issue multiple prescriptions.
- One patient can receive multiple prescriptions.

## 3. MongoDB Database Design

MongoDB is used to store flexible document-based data.

### Collection 1: doctor_details

Stores doctor information such as name, specialization, experience and availability.

### Collection 2: patient_details

Stores patient information, medical history and additional details.

### Collection 3: appointment_details

Stores appointment information, patient ID, doctor ID, appointment date and status.

### Collection 4: prescription_details

Stores prescription information, medicine details, dosage and instructions.

## 4. Conclusion

The Smart Clinic Management System uses MySQL for structured relational data and MongoDB for flexible document-based data. This database design helps manage doctors, patients, appointments and prescriptions efficiently.
