package LibraryItems;

public class DVDLibraryItem extends LibraryItem {
    public static final double DAILY_LATE_FEES = 1.0;
    private double duration;

    public DVDLibraryItem(int catalogId, String title, int borrowerMemberId, double duration) {
        super(catalogId, title, borrowerMemberId);
        this.duration = duration;
    }

    public DVDLibraryItem(int catalogId, String title, double duration) {
        super(catalogId, title);
        this.duration = duration;
    }

    @Override
    public String getItemType() {
        return "DVD";
    }

    @Override
    public double getDailyLateFees() {
        return DAILY_LATE_FEES;
    }

    @Override
    public String getExtraDetail() {
        return ( "Duration: " + this.duration + " minutes" );
    }

    public double getDuration() {
        return duration;
    }

    public boolean setDuration(double duration) {
        if ( duration >= 0 ) {
            this.duration = duration;
            return true;
        }
        else {
            return false;
        }
    }
}
