package Members;

public abstract class Member {
    private final int membershipId;
    private String name;
    private int numBorrowedItems;

    public Member(int membershipId, String name, int numBorrowedItems) {
        this.membershipId = membershipId;
        this.numBorrowedItems = numBorrowedItems;
        this.setName(name);
    }

    public Member( int membershipId, String name ) {
        this ( membershipId, name, 0 );
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if ( name.isBlank() ) {
            return;
        }
        this.name = name;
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
