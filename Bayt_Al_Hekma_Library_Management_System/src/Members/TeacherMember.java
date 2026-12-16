package Members;

public class TeacherMember extends Member {
    private static final int MAX_BORROWING_LIMIT = 5;
    private String department;

    public TeacherMember(int membershipId, String name, String department) {
        super(membershipId, name);
        setDepartment(department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if ( department == null || department.isBlank() ) {
            return;
        }
        this.department = department;
    }

    @Override
    public int getMaximumBorrowLimit() {
        return MAX_BORROWING_LIMIT;
    }

    @Override
    public String getExtraDetail() {
        return ( "Department: " + this.department );
    }

    @Override
    public String getMemberType() {
        return "Teacher";
    }

    @Override
    public boolean checkInvalidExtraDetail() {
        return (this.department == null) || (this.department.isBlank());
    }
}
