import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagementSystem {

    static class Patient {
        int id;
        String name;
        int age;
        String ailment;

        Patient(int id, String name, int age, String ailment) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.ailment = ailment;
        }

        @Override
        public String toString() {
            return "Patient [ID=" + id + ", Name=" + name + ", Age=" + age + ", Ailment=" + ailment + "]";
        }
    }

    static class Doctor {
        int id;
        String name;
        String specialization;

        Doctor(int id, String name, String specialization) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
        }

        @Override
        public String toString() {
            return "Doctor [ID=" + id + ", Name=" + name + ", Specialization=" + specialization + "]";
        }
    }

    static class Appointment {
        int appointmentId;
        int patientId;
        int doctorId;
        String date;

        Appointment(int appointmentId, int patientId, int doctorId, String date) {
            this.appointmentId = appointmentId;
            this.patientId = patientId;
            this.doctorId = doctorId;
            this.date = date;
        }

        @Override
        public String toString() {
            return "Appointment [ID=" + appointmentId + ", PatientID=" + patientId
                    + ", DoctorID=" + doctorId + ", Date=" + date + "]";
        }
    }

    private static final ArrayList<Patient> patients = new ArrayList<>();
    private static final ArrayList<Doctor> doctors = new ArrayList<>();
    private static final ArrayList<Appointment> appointments = new ArrayList<>();
    private static int patientCounter = 1;
    private static int doctorCounter = 1;
    private static int appointmentCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        seedSampleData();

        while (true) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt(scanner);
            switch (choice) {
                case 1 -> addPatient(scanner);
                case 2 -> viewPatients();
                case 3 -> addDoctor(scanner);
                case 4 -> viewDoctors();
                case 5 -> bookAppointment(scanner);
                case 6 -> viewAppointments();
                case 7 -> {
                    System.out.println("Exiting system. Take care!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void seedSampleData() {
        doctors.add(new Doctor(doctorCounter++, "Dr. Mehta", "Cardiology"));
        doctors.add(new Doctor(doctorCounter++, "Dr. Rao", "General Medicine"));
        patients.add(new Patient(patientCounter++, "Aarav Sharma", 28, "Fever"));
    }

    private static void addPatient(Scanner scanner) {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter age: ");
        int age = readInt(scanner);
        System.out.print("Enter ailment: ");
        String ailment = scanner.nextLine().trim();

        Patient p = new Patient(patientCounter++, name, age, ailment);
        patients.add(p);
        System.out.println("Added: " + p);
    }

    private static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        patients.forEach(System.out::println);
    }

    private static void addDoctor(Scanner scanner) {
        System.out.print("Enter doctor name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter specialization: ");
        String spec = scanner.nextLine().trim();

        Doctor d = new Doctor(doctorCounter++, name, spec);
        doctors.add(d);
        System.out.println("Added: " + d);
    }

    private static void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        doctors.forEach(System.out::println);
    }

    private static void bookAppointment(Scanner scanner) {
        viewPatients();
        System.out.print("Enter Patient ID: ");
        int pid = readInt(scanner);
        if (findPatientById(pid) == null) {
            System.out.println("Patient ID not found.");
            return;
        }

        viewDoctors();
        System.out.print("Enter Doctor ID: ");
        int did = readInt(scanner);
        if (findDoctorById(did) == null) {
            System.out.println("Doctor ID not found.");
            return;
        }

        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();

        Appointment appt = new Appointment(appointmentCounter++, pid, did, date);
        appointments.add(appt);
        System.out.println("Booked: " + appt);
    }

    private static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        appointments.forEach(System.out::println);
    }

    private static Patient findPatientById(int id) {
        for (Patient p : patients) {
            if (p.id == id) return p;
        }
        return null;
    }

    private static Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.id == id) return d;
        }
        return null;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }
}
