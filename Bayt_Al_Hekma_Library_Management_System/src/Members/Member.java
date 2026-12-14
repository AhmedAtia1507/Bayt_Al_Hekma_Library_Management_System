package Members;

public abstract class Member {
    private static int numMembers = 0;

    private final int membershipId;

    private String name;
    private int numBorrowedItems;

    public Member(int membershipId, String name, int numBorrowedItems) {
        this.membershipId = membershipId;
        this.numBorrowedItems = numBorrowedItems;
        this.setName(name);
        numMembers++;
    }

    public Member( int membershipId, String name ) {
        this ( membershipId, name, 0 );
    }

    public static int getNumMembers() {
        return numMembers;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if ( name.isBlank() ) {
            return false;
        }
        this.name = name;
        return true;
    }

    public int getNumBorrowedItems() {
        return numBorrowedItems;
    }

    public abstract int getMaximumBorrowLimit();
    public abstract String getMemberType();

    public String getExtraDetail() {
        return "";
    }

    public boolean canBorrow() {
        return ( this.numBorrowedItems < this.getMaximumBorrowLimit() );
    }

    public boolean addBorrowed() {
        if ( this.canBorrow() ) {
            this.numBorrowedItems++;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean removeBorrowed() {
        if ( this.numBorrowedItems <= 0 ) {
            return false;
        }
        this.numBorrowedItems--;
        return true;
    }

    public String getSummary() {
        return (
                "Type: " + this.getMemberType() + ", "
               + "ID: " + this.membershipId + ", "
               + "Name: " + this.name + ", "
               + "Extra Detail: " + this.getExtraDetail() + ", "
               + "Held count out of the limit: " + this.numBorrowedItems + " out of " + this.getMaximumBorrowLimit()
        );
    }
}
