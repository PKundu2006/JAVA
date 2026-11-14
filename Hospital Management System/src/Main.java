import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        while(true){
            int choice = choice();
            switch (choice){
                case 0:
                    return;
                case 1:
                    hospital.hospitalInfo();
                    break;
                case 2:
                    hospital.addPatient();
                    break;
                case 3:
                    hospital.viewAllPatients();
                case 4:
                    hospital.searchPatient();
                    break;
                case 5:
                    hospital.dischargePatient();
                    break;
                case 6:
                    hospital.addDoctor();
                    break;
                case 8:
                    hospital.searchDoctor();
                    break;
                case 9:
                    hospital.replaceDoctor();
                    break;


            }
        }


    }
    public static int choice(){
        System.out.println("🚑🏥⚕️️️ Hospital Management System ⚕️️🏥️🚑");
        System.out.println(" 1. View Hospital Details");
        System.out.println(" 2. Add Patient");
        System.out.println(" 3. View all Patient");
        System.out.println(" 4. Search Patient");
        System.out.println(" 5. Discharge Patient");
        System.out.println(" 6. Add Doctor");
        System.out.println(" 7. View all Doctors");
        System.out.println(" 8. Search Doctor");
        System.out.println(" 9. Replace Doctor");
        System.out.println("10. Add Nurse");
        System.out.println("11. Search Nurse");
        System.out.println("12. Replace Nurse");
        System.out.println("0. Exit");

        int choice = 0;
        try {
            System.out.print("Please enter your choice: ");
            Scanner scan = new Scanner(System.in);
            choice = scan.nextInt();
        }
        catch (InputMismatchException e){
            System.out.println("Invalid choice.");
        }
        return choice;
    }

}
