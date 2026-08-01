/**
 * A physiotherapist running treatment sessions of a set length.
 */
public class Physiotherapist extends HealthProfessional {
    private int sessionLengthMinutes;

    /**
     * Creates a physiotherapist.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days
     * @param sessionLengthMinutes standard length of a treatment session, in minutes
     */

    public Physiotherapist(int id, String name, String[] workingDays, int sessionLengthMinutes) {

        super(id, name, workingDays);
        this.sessionLengthMinutes = sessionLengthMinutes;

    }

    @Override
    public String getRole() {
        return "Physiotherapist";
    }

    public int getSessionLengthMinutes() {
        return sessionLengthMinutes;
    }

    @Override
    public String toString() {
        return super.toString() + " | Session Length: " + sessionLengthMinutes + " minutes";
    }
    
}
