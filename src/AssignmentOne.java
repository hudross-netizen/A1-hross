import java.util.ArrayList;

/**
 * PROG2004 Assessment 1 - Health service appointment system.
 * Demonstrates the solution for Parts 3 and 6.
 * @author Hudson Ross
 */
public class AssignmentOne {
    public static void main(String[] args) {

        // HealthProfessional hp = new HealthProfessional(1, "Test", new String[]{"Monday"});  // won't compile - abstract!
        GeneralPractitioner gp = new GeneralPractitioner(101, "Dr Sarah Chen", new String[]{"Monday", "Wednesday"}, 85.50);
        System.out.println(gp.getName() + " - " + gp.getRole());
        System.out.println(gp);

        Nurse nurse = new Nurse(102, "Mark Nguyen", new String[]{"Tuesday", "Thursday", "Friday"}, "Emergency");
        System.out.println(nurse);

        Surgeon surgeon = new Surgeon(103, "Frank Dean", new String[]{"Thursday", "Friday"}, "Neurosurgery");
        System.out.println(surgeon);

        Physiotherapist physiotherapist = new Physiotherapist(104, "John Stockholm", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"}, 60);
        System.out.println(physiotherapist);

        System.out.println();
        System.out.println("--- Part 3: printing all professionals through one list ---");

        // A realistic mix: three GPs plus the other types.
        // gp3 uses the overloaded constructor (default fee).
        GeneralPractitioner gp2 = new GeneralPractitioner(105, "Dr Priya Patel", new String[]{"Monday", "Friday"}, 95.00);
        GeneralPractitioner gp3 = new GeneralPractitioner(106, "Dr Tom Berry", new String[]{"Wednesday"});

        ArrayList<HealthProfessional> professionals = new ArrayList<HealthProfessional>();
        professionals.add(gp);
        professionals.add(gp2);
        professionals.add(gp3);
        professionals.add(nurse);
        professionals.add(surgeon);
        professionals.add(physiotherapist);

        for (int i = 0; i < professionals.size(); i++) {
            System.out.println(professionals.get(i));
        }

        System.out.println();
        System.out.println("--- Part 4 test ---");
        Patient amy = new Patient("Amy Wu", "0412 345 678");
        Appointment test = new Appointment(amy, gp, "08:30");
        System.out.println(test);

        System.out.println();
        System.out.println("--- Part 6: appointment system demonstration ---");

        AppointmentManager manager = new AppointmentManager();
        Patient ben = new Patient("Ben Okafor", "0400 111 222");
        Patient carla = new Patient("Carla Reyes", "0400 333 444");

        // Normal bookings across different professional types
        manager.addAppointment(amy, gp, "08:30");
        manager.addAppointment(ben, nurse, "09:00");
        manager.addAppointment(carla, surgeon, "10:30");
        manager.addAppointment(ben, physiotherapist, "14:00");
        manager.addAppointment(carla, gp2, "08:30");
        manager.addAppointment(amy, gp3, "11:00");

        // Error cases: double-booking, then a time not on the schedule
        manager.addAppointment(carla, gp, "08:30");
        manager.addAppointment(amy, nurse, "08:15");

        System.out.println();
        System.out.println("All appointments:");
        manager.printAppointments();

        System.out.println();
        System.out.println("Appointments for professional ID 101:");
        manager.filterByProfessionalId(101);

        System.out.println();
        System.out.println("Appointments for phone 0400 111 222:");
        manager.filterByPatientPhone("0400 111 222");

        System.out.println();
        manager.sortByTime();
        manager.printAppointments();

        System.out.println();
        manager.cancelAppointment(102, "09:00");
        manager.cancelAppointment("0400 333 444");
        manager.cancelAppointment(999, "08:00");

        System.out.println();
        System.out.println("Appointments after cancellations:");
        manager.printAppointments();

    }
}