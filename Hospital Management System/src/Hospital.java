import java.io.*;
import java.util.*;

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
    private int numNurseCapacity = 100;
    private int numNurseNow = 0;
    private int numWards = 14;

    private ArrayList<Building> buildings = new ArrayList<>(numBuildings);
    private ArrayList<Ward> wards = new ArrayList<>(numWards);
    private ArrayList<Patient> patients = new ArrayList<>(numPatientsCapacity);
    private ArrayList<Doctor> doctors =  new ArrayList<>(numDoctorsCapacity);
    private ArrayList<Nurse> nurses = new ArrayList<>(numNurseCapacity);



    BufferedReader read;
    {
        try {
            String id;
            read = new BufferedReader(new FileReader("doctors.txt"));
            while ((id = read.readLine()) != null) {
                String name = read.readLine();
                String ward = read.readLine();
                String expertise = read.readLine();
                String qualification = read.readLine();
                Doctor doctor = new Doctor(id, name, ward, expertise, qualification);
                doctors.add(doctor);
                numDoctorsNow++;
            }
            read.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    {
        try {
            String id;
            read = new BufferedReader(new FileReader("nurses.txt"));
            while ((id = read.readLine()) != null) {
                String name = read.readLine();
                String ward = read.readLine();
                String shift = read.readLine();
                Nurse nurse = new Nurse(id, name, ward, shift);
                nurses.add(nurse);
                numNurseNow++;
            }
            read.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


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
        System.out.println("Name             : " + this.hospitalName);
        System.out.println("Address          : " + this.hospitalAddress);
        System.out.println("Phone            : " + this.hospitalPhone);
        System.out.println("Email            : " + this.hospitalEmail);
        System.out.println("Patient Capacity : " + this.numPatientsCapacity);
        System.out.println("Patients Admitted: " + this.numPatientsNow);
        System.out.println("Doctor Capacity  : " + this.numDoctorsCapacity);
        System.out.println("Doctors Serving  : " + this.numDoctorsNow);
        System.out.println("Nurse Capacity   : " + this.numNurseCapacity);
        System.out.println("Nurses Serving   : " + this.numNurseNow);

        Scanner scan = new Scanner(System.in);
        scan.nextLine();
    }
    public void addPatient() {
        Scanner scan = new Scanner(System.in);
        PrintWriter write;
        try {
            System.out.println("----- Adding Patient -----");
            System.out.print("ID     : ");
            int id = scan.nextInt();
            scan.nextLine();
            System.out.print("Name   : ");
            String name = scan.nextLine();
            System.out.print("Problem: ");
            String problem = scan.nextLine();
            System.out.print("Ward   : ");
            String ward = scan.nextLine();
            System.out.print("Bed No.: ");
            String bed = scan.nextLine();
            Patient patient = new Patient(id, name, problem, ward, bed);
            patients.add(patient);
            numPatientsNow++;
            write =  new PrintWriter(new FileOutputStream("patients.txt", true));
            write.println(id+"\n"+name+"\n"+problem+"\n"+ward+"\n"+bed+"\n");
            write.close();
            System.out.println("Patient Added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
    public void viewAllPatients() {
        System.out.println("----- All Patients List -----");
        System.out.println("\t ID \t\tName\t\tProblem\t\tWard No\t\tBed No");
        for (Patient p : patients) {
            System.out.println(p);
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
        PrintWriter write = null;
        System.out.println("----- Adding Doctor -----");
        try {
            System.out.print("ID           : ");
            String id = scan.nextLine();
            System.out.print("Name         : ");
            String name = scan.nextLine();
            System.out.print("Ward No.     : ");
            String ward = scan.nextLine();
            System.out.print("Expertise    : ");
            String expertise = scan.nextLine();
            System.out.print("Qualification: ");
            String qualification = scan.nextLine();
            Doctor doctor = new Doctor(id, name, ward, expertise, qualification);
            doctors.add(doctor);
            numDoctorsNow++;
            write = new PrintWriter(new FileOutputStream("doctors.txt", true));
            write.print("\n" + id + "\n" + name + "\n" + ward + "\n" + expertise + "\n" + qualification);
            write.close();
            System.out.println("Doctor Added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
    public void  viewAllDoctors() {
        System.out.println("----- All Doctors List -----");
        System.out.println("ID\t\tName\t\tWard\t\tExpertise\t\tQualification\t\tNum of Patients");
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
        Scanner scan = new Scanner(System.in);
        System.out.println("Press Enter to Continue...");
        scan.nextLine();
    }
    public void searchDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Searching Doctor -----");
        System.out.print("Enter ID: ");
        try {
            String id = scan.nextLine();
            for(Doctor p : doctors){
                if(Objects.equals(id, p.getId())){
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
            String id = scan.nextLine();
            for(Doctor d : doctors){
                if(Objects.equals(id, d.getId())){
                    System.out.print("New ID       : ");
                    id = scan.nextLine();
                    System.out.print("Name         : ");
                    String name = scan.nextLine();
                    System.out.print("Ward No.     : ");
                    String ward = scan.nextLine();
                    System.out.print("Expertise    : ");
                    String expertise = scan.nextLine();
                    System.out.print("Qualification: ");
                    String qualification = scan.nextLine();
                    Doctor doctor = new Doctor(id, name, ward, expertise, qualification);
                    doctors.set(doctors.indexOf(d),doctor);
                    System.out.println("Doctor Replaced Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
            }
            System.out.println("Doctor not found");
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        }
    }
    public void removeDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Replacing Doctor -----");
        System.out.print("Enter ID: ");
        try {
            String id = scan.nextLine();
            for(Doctor d : doctors){
                if(Objects.equals(id, d.getId())){
                    doctors.remove(d);
                    numDoctorsNow--;
                    System.out.println("Doctor Replaced Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
            }
            System.out.println("Doctor not found");
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        }
    }

    public void addNurse() {
        Scanner scan = new Scanner(System.in);
        PrintWriter write = null;
        System.out.println("----- Adding Nurse -----");
        try {
            System.out.print("ID      : ");
            String id = scan.nextLine();
            System.out.print("Name    : ");
            String name = scan.nextLine();
            System.out.print("Ward No.: ");
            String ward = scan.nextLine();
            System.out.print("Shift   : ");
            String shift = scan.nextLine();
            Nurse nurse = new Nurse(id, name, ward, shift);
            nurses.add(nurse);
            numNurseNow++;
            write = new PrintWriter(new FileOutputStream("nurses.txt", true));
            write.print(id + "\n" + name + "\n" + ward + "\n" + shift + "\n");
            write.close();
            System.out.println("Nurse Added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
    public void  viewAllNurse() {
        System.out.println("----- All Nurses List -----");
        System.out.println("ID\t\tName\t\tWard\t\tShift");
        for (Nurse n : nurses) {
            System.out.println(n);
        }
        Scanner scan = new Scanner(System.in);
        System.out.println("Press Enter to Continue...");
        scan.nextLine();
    }
    public void searchNurse() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Searching Nurse -----");
        System.out.print("Enter ID: ");
        try {
            String id = scan.nextLine();
            for(Nurse n : nurses){
                if(Objects.equals(id, n.getId())){
                    n.getNurseInfo();
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
            }
            System.out.println("Nurse not found");
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid Input");
            System.out.println("Press Enter to Retry...");
            scan.nextLine();
        }

    }
    public void replaceNurse() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Replacing Nurse -----");
        System.out.print("Enter ID: ");
        try {
            String id = scan.nextLine();
            for(Nurse n : nurses){
                if(Objects.equals(id, n.getId())){
                    System.out.print("New ID  : ");
                    id = scan.nextLine();
                    System.out.print("Name    : ");
                    String name = scan.nextLine();
                    System.out.print("Ward No.: ");
                    String ward = scan.nextLine();
                    System.out.print("Shift   : ");
                    String shift = scan.nextLine();
                    Nurse nurse = new Nurse(id, name, ward, shift);
                    nurses.set(nurses.indexOf(n), nurse);
                    System.out.println("Nurse Replaced Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
                System.out.println("Nurse not found");
                System.out.println("Press Enter to Continue...");
                scan.nextLine();
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
            System.out.println("Press Enter to retry...");
            scan.nextLine();
        }
    }
    public void removeNurse() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Removing Nurse -----");
        System.out.print("Enter ID: ");
        try {
            String id = scan.nextLine();
            for(Nurse n : nurses){
                if(Objects.equals(id, n.getId())){
                    nurses.remove(n);
                    numNurseNow--;
                    System.out.println("Nurse removed Successfully");
                    System.out.println("Press Enter to Continue...");
                    scan.nextLine();
                    return;
                }
                System.out.println("Nurse not found");
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
            System.out.println("Press Enter to retry...");
            scan.nextLine();
        }
    }

    public void assignPatientsToDoctor() {
        Scanner scan = new Scanner(System.in);
        System.out.println("----- Assigning Patients to Doctor ----");
        System.out.print("Enter Patient ID: ");
        try {
            int pID = scan.nextInt();
            scan.nextLine();
            System.out.println("Enter Doctor ID: ");
            String dID = scan.nextLine();
            Patient p = null;
            for(Patient p1 : patients){
                if(pID == p1.getId()){
                    p = p1;
                }
                System.out.println("Patient not found.");
                return;
            }
            for(Doctor d1 : doctors){
                if(Objects.equals(dID, d1.getId())){
                    d1.addPatient(p);
                    p.setDoctorID(d1.getId());
                }
                System.out.println("Doctor not found.");
                return;
            }
            System.out.println("Patient added Successfully");
            System.out.println("Press Enter to Continue...");
            scan.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid ID");
            System.out.println("Press Enter to retry...");
            scan.nextLine();
        }
    }


    public String toString(){

        return "";
    }
}
