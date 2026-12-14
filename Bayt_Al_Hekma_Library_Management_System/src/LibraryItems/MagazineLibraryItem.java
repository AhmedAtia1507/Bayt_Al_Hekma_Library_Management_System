package LibraryItems;

public class MagazineLibraryItem extends LibraryItem {
    public static final double DAILY_LATE_ITEM = 0.25;
    private int issueNumber;

    public MagazineLibraryItem(int catalogId, String title, int borrowerMemberId, int issueNumber) {
        super(catalogId, title, borrowerMemberId);
        this.setIssueNumber(issueNumber);
    }

    public MagazineLibraryItem(int catalogId, String title, int issueNumber) {
        super(catalogId, title);
        this.setIssueNumber(issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if ( issueNumber > 0 ) {
            this.issueNumber = issueNumber;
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
