/**
 * A single appointment for the current day, linking a patient
 * to a chosen health professional at a specific time slot.
 * Implements Comparable so a collection of appointments
 * can be sorted from earliest to latest.
 */

public class Appointment implements Comparable<Appointment> {
    private Patient patient;
    private HealthProfessional professional;
    private String timeSlot; /* 24-hour "HH:MM", e.g. "08:30" */

    /**
     * Creates an appointment.
     * @param patient the patient attending
     * @param professional the health professional being booked (any type)
     * @param timeSlot the booked time in 24-hour HH:MM form
     */

    public Appointment(Patient patient, HealthProfessional professional, String timeSlot) {
        this.patient = patient;
        this.professional = professional;
        this.timeSlot = timeSlot;
    }

    public Patient getPatient() {
        return patient;
    }

    public HealthProfessional getProfessional() {
        return professional;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    /**
     * Orders appointments by time. Times are zero-padded HH:MM text,
     * so alphabetical order is also chronological order.
     * @param other the appointment to compare against
     * @return negative if this is earlier, positive if later, 0 if the same time
     */

    @Override
    public int compareTo(Appointment other) {
        return this.timeSlot.compareTo(other.timeSlot);
    }

    /**
     * @return the appointment details, reusing the patient's and
     *         professional's own toString() methods
     */

    @Override
    public String toString() {
        return "Time: " + timeSlot + " | Patient: " + patient + " | With: " + professional;
    }
    
}
