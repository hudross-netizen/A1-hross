/**
 * A patient who can book appointments with health professionals.
 * Stored as its own class so an appointment holds one patient object
 * rather than loose name and phone strings.
 */

public class Patient {
    private String name;
    private String phoneNumber;

    /**
     * Creates a patient.
     * @param name the patient's full name
     * @param phoneNumber mobile number, stored as text to keep the leading zero
     */
    public Patient(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * @return the patient's details in a readable form
     */

    @Override
    public String toString() {
        return name + " (" + phoneNumber + ")";
    }
    
}
