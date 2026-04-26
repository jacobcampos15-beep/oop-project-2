import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Login {

    private String patientFileName;
    private String staffFileName;

    public Login(String patientFileName, String staffFileName) {
        this.patientFileName = patientFileName;
        this.staffFileName = staffFileName;
    }

    // Load ALL patients from patient.csv
    public ArrayList<Patient> loadAllPatients() throws FileNotFoundException {
        ArrayList<Patient> patients = new ArrayList<>();
        Scanner fileIn = new Scanner(new File(patientFileName));

        while (fileIn.hasNextLine()) {
            String line = fileIn.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            // id, username, password, name, email, treatment_notes
            String[] parts = line.split(",", 6);
            int id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            String email = parts[4];
            String notes = parts[5];

            patients.add(new Patient(id, username, password, name, email, notes));
        }

        fileIn.close();
        return patients;
    }

    private Patient findPatient(String username, String password, ArrayList<Patient> patients) {
        for (Patient p : patients) {
            if (p.getUsername().equals(username) && p.getPassword().equals(password)) {
                return p;
            }
        }
        return null;
    }

    private MedicalStaff findStaff(String username, String password) throws FileNotFoundException {
        Scanner fileIn = new Scanner(new File(staffFileName));

        while (fileIn.hasNextLine()) {
            String line = fileIn.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            // id, username, password, name, email, department
            String[] parts = line.split(",", 6);
            int id = Integer.parseInt(parts[0]);
            String u = parts[1];
            String p = parts[2];
            String name = parts[3];
            String email = parts[4];
            String dept = parts[5];

            if (u.equals(username) && p.equals(password)) {
                fileIn.close();
                return new MedicalStaff(id, u, p, name, email, dept);
            }
        }

        fileIn.close();
        return null;
    }

    public PatientManager doLogin(Scanner sc) throws FileNotFoundException {
        ArrayList<Patient> allPatients = loadAllPatients();
        User loggedInUser = null;

        while (loggedInUser == null) {
            System.out.print("Username: ");
            String username = sc.nextLine().trim();
            System.out.print("Password: ");
            String password = sc.nextLine().trim();

            Patient p = findPatient(username, password, allPatients);
            if (p != null) {
                loggedInUser = p;
            } else {
                MedicalStaff m = findStaff(username, password);
                if (m != null) {
                    loggedInUser = m;
                }
            }

            if (loggedInUser == null) {
                System.out.println("Invalid username or password. Try again.\n");
            }
        }

        return new PatientManager(loggedInUser, allPatients, patientFileName);
    }
}
