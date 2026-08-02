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

        ArrayList<HealthProfessional> professionals = new ArrayList<HealthProfessional>();
        professionals.add(gp);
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

    }
}