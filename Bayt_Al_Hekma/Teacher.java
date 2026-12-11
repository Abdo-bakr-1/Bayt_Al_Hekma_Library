public class Teacher extends Member {
    private final String department;

    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name, "Teacher", 5);
        this.department = department == null ? "" : department.trim();
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}
