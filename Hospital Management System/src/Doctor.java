import java.util.ArrayList;
import java.util.Scanner;

public class Doctor {
    private int id;
    private String name;
    private String ward;
    private String Expertise;
    private String Qualification;
    private int noOfPatients = 0;

    private ArrayList<Patient> patients = new ArrayList<>(10);


    public Doctor(int id, String name, String ward, String Expertise, String Qualification) {
        this.id = id;
        this.name = name;
        this.Expertise = Expertise;
        this.Qualification = Qualification;
        this.ward = ward;
    }

    public void getDoctorInfo()
    {
        System.out.println("Doctor ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Ward: " + this.ward);
        System.out.println("Expertise: " + this.Expertise);
        System.out.println("Qualification: " + this.Qualification);
        System.out.println("No. of Patients: " + this.noOfPatients);
    }

    public int getId() {
        return id;
    }

}
