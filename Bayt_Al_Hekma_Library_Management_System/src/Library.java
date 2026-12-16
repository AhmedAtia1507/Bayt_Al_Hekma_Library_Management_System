import LibraryItems.LibraryItem;
import Members.Member;

public class Library {
    private static final int MAX_ARRAY_LENGTH = 10;

    private final LibraryItem[] libraryItems;
    private final Member[] members;
    private int currentMemberCount;
    private int currentLibraryItemsCount;

    public Library() {
        this.libraryItems = new LibraryItem[MAX_ARRAY_LENGTH];
        this.members = new Member[MAX_ARRAY_LENGTH];
        this.currentLibraryItemsCount = 0;
        this.currentMemberCount = 0;
    }

    public boolean addItem ( LibraryItem newItem ) {
        if ( currentLibraryItemsCount == MAX_ARRAY_LENGTH ) {
            System.out.println( "Sorry!! Library is full with items" );
            return false;
        }
        if ( newItem.getTitle() == null || newItem.getTitle().isBlank() ) {
            System.out.println( "Invalid item entered!!! Library item must have a non-blank title" );
            return false;
        }
        if ( newItem.getBorrowerMemberId() < 0 ) {
            System.out.println( "Invalid item entered!!! Library item contains an invalid borrower ID" );
            return false;
        }
        if ( newItem.getCatalogId() <= 0 ) {
            System.out.println( "Invalid item entered!! Item entered must have a positive catalog ID");
            return false;
        }
        if ( newItem.checkInvalidExtraDetail() ) {
            System.out.println( "Invalid item entered!! Check the item's extra details" );
            return false;
        }

        if ( this.findItem ( newItem.getCatalogId() ) != null ) {
            System.out.println( "Sorry!! This item is already in our system" );
            return false;
        }

        libraryItems[currentLibraryItemsCount] = newItem;
        currentLibraryItemsCount++;
        return true;
    }

    public boolean registerMember ( Member newMember ) {
        if ( currentMemberCount == MAX_ARRAY_LENGTH ) {
            System.out.println( "Sorry!! Library is full with registered members" );
            return false;
        }
        if ( newMember.getName() == null || newMember.getName().isBlank() ) {
            System.out.println( "Invalid member entered!!! Member entered must have a non-blank name" );
            return false;
        }
        if ( newMember.getNumBorrowedItems() < 0  || newMember.getNumBorrowedItems() > newMember.getMaximumBorrowLimit() ) {
            System.out.println( "Invalid member entered!! Member contains an invalid number of borrowed items" );
            return false;
        }
        if ( newMember.getMembershipId() <= 0 ) {
            System.out.println( "Invalid member entered!! Member entered must have a positive membership ID");
            return false;
        }
        if ( newMember.checkInvalidExtraDetail() ) {
            System.out.println( "Invalid member entered!! Please check the extra detail of this member" );
            return false;
        }
        if ( this.findMember( newMember.getMembershipId() ) != null ) {
            System.out.println( "Sorry!! This member is already in our system" );
            return false;
        }

        members[currentMemberCount] = newMember;
        currentMemberCount++;
        return true;
    }

    public LibraryItem findItem ( int itemId ) {
        for ( int index = 0; index < currentLibraryItemsCount; index++ ) {
            if ( libraryItems[index].getCatalogId() == itemId ) {
                return libraryItems[index];
            }
        }
        return null;
    }

    public Member findMember ( int memberId ) {
        for ( int index = 0; index < currentMemberCount; index++ ) {
            if ( members[index].getMembershipId() == memberId ) {
                return members[index];
            }
        }
        return null;
    }

    public boolean borrowItem ( int memberId, int itemId ) {
        Member foundMember = this.findMember(memberId);
        LibraryItem foundItem = this.findItem(itemId);

        if ( foundMember == null ) {
            System.out.println( "Sorry!! The member ID entered is not in our system" );
            return false;
        }
        if ( foundItem == null ) {
            System.out.println( "Sorry!! The item ID entered is not in our system" );
            return false;
        }
        if ( !foundMember.canBorrow() ) {
            System.out.println( "Sorry!! This member reached the limit for borrowing");
            return false;
        }
        if ( !foundItem.isAvailable() ) {
            System.out.println( "Sorry!! This item currently not available at the moment" );
            return false;
        }

        foundItem.borrowBy(memberId);
        foundMember.addBorrowed();
        return true;
    }

    public double returnItem ( int memberId, int itemId, int daysLate ) {
        if ( daysLate < 0 ) {
            System.out.println( "Input Days Late Invalid!!! Days Late must be greater than or equals zero");
            return -1;
        }
        Member foundMember = this.findMember(memberId);
        LibraryItem foundItem = this.findItem(itemId);

        if ( foundMember == null ) {
            System.out.println( "Sorry!! The member ID entered is not in our system" );
            return -1;
        }
        if ( foundItem == null ) {
            System.out.println( "Sorry!! The item ID entered is not in our system" );
            return -1;
        }
        if ( foundItem.getBorrowerMemberId() != foundMember.getMembershipId() ) {
            System.out.println( "Member ID entered currently does not borrow this item ID" );
            return -1;
        }

        foundItem.returnBy(memberId);
        foundMember.removeBorrowed();
        return foundItem.calculateLateFee(daysLate);
    }

    public void displayItems() {
        if ( currentLibraryItemsCount == 0 ) {
            System.out.println( "There is no current items in our system yet!!" );
        }
        else {
            System.out.println( "Here are the library items currently in our system:" );
            for ( int index = 0; index < currentLibraryItemsCount; index++ ) {
                System.out.print( (index + 1) + ": ");
                System.out.println(libraryItems[index].getSummary());
            }
        }
    }

    public void displayMembers() {
        if ( currentMemberCount == 0 ) {
            System.out.println( "There is no current members in our system yet!!" );
        }
        else {
            System.out.println( "Here are the members currently registered in our system:" );
            for ( int index = 0; index < currentMemberCount; index++ ) {
                System.out.print( (index + 1) + ": ");
                System.out.println(members[index].getSummary());
            }
        }
    }

}
