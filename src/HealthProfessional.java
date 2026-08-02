/**
 * Abstract base class representing a generic health professional.
 * Holds the data common to every professional: a numeric ID, a name,
 * and the fixed days of the week they work.
 * Cannot be instantiated directly - every professional must be a specific type.
 */

public abstract class HealthProfessional {
    private int id;
    private String name;
    private String[] workingDays;

    /**
     * Creates a health professional with all common details.
     * @param id unique numeric identifier
     * @param name the professional's full name
     * @param workingDays fixed set of working days, e.g. {"Monday", "Wednesday"}
     */

    public HealthProfessional(int id, String name, String[] workingDays) {
        this.id = id;
        this.name = name;
        this.workingDays = workingDays;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String[] getWorkingDays() {
        return workingDays;
    }

    /**
     * Builds a readable description of the professional's shared details,
     * including the role provided by the specific subclass.
     * @return the formatted details as one line of text
     */
    @Override
    public String toString() {
        String days = "";
        for (int i = 0; i < workingDays.length; i++) {
            days = days + workingDays[i];
            if (i < workingDays.length - 1) {
                days = days + ", ";
            }
        }
        return "ID: " + id + " | Name: " + name + " | Role: " + getRole() + " | Working days: " + days;
    }

        /**
     * Two health professionals are considered the same person
     * when they have the same unique ID.
     * @param obj the object to compare against
     * @return true if the other object is a health professional with the same ID
     */

        @Override
        public boolean equals(Object obj) {

            if (this == obj) {
                return true;
            }

            if (!(obj instanceof HealthProfessional)) {
                return false;
            }
            HealthProfessional other = (HealthProfessional) obj;
            return this.id == other.id;

        }

    /**
     * @return a hash code based on the ID, consistent with equals()
     */

        @Override
        public int hashCode() {
            return id;
        }


    /**
     * Each type of professional must state its own role title.
     * @return the role name, e.g. "Surgeon"
     */
        public abstract String getRole();
}