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

    }
}