import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Hospital {
    private String hospitalName = "Sadar Hospital";
    private String hospitalAddress = "Khulna sadar, Khulna";
    private String hospitalPhone = "01XXXXXXXXX";
    private String hospitalEmail = "XXX@gmail.com";

    private int numBuildings = 5;
    private int numPatientsCapacity = 500;
    private int numPatientsNow = 0;
    private int numDoctorsCapacity = 50;
    private int numDoctorsNow = 0;
    private int numWards = 14;

    private ArrayList<Building> buildings = new ArrayList<>(numBuildings);
    private ArrayList<Patient> patients = new ArrayList<>(numPatientsCapacity);
    private ArrayList<Doctor> doctors =  new ArrayList<>(numDoctorsCapacity);

    public Hospital(){

    }

    public Hospital(String hospitalName, String hospitalAddress, String hospitalPhone, String hospitalEmail) {
        this.hospitalName = hospitalName;
        this.hospitalAddress = hospitalAddress;
        this.hospitalPhone = hospitalPhone;
        this.hospitalEmail = hospitalEmail;
    }
    public Hospital(int numBuildings, int numPatientsCapacity, int numDoctorsCapacity, int numWards) {
        this.numBuildings = numBuildings;
        this.numPatientsCapacity = numPatientsCapacity;
        this.numDoctorsCapacity = numDoctorsCapacity;
        this.numWards = numWards;
    }

    public void hospitalInfo() {
        System.out.println("🚑🏥⚕️️️ Hospital Information ⚕️🏥🚑");
        System.out.println("Name: " + this.hospitalName);
        System.out.println("Address: " + this.hospitalAddress);
        System.out.println("Phone: " + this.hospitalPhone);
        System.out.println("Email: " + this.hospitalEmail);
        Scanner scan = new Scanner(System.in);
        scan.nextLine();
    }
    public void addPatient() {
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("----- Adding Patient -----");
            System.out.print("ID: ");
            int id = scan.nextInt();
            scan.nextLine();
            System.out.print("Name: ");
            String name = scan.nextLine();
            System.out.print("Problem: ");
            String problem = scan.nextLine();
            System.out.print("Ward No.: ");
            String ward = scan.nextLine();

            System.out.print("Bed No.: ");
            String bed = scan.nextLine();
            Patient patient = new Patient(id, name, problem, ward, bed);
            patients.add(patient);
            numPatientsNow++;
            System.out.println("Patient Added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        }

    }
    public void viewAllPatients() {
        System.out.println("----- All Patients List -----");
        for (Patient p : patients) {
            System.out.println("\t ID \t\tName\t\tProblem\t\tWard No\t\tBed No");
            System.out.println(p.getId() + "\t" + p.getName() + "\t" + p.getProblem() + "\t" + p.getWardID() + "\t" + p.getBedID());
        }
    }
    public void searchPatient() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Searching Patient -----");
        System.out.print("Enter ID: ");
        try {
            int id = scan.nextInt();
            scan.nextLine();
            for(Patient p : patients){
                if(id == p.getId()){
                    p.getPatientInfo();
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
            }
            System.out.println("Patient not found");
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
        }

    }
    public void dischargePatient() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Discharging Patient -----");
        System.out.print("Enter ID: ");
        try {
            int id = scan.nextInt();
            scan.nextLine();
            for(Patient p : patients){
                if(id == p.getId()){
                    patients.remove(p);
                    numPatientsNow--;
                    System.out.println("Patient Discharged Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
                System.out.println("Patient not found");
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
        }
    }

    public void addDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Adding Doctor -----");
        try {
            System.out.print("ID: ");
            int id = scan.nextInt();
            scan.nextLine();
            System.out.print("Name: ");
            String name = scan.nextLine();
            System.out.println("Ward No.: ");
            String ward = scan.nextLine();
            System.out.print("Expertise: ");
            String expertise = scan.nextLine();
            System.out.print("Qualification: ");
            String qualification = scan.nextLine();
            Doctor doctor = new Doctor(id, name, ward, expertise, qualification);
            doctors.add(doctor);
            numDoctorsNow++;
            System.out.println("Doctor Added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        }

    }
    public void searchDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Searching Doctor -----");
        System.out.print("Enter ID: ");
        try {
            int id = scan.nextInt();
            scan.nextLine();
            for(Doctor p : doctors){
                if(id == p.getId()){
                    p.getDoctorInfo();
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
            }
            System.out.println("Doctor not found");
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        }

    }
    public void replaceDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Replacing Doctor -----");
        System.out.print("Enter ID: ");
        try {
            int id = scan.nextInt();
            scan.nextLine();
            for(Doctor d : doctors){
                if(id == d.getId()){
                    doctors.remove(d);
                    numDoctorsNow--;
                    System.out.println("Doctor Replaced Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
                System.out.println("Doctor not found");
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
        }
    }


    public String toString(){

        return "";
    }
}
