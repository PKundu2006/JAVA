import java.util.ArrayList;

public class Doctor {
    private String id;
    private String name;
    private String ward;
    private String Expertise;
    private String Qualification;
    private int noOfPatients = 0;

    private ArrayList<Patient> patients = new ArrayList<>(10);


    public Doctor(String id, String name, String ward, String Expertise, String Qualification) {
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

    public void addPatient(Patient p)
    {
        patients.add(p);
        noOfPatients++;
    }
    public void removePatient(Patient p)
    {
        patients.remove(p);
        noOfPatients--;
    }

    public String getId() {
        return id;
    }

    public String toString(){
        return this.id + "\t" + this.name  + "\t" + this.ward + "\t\t\t" + this.Expertise + "\t\t" + this.Qualification + "\t\t" + this.noOfPatients;
    }
}
