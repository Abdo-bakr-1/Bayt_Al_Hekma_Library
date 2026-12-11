public class Student extends Member {
    private final int grade;

    public Student(int membershipId, String name, int grade) {
        super(membershipId, name, "Student", 3);
        this.grade = grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
