/**
 * A general practitioner - the patient's first point of contact
 * for consultations and referrals.
 */
public class GeneralPractitioner extends HealthProfessional {
    private double consultationFee;

    /**
     * Creates a general practitioner.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days
     * @param consultationFee standard fee for a consultation, in dollars
     */
    public GeneralPractitioner(int id, String name, String[] workingDays, double consultationFee) {
        super(id, name, workingDays);
        this.consultationFee = consultationFee;
    }

    /**
     * Creates a general practitioner with the standard default consultation fee.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days
     */

    public GeneralPractitioner(int id, String name, String[] workingDays) {
        this (id, name, workingDays, 80.00);
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public String getRole() {
        return "General Practitioner";
    }

    /**
     * @return the shared details from the parent plus the GP's consultation fee
     */
    @Override
    public String toString() {
        return super.toString() + " | Consultation fee: $" + consultationFee;
    }
}