import java.util.ArrayList;

public class Building {
    private String buildingName;
    private String buildingNumber;
    private int buildingCapacity;

    private int numDoctorsCapacity;
    private int numPatientsCapacity;
    private int numWards;

    private ArrayList<Ward> wards;

    public Building(String buildingName, String buildingNumber, int buildingCapacity) {
        this.buildingName = buildingName;
        this.buildingNumber = buildingNumber;
        this.buildingCapacity = buildingCapacity;
    }

    public void getBuildingInfo()
    {
        System.out.println("Building Name: " + this.buildingName);
        System.out.println("Number: " + this.buildingNumber);
        System.out.println("Capacity: " + this.buildingCapacity);


    }

}
