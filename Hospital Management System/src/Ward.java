import java.util.ArrayList;

public class Ward {
    private int no;
    private String name;
    private String description;


    private ArrayList<Room> rooms;
    private ArrayList<Doctor> doctors;
    private ArrayList<Patient> patients;
    private ArrayList<Nurse> nurse;


    public Ward(int id, String name, String description) {
        this.no = id;
        this.name = name;
        this.description = description;

    }
    public void getBuildingInfo()
    {
        System.out.println("Ward Name: " + this.name);
        System.out.println("Number: " + this.no);
        System.out.println("Description: " + this.description);


    }


}
