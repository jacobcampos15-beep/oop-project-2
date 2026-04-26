public class Patient extends User {
    private String treatmentNotes;

    public Patient(int id, String username, String password,
                   String name, String email, String treatmentNotes) {
        super(id, username, password, name, email);
        this.treatmentNotes = treatmentNotes;
    }

    public String getTreatmentNotes() { return treatmentNotes; }

    public void setTreatmentNotes(String treatmentNotes) {
        this.treatmentNotes = treatmentNotes;
    }

    @Override
    public String toString() {
        return super.toString()
                + "Treatment Notes: " + treatmentNotes + "\n";
    }

    // For writing back to patient.csv
    public String toFileString() {
        return id + "," + username + "," + password + ","
                + name + "," + email + "," + treatmentNotes;
    }
}
