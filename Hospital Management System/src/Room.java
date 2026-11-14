import java.util.ArrayList;

public class Room {
    private int number;
    private int capacity;
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    public Room(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;

    }
}
