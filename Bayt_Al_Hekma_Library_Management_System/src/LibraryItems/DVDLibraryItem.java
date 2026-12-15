package LibraryItems;

public class DVDLibraryItem extends LibraryItem {
    private static final double DAILY_LATE_FEES = 1.0;
    private double duration;

    public DVDLibraryItem(int catalogId, String title, double duration) {
        super(catalogId, title);
        setDuration(duration);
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

    public void setDuration(double duration) {
        if ( duration >= 0 ) {
            this.duration = duration;
        }
    }
}
