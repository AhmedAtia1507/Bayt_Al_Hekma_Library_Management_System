package Members;

public class StudentMember extends Member {
    private static final int MIN_GRADE = 1;
    private static final int MAX_GRADE = 12;
    private static final int MAX_BORROWING_LIMIT = 3;

    private int grade;

    public StudentMember(int membershipId, String name, int numBorrowedItems, int grade) {
        super(membershipId, name, numBorrowedItems);
        this.setGrade(grade);
    }

    public StudentMember(int membershipId, String name, int grade) {
        super(membershipId, name);
        this.setGrade(grade);
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        if ( ( this.grade >= MIN_GRADE ) && ( this.grade <= MAX_GRADE ) ) {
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
}
