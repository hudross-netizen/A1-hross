import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages the day's collection of appointments for the clinic.
 * All bookings are created and cancelled through this class, which
 * enforces the clinic's fixed schedule of time slots and prevents
 * a health professional from being double-booked.
 */
public class AppointmentManager {

    /**
     * The clinic's fixed daily schedule (08:00-16:00 in 30-minute slots).
     * To change the schedule, only this array needs to be edited -
     * the rest of the booking system works from it.
     */
    private String[] timeSlots = {
            "08:00", "08:30", "09:00", "09:30", "10:00", "10:30",
            "11:00", "11:30", "12:00", "12:30", "13:00", "13:30",
            "14:00", "14:30", "15:00", "15:30"
    };

    private ArrayList<Appointment> appointments = new ArrayList<Appointment>();

    /**
     * Checks whether a time is one of the clinic's scheduled slots.
     * @param timeSlot the time to check, in HH:MM form
     * @return true if the time is on the schedule
     */
    private boolean isValidSlot(String timeSlot) {
        for (int i = 0; i < timeSlots.length; i++) {
            if (timeSlots[i].equals(timeSlot)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Books a new appointment after checking that all details are present,
     * the time is on the clinic schedule, and the professional is free.
     * A warning is printed and the booking is rejected if any check fails.
     * @param patient the patient booking
     * @param professional the professional to see (any type)
     * @param timeSlot the requested time in HH:MM form
     */
    public void addAppointment(Patient patient, HealthProfessional professional, String timeSlot) {
        if (patient == null || patient.getName() == null || patient.getName().isEmpty()
                || patient.getPhoneNumber() == null || patient.getPhoneNumber().isEmpty()) {
            System.out.println("WARNING: booking rejected - patient details are incomplete.");
            return;
        }
        if (professional == null) {
            System.out.println("WARNING: booking rejected - no health professional chosen.");
            return;
        }
        if (timeSlot == null || !isValidSlot(timeSlot)) {
            System.out.println("WARNING: booking rejected - " + timeSlot + " is not on the clinic schedule.");
            return;
        }
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.getProfessional().equals(professional) && a.getTimeSlot().equals(timeSlot)) {
                System.out.println("WARNING: booking rejected - " + professional.getName()
                        + " is already booked at " + timeSlot + ".");
                return;
            }
        }
        appointments.add(new Appointment(patient, professional, timeSlot));
        System.out.println("Booked: " + patient.getName() + " with " + professional.getName() + " at " + timeSlot);
    }

    /**
     * Prints every current appointment, or a message if there are none.
     */
    public void printAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments to display.");
            return;
        }
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println(appointments.get(i));
        }
    }

    /**
     * Prints all appointments for one health professional.
     * @param professionalId the professional's ID to filter by
     */
    public void filterByProfessionalId(int professionalId) {
        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getProfessional().getId() == professionalId) {
                System.out.println(appointments.get(i));
                found = true;
            }
        }
        if (!found) {
            System.out.println("WARNING: no appointments found for professional ID " + professionalId + ".");
        }
    }

    /**
     * Prints all appointments booked under one patient phone number.
     * @param phoneNumber the patient's phone number to filter by
     */
    public void filterByPatientPhone(String phoneNumber) {
        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatient().getPhoneNumber().equals(phoneNumber)) {
                System.out.println(appointments.get(i));
                found = true;
            }
        }
        if (!found) {
            System.out.println("WARNING: no appointments found for phone number " + phoneNumber + ".");
        }
    }

    /**
     * Sorts all appointments from earliest to latest using the
     * ordering defined by Appointment's compareTo method.
     */
    public void sortByTime() {
        Collections.sort(appointments);
        System.out.println("Appointments sorted by time.");
    }

    /**
     * Cancels the appointment matching a professional ID and time slot.
     * A warning is printed if no such appointment exists.
     * @param professionalId the professional's ID
     * @param timeSlot the booked time
     */
    public void cancelAppointment(int professionalId, String timeSlot) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.getProfessional().getId() == professionalId && a.getTimeSlot().equals(timeSlot)) {
                appointments.remove(i);
                System.out.println("Cancelled: appointment with professional ID " + professionalId + " at " + timeSlot);
                return;
            }
        }
        System.out.println("WARNING: no appointment found for professional ID " + professionalId + " at " + timeSlot + ".");
    }

    /**
     * Cancels the first appointment booked under a patient phone number.
     * A warning is printed if no such appointment exists.
     * @param phoneNumber the patient's phone number
     */
    public void cancelAppointment(String phoneNumber) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatient().getPhoneNumber().equals(phoneNumber)) {
                Appointment removed = appointments.remove(i);
                System.out.println("Cancelled: " + removed);
                return;
            }
        }
        System.out.println("WARNING: no appointment found for phone number " + phoneNumber + ".");
    }
}