import java.util.Scanner;

public class Main {
    public static Patient findPatientById(Patient[] patients, int id) {
        for (Patient patient : patients) {
            if (patient != null && patient.hasId(id)) {
                return patient;
            }
        }
        return null;
    }

    public static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor doctor : doctors) {
            if (doctor != null && doctor.hasId(id)) {
                return doctor;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Patient patient1 = new Patient();
        patient1.setName("Josh Parker");
        patient1.setAge(25);
        patient1.setDiagnosis("Hypertension");
        patient1.addCharge(5400);

        Patient patient2 = new Patient("Emily Carter", 30, "Acute bronchitis", 5000);
        Patient patient3 = new Patient("Joy Smith", 12, "Kidney stones", 7000);

        Doctor doctor1 = new Doctor("Dr. Dorothea Miller",34,"Radiology", 300000);
        Doctor doctor2 = new Doctor();
        doctor2.setName("Dr. James Wilson");
        doctor2.setAge(42);
        doctor2.setSpecialization("Pediatrics");
        doctor2.setSalary(280000);
        Doctor doctor3 = new Doctor("Dr. Aleksandr Nilsen",27,"Cardiology", 270000);

        Patient[] patients = {patient1, patient2, patient3};
        Doctor[] doctors = {doctor1, doctor2, doctor3};
        Doctor[] cardiologyDoctors = {doctor3};
        Doctor[] pediatricsDoctors = {doctor2};
        Doctor[] radiologyDoctors = {doctor1};
        Person[] people = {patient1, patient2, patient3, doctor1, doctor2, doctor3};

        Department department1 = new Department("Radiology & Imaging", radiologyDoctors);
        Department department2 = new Department("Pediatrics", pediatricsDoctors);
        Department department3 = new Department("Cardiology", cardiologyDoctors);

        Appointment appointment1 = new Appointment(patient1, doctor1, "12-18-2026", "10:10", "123");
        Appointment appointment2 = new Appointment(patient2, doctor2, "12-27-2026", "8:00", "240");
        Appointment appointment3 = new Appointment(patient3, doctor1, "12-29-2026", "11:30", "214");

        Department[] departments = {department1, department2, department3};
        Appointment[] appointments = {appointment1, appointment2, appointment3};

        int choice = -1;
        do {
            System.out.println("======= Hospital System ======");
            System.out.println("1. Display all patient");
            System.out.println("2. Display all doctor");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add patient charge");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid menu option. Please enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();
            switch (choice) {
                case 0: {
                    System.out.println("Exiting Hospital System...");
                break; }
                case 1: {for (Patient patient : patients) {
                    patient.displayInfo();
                    System.out.println();}
                break; }
                case 2: {for (Doctor doctor : doctors) {
                    doctor.displayInfo();
                    System.out.println();}
                break; }
                case 3: {for (Department department : departments) {
                    department.displayInfo();
                    System.out.println();}
                break; }
                case 4: {for (Appointment appointment : appointments) {
                    appointment.displayInfo();
                    System.out.println();}
                break; }
                case 5: {System.out.print("Enter ID to find person: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID. Please enter a number.");
                        sc.next();
                        break;
                    }
                    int id =  sc.nextInt();
                    boolean found = false;
                    for (Person person : people) {
                        if (person != null && person.hasId(id)) {
                            person.displayInfo();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Person with ID " + id + " is not found.");
                    }
                break; }
                case 6: {for (Patient p : patients) {
                        p.displayInfo();
                        System.out.println();}
                    System.out.print("Choose patient by entering ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID. Please enter a number.");
                        sc.next();
                        break;
                    }
                    int patientId1 = sc.nextInt();
                    Patient patient = findPatientById(patients, patientId1);
                    if (patient == null) {
                        System.out.println("Patient with ID " + patientId1 + " is not found.");
                        break;
                    }
                    System.out.println("Enter charged amount: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid charged amount. Please enter a number.");
                        sc.next();
                        break;
                    }
                    double chargedAmount = sc.nextDouble();
                    if (patient.addCharge(chargedAmount)) {
                        System.out.println("Patient charged successfully!");
                    }
                    else {
                        System.out.println("Patient charge failed!");
                    }
                break; }
                case 7: {for (Patient temp : patients) {
                        temp.displayInfo();
                        System.out.println();}
                    System.out.print("Choose a patient by entering ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID. Please enter a number.");
                        sc.next();
                        break;
                    }
                    int patientId2 = sc.nextInt();
                    Patient p2 = findPatientById(patients, patientId2);
                    if (p2 == null) {
                        System.out.println("Patient with ID " + patientId2 + " is not found.");
                        break;
                    }
                    System.out.print("Enter payment amount: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a number.");
                        sc.next();
                        break;
                    }
                    double paymentAmount = sc.nextDouble();
                    if (p2.payBill(paymentAmount)) {
                        System.out.println("Bill paid successfully!");
                    } else {
                        System.out.println("Payment failed. Invalid amount or insufficient balance.");
                    }
                break; }
                case 8: {for (Doctor doctor: doctors) {
                    doctor.displayInfo();}
                    System.out.print("Choose doctor by entering ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID. Please enter a number.");
                        sc.next();
                        break;
                    }
                    int doctorId = sc.nextInt();
                    sc.nextLine();
                    Doctor doctor = findDoctorById(doctors, doctorId);
                    if (doctor != null) {
                        System.out.print("Enter new specialization: ");
                        String doctorNewSpecialization = sc.nextLine();
                        if (doctor.setSpecialization(doctorNewSpecialization)) {
                           System.out.println("Specialization changed successfully!");
                        }
                        else {
                            System.out.println("Specialization cannot be changed!");
                        }
                    }
                    else {
                        System.out.println("Doctor not found.");
                    }
                break; }
                default: {
                    System.out.println("Invalid menu option. Please enter a number from 0 to 8.");
                break; }
            }
        } while (choice != 0);
    }
}
