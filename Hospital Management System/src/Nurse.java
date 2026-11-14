public class Nurse {
    private String id;
    private String name;
    private String shift;
    private String ward;

    public Nurse(String id, String name, String ward, String shift) {
        this.id = id;
        this.name = name;
        this.shift = shift;
        this.ward = ward;
    }

    public String getId() {
        return id;
    }

    public void getNurseInfo()
    {
        System.out.println("Nurse ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Ward: " + this.ward);
        System.out.println("Shift: " + this.shift);

    }

    public String toString(){
        return id + "\t" + name + "\t" + ward + "\t" + shift;
    }

}
