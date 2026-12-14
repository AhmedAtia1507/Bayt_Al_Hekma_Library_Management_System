package LibraryItems;

public class MagazineLibraryItem extends LibraryItem {
    public static final double DAILY_LATE_ITEM = 0.25;
    private int issueNumber;

    public MagazineLibraryItem(int catalogId, String title, int borrowerMemberId, int issueNumber) {
        super(catalogId, title, borrowerMemberId);
        this.issueNumber = issueNumber;
    }

    public MagazineLibraryItem(int catalogId, String title, int issueNumber) {
        super(catalogId, title);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public boolean setIssueNumber(int issueNumber) {
        if ( issueNumber > 0 ) {
            this.issueNumber = issueNumber;
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    @Override
    public double getDailyLateFees() {
        return DAILY_LATE_ITEM;
    }

    @Override
    public String getExtraDetail() {
        return ( "Issue: " + this.issueNumber );
    }
}
