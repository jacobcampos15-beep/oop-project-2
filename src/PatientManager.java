import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class PatientManager {
    private User currentUser;
    private ArrayList<Patient> patients;
    private Patient currentViewedPatient;
    private String patientFileName;

    public PatientManager(User currentUser, ArrayList<Patient> patients, String patientFileName) {
        this.currentUser = currentUser;
        this.patients = patients;
        this.patientFileName = patientFileName;

        sortPatientsById();

        if (currentUser instanceof Patient) {
            this.currentViewedPatient = (Patient) currentUser;
        }
    }

    public void viewCurrentUserProfile() {
        System.out.println("=== Current User Profile ===");
        System.out.println(currentUser.toString());
    }

    // ---------- Sorting (selection sort) ----------

    public void sortPatientsById() {
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).getId() < patients.get(minIdx).getId()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Patient tmp = patients.get(i);
                patients.set(i, patients.get(minIdx));
                patients.set(minIdx, tmp);
            }
        }
    }

    public void sortPatientsByName() {
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).getName().compareToIgnoreCase(patients.get(minIdx).getName()) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Patient tmp = patients.get(i);
                patients.set(i, patients.get(minIdx));
                patients.set(minIdx, tmp);
            }
        }
    }

    // ---------- Binary search by id ----------

    private int binarySearchById(int id) {
        int low = 0;
        int high = patients.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = patients.get(mid).getId();

            if (midId == id) {
                return mid;
            } else if (midId < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public void lookupPatientById(int id) throws IllegalAccessException {
        if (currentUser instanceof Patient) {
            throw new IllegalAccessException("Patients can only view their own information.");
        }

        int index = binarySearchById(id);
        if (index == -1) {
            System.out.println("Patient with ID " + id + " not found.");
            currentViewedPatient = null;
        } else {
            currentViewedPatient = patients.get(index);
            System.out.println("=== Viewing Patient ===");
            System.out.println(currentViewedPatient.toString());
        }
    }

    // ---------- Edit current viewed patient ----------

    public void editCurrentViewedPatient(String attribute, String newValue) throws IllegalAccessException {
        if (currentViewedPatient == null) {
            System.out.println("No patient is currently selected.");
            return;
        }

        if (currentUser instanceof Patient &&
                currentViewedPatient.getId() != currentUser.getId()) {
            throw new IllegalAccessException("Patients can only edit their own information.");
        }

        switch (attribute.toLowerCase()) {
            case "name":
                currentViewedPatient.setName(newValue);
                break;
            case "email":
                currentViewedPatient.setEmail(newValue);
                break;
            case "password":
                currentViewedPatient.setPassword(newValue);
                break;
            case "treatment":
            case "treatment_notes":
                currentViewedPatient.setTreatmentNotes(newValue);
                break;
            default:
                System.out.println("Invalid or non-editable attribute.");
                return;
        }

        System.out.println("Patient updated.");
    }

    // ---------- Save back to patient.csv ----------

    public void savePatientsToFile() throws IOException {
        FileWriter writer = new FileWriter(patientFileName);
        for (int i = 0; i < patients.size(); i++) {
            writer.write(patients.get(i).toFileString());
            if (i < patients.size() - 1) {
                writer.write("\n");
            }
        }
        writer.close();
    }

    // ---------- Simple reporting ----------

    public void printPatientsSortedById(String outFile) throws IOException {
        sortPatientsById();
        FileWriter writer = new FileWriter(outFile);
        for (Patient p : patients) {
            writer.write(p.getId() + "," + p.getName() + "," + p.getEmail() + "\n");
        }
        writer.close();
    }

    public void printPatientsSortedByName(String outFile) throws IOException {
        sortPatientsByName();
        FileWriter writer = new FileWriter(outFile);
        for (Patient p : patients) {
            writer.write(p.getId() + "," + p.getName() + "," + p.getEmail() + "\n");
        }
        writer.close();
    }

    public void printAllEmails(String outFile) throws IOException {
        // sort by email (selection sort)
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).getEmail().compareToIgnoreCase(patients.get(minIdx).getEmail()) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Patient tmp = patients.get(i);
                patients.set(i, patients.get(minIdx));
                patients.set(minIdx, tmp);
            }
        }

        FileWriter writer = new FileWriter(outFile);
        for (Patient p : patients) {
            writer.write(p.getEmail() + "\n");
        }
        writer.close();
    }
}
