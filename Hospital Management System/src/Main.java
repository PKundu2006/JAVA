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
                    break;
                case 4:
                    hospital.searchPatient();
                    break;
                case 5:
                    hospital.dischargePatient();
                    break;
                case 6:
                    hospital.addDoctor();
                    break;
                case 7:
                    hospital.viewAllDoctors();
                    break;
                case 8:
                    hospital.searchDoctor();
                    break;
                case 9:
                    hospital.replaceDoctor();
                    break;
                case 10:
                    hospital.removeDoctor();
                    break;
                case 11:
                    hospital.addNurse();
                    break;
                case 12:
                    hospital.viewAllNurse();
                    break;
                case 13:
                    hospital.searchNurse();
                    break;
                case 14:
                    hospital.replaceNurse();
                    break;
                case 15:
                    hospital.removeNurse();
                    break;
                case 16:
                    hospital.assignPatientsToDoctor();
                default:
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
        System.out.println("10. Delete Doctor");
        System.out.println("11. Add Nurse");
        System.out.println("12. View All Nurses");
        System.out.println("13. Search Nurse");
        System.out.println("14. Replace Nurse");
        System.out.println("15. Delete Nurse");
        System.out.println("16. Assign Patient to Doctor");
        System.out.println(" 0. Exit");

        int choice = 0;
        Scanner scan = new Scanner(System.in);
        try {
            System.out.print("Please enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();
        }
        catch (InputMismatchException e){
            System.out.println("Invalid choice.");
        }
        return choice;
    }

}
