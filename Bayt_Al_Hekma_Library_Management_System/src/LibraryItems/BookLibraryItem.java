package LibraryItems;

public class BookLibraryItem extends LibraryItem {
    public static final double DAILY_LATE_FEES = 0.5;

    private String author;

    public BookLibraryItem(int catalogId, String title, int borrowerMemberId, String author) {
        super(catalogId, title, borrowerMemberId);
        this.author = author;
    }

    public BookLibraryItem(int catalogId, String title, String author) {
        super(catalogId, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public boolean setAuthor(String author) {
        if ( author.isBlank() ) {
            return false;
        }
        this.author = author;
        return true;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public double getDailyLateFees() {
        return DAILY_LATE_FEES;
    }

    @Override
    public String getExtraDetail() {
        return ( "Author: " + this.author );
    }
}
