package Members;

public abstract class Member {
    private final int membershipId;
    private String name;
    private int numBorrowedItems;

    public Member( int membershipId, String name ) {
        this.membershipId = membershipId;
        this.numBorrowedItems = 0;
        this.setName(name);
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if ( name == null || name.isBlank() ) {
            return;
        }
        this.name = name;
    }

    public int getNumBorrowedItems() {
        return numBorrowedItems;
    }

    public abstract int getMaximumBorrowLimit();
    public abstract String getMemberType();
    public abstract boolean checkInvalidExtraDetail();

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
               + this.getExtraDetail() + ", "
               + "Held count out of the limit: " + this.numBorrowedItems + " out of " + this.getMaximumBorrowLimit()
        );
    }
}
