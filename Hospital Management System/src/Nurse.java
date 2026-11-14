public class Nurse {
    private int id;
    private String name;
    private String Expertise;
    private String Qualification;
    private String ward;

    public Nurse(int id, String name, String ward, String Expertise, String Qualification) {
        this.id = id;
        this.name = name;
        this.Expertise = Expertise;
        this.Qualification = Qualification;
        this.ward = ward;
    }

    public void getNurseInfo()
    {
        System.out.println("Nurse ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Ward: " + this.ward);
        System.out.println("Expertise: " + this.Expertise);
        System.out.println("Qualification: " + this.Qualification);

    }

}
