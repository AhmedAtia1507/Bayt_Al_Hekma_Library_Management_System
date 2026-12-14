package LibraryItems;

public abstract class LibraryItem {
    private static int numCreatedItems = 0;

    private final int catalogId;
    private String title;
    private int borrowerMemberId;


    public LibraryItem(int catalogId, String title, int borrowerMemberId) {
        this.catalogId = catalogId;
        this.borrowerMemberId = borrowerMemberId;
        this.setTitle(title);
        numCreatedItems++;
    }

    public LibraryItem(int catalogId, String title) {
        this(catalogId, title, 0);
    }

    public static int getNumCreatedItems() {
        return numCreatedItems;
    }

    public int getCatalogId() {
        return catalogId;
    }

    public int getBorrowerMemberId() {
        return borrowerMemberId;
    }

    public void setTitle(String title) {
        if ( title.isBlank() ) {
            return;
        }
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public abstract String getItemType();
    public abstract double getDailyLateFees();
    public abstract String getExtraDetail();

    public boolean isAvailable() {
        return ( this.borrowerMemberId == 0 );
    }

    public boolean borrowBy ( int memberId ) {
        if ( this.isAvailable() ) {
            this.borrowerMemberId = memberId;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean returnBy ( int memberId ) {
        if ( this.borrowerMemberId == memberId ) {
            this.borrowerMemberId = 0;
            return true;
        }
        else {
            return false;
        }
    }

    public double calculateLateFees ( int daysLate ) {
        return ( daysLate * this.getDailyLateFees() );
    }

    public String getSummary() {
        return (
            "Type: " + this.getItemType() + ", "
          + "ID: " + this.catalogId + ", "
          + "Title: " + this.title + ", "
          + "Extra Detail: " + this.getExtraDetail() + ", "
          + "Available: " + this.isAvailable()
          + ( ( this.isAvailable() ) ? "" : ( ", Borrower ID: " + this.borrowerMemberId ) )
        );
    }
}
