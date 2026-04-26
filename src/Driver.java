import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Easiest option: CSV files inside src/ and use these paths
        String patientFile = "src/patient.csv";
        String staffFile   = "src/medicalstaff.csv";

        PatientManager manager;

        try {
            Login login = new Login(patientFile, staffFile);
            manager = login.doLogin(sc);
        } catch (FileNotFoundException e) {
            System.out.println("Error: could not open data files: " + e.getMessage());
            sc.close();
            return;
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("===== Main Menu =====");
            System.out.println("1. View my profile");
            System.out.println("2. View patient by ID (staff only)");
            System.out.println("3. Edit currently viewed patient");
            System.out.println("4. Reports");
            System.out.println("5. Save and exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        manager.viewCurrentUserProfile();
                        break;

                    case "2":
                        System.out.print("Enter patient ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        manager.lookupPatientById(id);
                        break;

                    case "3":
                        System.out.print("Attribute (name/email/password/treatment): ");
                        String attr = sc.nextLine().trim();
                        System.out.print("New value: ");
                        String val = sc.nextLine();
                        manager.editCurrentViewedPatient(attr, val);
                        break;

                    case "4":
                        System.out.print("Report output filename: ");
                        String reportFile = sc.nextLine().trim();
                        System.out.println("1. Patients sorted by ID");
                        System.out.println("2. Patients sorted by Name");
                        System.out.println("3. All emails sorted");
                        System.out.print("Report choice: ");
                        String rChoice = sc.nextLine().trim();
                        switch (rChoice) {
                            case "1":
                                manager.printPatientsSortedById(reportFile);
                                break;
                            case "2":
                                manager.printPatientsSortedByName(reportFile);
                                break;
                            case "3":
                                manager.printAllEmails(reportFile);
                                break;
                            default:
                                System.out.println("Invalid report choice.");
                        }
                        break;

                    case "5":
                        manager.savePatientsToFile();
                        exit = true;
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }
            } catch (IllegalAccessException e) {
                System.out.println("Access error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }

            System.out.println();
        }

        sc.close();
    }
}
