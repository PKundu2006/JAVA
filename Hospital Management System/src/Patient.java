import java.util.ArrayList;

public class Patient {
    private int id;
    private String name;
    private String problem;
    private String bedID;
    private String wardID;

    public Patient(int id, String name, String problem, String wardID, String bedID) {
        this.id = id;
        this.name = name;
        this.problem = problem;
        this.bedID = bedID;
        this.wardID = wardID;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getProblem() {
        return problem;
    }
    public String getBedID() {
        return bedID;
    }
    public String getWardID() {
        return wardID;
    }

    public void getPatientInfo()
    {
        System.out.println("Patient ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Problem: " + this.problem);
        System.out.println("Word No.: " + this.wardID);
        System.out.println("Bed No.: " + this.bedID);
    }

}
