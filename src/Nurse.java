/**
 * A nurse providing patient care within a specific hospital ward.
 */
public class Nurse extends HealthProfessional {
    private String ward;

    /**
     * Creates a nurse.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days
     * @param ward the hospital ward the nurse is assigned to
     */

    public Nurse(int id, String name, String[] workingDays, String ward) {

        super(id, name, workingDays);
        this.ward = ward;

    }

    @Override
    public String getRole() {
        return "Nurse";
    }

    public String getWard() {
        return ward;
    }

    @Override
    public String toString() {
        return super.toString() + " | Ward: " + ward;
    }
    
}
