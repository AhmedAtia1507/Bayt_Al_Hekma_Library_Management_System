package Members;

public class StudentMember extends Member {
    private static final int MIN_GRADE = 1;
    private static final int MAX_GRADE = 12;
    private static final int MAX_BORROWING_LIMIT = 3;

    private int grade;

    public StudentMember(int membershipId, String name, int grade) {
        super(membershipId, name);
        this.setGrade(grade);
    }

    public static boolean checkValidGrade ( int grade ) {
        return ( grade >= MIN_GRADE ) && ( grade <= MAX_GRADE );
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        if ( checkValidGrade(grade) ) {
            this.grade = grade;
        }
    }

    @Override
    public int getMaximumBorrowLimit() {
        return MAX_BORROWING_LIMIT;
    }

    @Override
    public String getExtraDetail() {
        return ( "Grade: " + this.grade );
    }

    @Override
    public String getMemberType() {
        return "Student";
    }

    @Override
    public boolean checkInvalidExtraDetail() {
        return !checkValidGrade(this.grade);
    }
}
