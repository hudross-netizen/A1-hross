/**
 * A surgeon performing operations within a particular surgical specialty.
 */
public class Surgeon extends HealthProfessional {
    private String specialty;

    /**
     * Creates a surgeon.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days
     * @param specialty the surgical specialty, e.g. "Orthopaedics"
     */

    public Surgeon(int id, String name, String[] workingDays, String specialty) {

        super(id, name, workingDays);
        this.specialty = specialty;

    }

    @Override
    public String getRole() {
        return "Surgeon";
    }

    public String getSpecialty() {
        return specialty;
    }

    @Override
    public String toString() {
        return super.toString() + " | Specialty: " + specialty;
    }
    
}
